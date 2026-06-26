package com.tencent.supersonic.chat.server.parser;

import com.google.common.collect.Lists;
import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.chat.server.parser.intent.BoundaryResponder;
import com.tencent.supersonic.chat.server.parser.intent.CapabilityDescriptor;
import com.tencent.supersonic.chat.server.parser.intent.IntentClassifier;
import com.tencent.supersonic.chat.server.parser.intent.IntentType;
import com.tencent.supersonic.chat.server.pojo.ParseContext;
import com.tencent.supersonic.common.util.ContextUtils;
import com.tencent.supersonic.headless.api.pojo.SchemaElement;
import com.tencent.supersonic.headless.api.pojo.SemanticParseInfo;
import com.tencent.supersonic.headless.api.pojo.SemanticSchema;
import com.tencent.supersonic.headless.api.pojo.response.ParseResp;
import com.tencent.supersonic.headless.server.service.SchemaService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 意图路由入口 Parser。
 *
 * <p>
 * 在 NL2SQLParser 之前执行，先对用户输入做意图分类（A/B/C/D）， 将非数据查询类意图（模糊查询、元问题、越界闲聊）直接转为 PLAIN_TEXT 解析结果，避免走 NL2SQL
 * 链路；仅对 A 类明确数据查询放行给后续 NL2SQLParser 处理。
 *
 * <p>
 * accept 条件与 {@link NL2SQLParser} 一致（enableNL2SQL）， 但因注册顺序在前而先执行。一旦本 parser 写入 selectedParses，
 * enableNL2SQL() 会因 selectedParses 非空而返回 false， NL2SQLParser 不再执行。
 *
 * <p>
 * 依赖的 IntentClassifier / CapabilityDescriptor / BoundaryResponder 均为普通 Java 类（非 Spring bean）， 通过
 * protected 工厂方法创建，便于单元测试以子类重写方式注入桩件。
 */
@Slf4j
public class IntentRouterParser implements ChatQueryParser {

    private static final String PLAIN_TEXT_MODE = "PLAIN_TEXT";
    /** properties 中标识意图类型的 key */
    private static final String PROP_INTENT_TYPE = "intentType";
    /** properties 中结构化能力信息的 key，供前端 CapabilityCard 渲染 */
    private static final String PROP_CAPABILITY_INFO = "capabilityInfo";

    @Override
    public boolean accept(ParseContext parseContext) {
        // 与 NL2SQLParser 一致：Agent 含 DatasetTool 且 selectedParses 为空
        return parseContext.enableNL2SQL();
    }

    @Override
    public void parse(ParseContext parseContext) {
        String queryText = parseContext.getRequest().getQueryText();
        Agent agent = parseContext.getAgent();

        IntentClassifier classifier = createIntentClassifier();
        IntentType intentType = classifier.classify(queryText, agent);
        log.info("意图路由 queryText:{} intentType:{}", queryText, intentType);

        switch (intentType) {
            case CLEAR_QUERY:
                // A类: 明确数据查询，放行给后续 NL2SQLParser
                return;
            case VAGUE_QUERY:
                handleVagueQuery(parseContext);
                return;
            case META_QUESTION:
                handleMetaQuestion(parseContext, agent);
                return;
            case OUT_OF_SCOPE:
                handleOutOfScope(parseContext, agent);
                return;
            default:
                return;
        }
    }

    /** B类 模糊查询：返回开发中提示。TODO: 后续接入澄清/追问流程，引导用户补充指标/维度。 */
    private void handleVagueQuery(ParseContext parseContext) {
        SemanticParseInfo parseInfo = buildPlainTextParseInfo("该功能正在开发中，敬请期待。");
        parseInfo.getProperties().put(PROP_INTENT_TYPE, IntentType.VAGUE_QUERY.name());
        // TODO: 接入澄清/追问流程，根据缺失信息主动追问用户
        applyParseResult(parseContext, parseInfo);
    }

    /** C类 元问题：返回能力说明文本，并附带结构化 capabilityInfo 供前端卡片渲染。 */
    private void handleMetaQuestion(ParseContext parseContext, Agent agent) {
        CapabilityDescriptor descriptor = createCapabilityDescriptor();
        String capabilityText = descriptor.describe(agent);

        SemanticParseInfo parseInfo = buildPlainTextParseInfo(capabilityText);
        parseInfo.getProperties().put(PROP_INTENT_TYPE, IntentType.META_QUESTION.name());
        parseInfo.getProperties().put(PROP_CAPABILITY_INFO, buildCapabilityInfo(agent));
        applyParseResult(parseContext, parseInfo);
    }

