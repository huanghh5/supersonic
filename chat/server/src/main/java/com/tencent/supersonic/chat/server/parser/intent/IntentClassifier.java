package com.tencent.supersonic.chat.server.parser.intent;

import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.common.pojo.ChatApp;
import com.tencent.supersonic.common.pojo.ChatModelConfig;
import com.tencent.supersonic.common.pojo.enums.AppModule;
import com.tencent.supersonic.common.util.ChatAppManager;
import com.tencent.supersonic.common.util.ContextUtils;
import com.tencent.supersonic.headless.api.pojo.SchemaElement;
import com.tencent.supersonic.headless.api.pojo.SemanticSchema;
import com.tencent.supersonic.headless.server.service.SchemaService;
import com.tencent.supersonic.headless.server.utils.ModelConfigHelper;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.provider.ModelProvider;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 基于 LLM 的用户意图分类器。
 *
 * <p>
 * 注册 ChatApp（APP_KEY = "INTENT_CLASSIFIER"），默认开启（enable=true）。 将用户输入与 Agent 绑定数据集的维度/指标/示例问题一起注入
 * prompt，由 LLM 输出 A/B/C/D 四类意图中的一个字母。
 *
 * <p>
 * 分类失败或返回无法解析时，安全降级为 {@link IntentType#CLEAR_QUERY}， 放行给 NL2SQL 链路，保证主流程不中断。
 *
 * <p>
 * 为便于单元测试（chat-server 模块未传递 mockito 依赖），将 LLM 调用抽取为 {@link #invokeLLM(ChatApp, Prompt)} protected
 * 方法，测试中通过子类重写模拟 LLM 返回。
 */
@Slf4j
public class IntentClassifier {

    public static final String APP_KEY = "INTENT_CLASSIFIER";

    private static final String INSTRUCTION = "" + "#Role: 你是一名数据查询意图分类专家。"
            + "\n#Task: 判断用户输入属于以下哪一类，只返回对应字母："
            + "\nA. 明确数据查询：用户表达了明确的查询意图，包含可识别的查询对象（指标、维度、实体、记录、数据等），或包含时间范围、数量限制等具体条件。例如：「上个月各城市销售额」「展示前20笔订单信息」「查看用户列表」「统计总访问量」"
            + "\nB. 模糊/不完整查询：用户想查数据但表述非常笼统，缺少可识别的查询对象。例如：「业绩怎么样」「数据如何」「帮我看看情况」"
            + "\nC. 元问题：用户询问系统能查什么、具备哪些能力、如何使用。例如：「能查什么」「你会什么」「怎么用」"
            + "\nD. 越界/闲聊：与数据查询无关的闲聊或超出系统能力范围的问题。例如：「今天天气怎么样」「你好」「讲个笑话」" + "\n\n#可查指标: {{metrics}}"
            + "\n#可查维度: {{dimensions}}" + "\n#示例问题: {{examples}}" + "\n\n#当前问题: {{query}}"
            + "\n\n#规则: 只返回一个字母 A、B、C 或 D，不要任何解释。" + "\n#分类: ";

    public IntentClassifier() {
        ChatAppManager.register(APP_KEY,
                ChatApp.builder().prompt(INSTRUCTION).name("意图分类器").appModule(AppModule.CHAT)
                        .description("通过大模型对用户输入进行四类意图分类").enable(true).chatModelId(1).build());
    }

    /**
     * 对用户输入进行意图分类。
     *
     * @param queryText 用户原始输入
     * @param agent 当前会话绑定的 Agent
     * @return 意图类型，失败时安全降级为 {@link IntentType#CLEAR_QUERY}
     */
    public IntentType classify(String queryText, Agent agent) {
        try {
            ChatApp chatApp = getChatApp(agent);
            if (Objects.isNull(chatApp) || !chatApp.isEnable()) {
                log.info("意图分类 ChatApp 未启用，放行给 NL2SQL");
                return IntentType.CLEAR_QUERY;
            }

            Map<String, Object> variables = new HashMap<>();
            variables.put("metrics", buildMetrics(agent));
            variables.put("dimensions", buildDimensions(agent));
            variables.put("examples", buildExamples(agent));
            variables.put("query", queryText);

            Prompt prompt = PromptTemplate.from(chatApp.getPrompt()).apply(variables);
            String result = invokeLLM(chatApp, prompt);
            log.info("意图分类 queryText:{} modelResp:{}", queryText, result);
            return parseIntent(result);
        } catch (Exception e) {
            log.warn("意图分类失败，默认放行给 NL2SQL: {}", e.getMessage());
            return IntentType.CLEAR_QUERY;
        }
    }

    /**
     * 调用 LLM 获取分类结果。protected 以便单元测试重写模拟 LLM 返回。
     */
    protected String invokeLLM(ChatApp chatApp, Prompt prompt) {
        ChatModelConfig modelConfig = ModelConfigHelper.getChatModelConfig(chatApp);
        ChatModel chatModel;
        if (modelConfig != null) {
            chatModel = ModelProvider.getChatModel(modelConfig);
        } else {
            // fallback: ChatApp 未绑定模型时，直接用系统默认模型
            log.warn("IntentClassifier ChatApp 未绑定 chatModelId，使用系统默认模型");
            chatModel = ModelProvider.getChatModel();
        }
        ChatResponse response = chatModel.chat(prompt.toUserMessage());
        return response.aiMessage().text();
    }

    /**
     * 解析 LLM 返回的字母为意图类型，无法解析时降级为 CLEAR_QUERY。
     */
    private IntentType parseIntent(String result) {
        if (StringUtils.isBlank(result)) {
            return IntentType.CLEAR_QUERY;
        }
        String trimmed = result.trim().toUpperCase();
        if (trimmed.startsWith("A")) {
            return IntentType.CLEAR_QUERY;
        } else if (trimmed.startsWith("B")) {
            return IntentType.VAGUE_QUERY;
        } else if (trimmed.startsWith("C")) {
            return IntentType.META_QUESTION;
        } else if (trimmed.startsWith("D")) {
            return IntentType.OUT_OF_SCOPE;
        }
        return IntentType.CLEAR_QUERY;
    }

    /**
     * 获取生效的 ChatApp：优先使用 Agent 配置的，其次使用注册的默认 App。
     */
    private ChatApp getChatApp(Agent agent) {
        if (Objects.nonNull(agent.getChatAppConfig())) {
            ChatApp chatApp = agent.getChatAppConfig().get(APP_KEY);
            if (Objects.nonNull(chatApp)) {
                return chatApp;
            }
        }
        return ChatAppManager.getApp(APP_KEY).orElse(null);
    }

    /**
     * 构建 Agent 绑定数据集的指标名称列表。获取失败时返回空串以保证主流程不中断。
     */
    private String buildMetrics(Agent agent) {
        List<String> metrics = getMetricNames(agent);
        return metrics.isEmpty() ? "暂无" : String.join("、", metrics);
    }

    private String buildDimensions(Agent agent) {
        List<String> dimensions = getDimensionNames(agent);
        return dimensions.isEmpty() ? "暂无" : String.join("、", dimensions);
    }

    private String buildExamples(Agent agent) {
        List<String> examples =
                Objects.isNull(agent.getExamples()) ? Collections.emptyList() : agent.getExamples();
        return examples.isEmpty() ? "暂无" : String.join("\n", examples);
    }

    /**
     * 从 SchemaService 获取 Agent 绑定数据集的指标名称。protected 以便测试重写。
     */
    protected List<String> getMetricNames(Agent agent) {
        try {
            Set<Long> dataSetIds = agent.getDataSetIds();
            if (dataSetIds.isEmpty()) {
                return Collections.emptyList();
            }
            SchemaService schemaService = ContextUtils.getBean(SchemaService.class);
            SemanticSchema schema = schemaService.getSemanticSchema(dataSetIds);
            return schema.getMetrics().stream().map(SchemaElement::getName)
                    .filter(StringUtils::isNotBlank).collect(Collectors.toList());
        } catch (Exception e) {
            log.warn("获取指标列表失败: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * 从 SchemaService 获取 Agent 绑定数据集的维度名称。protected 以便测试重写。
     */
    protected List<String> getDimensionNames(Agent agent) {
        try {
            Set<Long> dataSetIds = agent.getDataSetIds();
            if (dataSetIds.isEmpty()) {
                return Collections.emptyList();
            }
            SchemaService schemaService = ContextUtils.getBean(SchemaService.class);
            SemanticSchema schema = schemaService.getSemanticSchema(dataSetIds);
            return schema.getDimensions().stream().map(SchemaElement::getName)
                    .filter(StringUtils::isNotBlank).collect(Collectors.toList());
        } catch (Exception e) {
            log.warn("获取维度列表失败: {}", e.getMessage());
            return Collections.emptyList();
        }
    }
}
