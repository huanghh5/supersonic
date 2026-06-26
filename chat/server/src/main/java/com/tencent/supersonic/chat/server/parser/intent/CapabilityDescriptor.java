package com.tencent.supersonic.chat.server.parser.intent;

import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.common.util.ContextUtils;
import com.tencent.supersonic.headless.api.pojo.SchemaElement;
import com.tencent.supersonic.headless.api.pojo.SemanticSchema;
import com.tencent.supersonic.headless.server.service.SchemaService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 能力说明生成器。
 *
 * <p>
 * 不调用 LLM，基于 Agent 绑定数据集的维度/指标/示例问题纯模板拼接出一段 能力说明文本，用于回应 C 类元问题（用户询问系统能查什么）。
 */
@Slf4j
public class CapabilityDescriptor {

    /** 单类元素最多展示个数，超出部分以省略号表示 */
    private static final int MAX_DISPLAY = 5;

    /**
     * 生成能力说明文本。
     *
     * @param agent 当前会话绑定的 Agent
     * @return 能力说明文本
     */
    public String describe(Agent agent) {
        List<String> metrics = getMetricNames(agent);
        List<String> dimensions = getDimensionNames(agent);
        List<String> examples =
                Objects.isNull(agent.getExamples()) ? Collections.emptyList() : agent.getExamples();

        StringBuilder sb = new StringBuilder();
        sb.append("我可以帮您查询以下数据：\n\n");
        sb.append("📊 可查指标：").append(joinWithEllipsis(metrics)).append("\n");
        sb.append("📅 可查维度：").append(joinWithEllipsis(dimensions)).append("\n");

        if (!examples.isEmpty()) {
            sb.append("\n您可以这样问我：\n");
            for (String example : examples) {
                sb.append("• ").append(example).append("\n");
            }
        }

        return sb.toString();
    }

    private String joinWithEllipsis(List<String> elements) {
        if (elements == null || elements.isEmpty()) {
            return "暂无";
        }
        List<String> display = elements.stream().limit(MAX_DISPLAY).collect(Collectors.toList());
        String joined = String.join("、", display);
        return joined + "...";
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