    /** D类 越界/闲聊：返回友好拒绝话术。 */
    private void handleOutOfScope(ParseContext parseContext, Agent agent) {
        BoundaryResponder responder = createBoundaryResponder();
        String respondText = responder.respond(agent);

        SemanticParseInfo parseInfo = buildPlainTextParseInfo(respondText);
        parseInfo.getProperties().put(PROP_INTENT_TYPE, IntentType.OUT_OF_SCOPE.name());
        applyParseResult(parseContext, parseInfo);
    }

    /** 构造一个 queryMode=PLAIN_TEXT 的 SemanticParseInfo，并写入 textInfo。 */
    private SemanticParseInfo buildPlainTextParseInfo(String textInfo) {
        SemanticParseInfo parseInfo = new SemanticParseInfo();
        parseInfo.setQueryMode(PLAIN_TEXT_MODE);
        parseInfo.setId(1);
        parseInfo.setTextInfo(textInfo);
        return parseInfo;
    }

    /** 将 parseInfo 写入 response.selectedParses 并标记 COMPLETED。 */
    private void applyParseResult(ParseContext parseContext, SemanticParseInfo parseInfo) {
        parseContext.getResponse().setSelectedParses(Lists.newArrayList(parseInfo));
        parseContext.getResponse().setState(ParseResp.ParseState.COMPLETED);
    }

    /**
     * 组装结构化能力信息，供前端 CapabilityCard 渲染。 格式: {"dimensions": [...], "metrics": [...], "examples":
     * [...]}
     */
    private Map<String, Object> buildCapabilityInfo(Agent agent) {
        Map<String, Object> capabilityInfo = new HashMap<>();
        capabilityInfo.put("dimensions", getDimensionNames(agent));
        capabilityInfo.put("metrics", getMetricNames(agent));
        capabilityInfo.put("examples",
                Objects.isNull(agent.getExamples()) ? Lists.newArrayList() : agent.getExamples());
        return capabilityInfo;
    }

    /** 获取 Agent 绑定数据集的维度名称列表，失败返回空列表。protected 以便测试重写。 */
    protected List<String> getDimensionNames(Agent agent) {
        try {
            Set<Long> dataSetIds = agent.getDataSetIds();
            if (dataSetIds.isEmpty()) {
                return Lists.newArrayList();
            }
            SchemaService schemaService = ContextUtils.getBean(SchemaService.class);
            SemanticSchema schema = schemaService.getSemanticSchema(dataSetIds);
            return schema.getDimensions().stream().map(SchemaElement::getName)
                    .filter(StringUtils::isNotBlank).collect(Collectors.toList());
        } catch (Exception e) {
            log.warn("获取维度列表失败: {}", e.getMessage());
            return Lists.newArrayList();
        }
    }

    /** 获取 Agent 绑定数据集的指标名称列表，失败返回空列表。protected 以便测试重写。 */
    protected List<String> getMetricNames(Agent agent) {
        try {
            Set<Long> dataSetIds = agent.getDataSetIds();
            if (dataSetIds.isEmpty()) {
                return Lists.newArrayList();
            }
            SchemaService schemaService = ContextUtils.getBean(SchemaService.class);
            SemanticSchema schema = schemaService.getSemanticSchema(dataSetIds);
            return schema.getMetrics().stream().map(SchemaElement::getName)
                    .filter(StringUtils::isNotBlank).collect(Collectors.toList());
        } catch (Exception e) {
            log.warn("获取指标列表失败: {}", e.getMessage());
            return Lists.newArrayList();
        }
    }

    /** 创建 IntentClassifier。protected 以便单元测试重写返回桩件。 */
    protected IntentClassifier createIntentClassifier() {
        return new IntentClassifier();
    }

    /** 创建 CapabilityDescriptor。protected 以便单元测试重写返回桩件。 */
    protected CapabilityDescriptor createCapabilityDescriptor() {
        return new CapabilityDescriptor();
    }

    /** 创建 BoundaryResponder。protected 以便单元测试重写返回桩件。 */
    protected BoundaryResponder createBoundaryResponder() {
        return new BoundaryResponder();
    }
}
