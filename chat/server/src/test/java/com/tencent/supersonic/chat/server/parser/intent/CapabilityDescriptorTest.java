package com.tencent.supersonic.chat.server.parser.intent;

import com.tencent.supersonic.chat.server.agent.Agent;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CapabilityDescriptor 单元测试。
 *
 * <p>
 * 通过子类重写 {@link CapabilityDescriptor#getMetricNames} /
 * {@link CapabilityDescriptor#getDimensionNames} 模拟 SchemaService 返回，验证能力说明 文本包含维度、指标与示例问题。
 */
public class CapabilityDescriptorTest {

    private CapabilityDescriptor createDescriptor(List<String> metrics, List<String> dimensions) {
        return new CapabilityDescriptor() {
            @Override
            protected List<String> getMetricNames(Agent agent) {
                return metrics;
            }

            @Override
            protected List<String> getDimensionNames(Agent agent) {
                return dimensions;
            }
        };
    }

    @Test
    void testDescribeContainsMetricsDimensionsAndExamples() {
        CapabilityDescriptor descriptor = createDescriptor(Arrays.asList("销售额", "订单量", "退款金额"),
                Arrays.asList("城市", "商品品类", "支付方式"));
        Agent agent = new Agent();
        agent.setExamples(Arrays.asList("上个月各城市销售额是多少？", "哪个商品品类销量最高？"));

        String result = descriptor.describe(agent);

        assertTrue(result.contains("可查指标"), "应包含可查指标标题");
        assertTrue(result.contains("销售额"), "应包含指标名称");
        assertTrue(result.contains("订单量"), "应包含指标名称");
        assertTrue(result.contains("可查维度"), "应包含可查维度标题");
        assertTrue(result.contains("城市"), "应包含维度名称");
        assertTrue(result.contains("商品品类"), "应包含维度名称");
        assertTrue(result.contains("您可以这样问我"), "应包含示例问题标题");
        assertTrue(result.contains("上个月各城市销售额是多少？"), "应包含示例问题");
        assertTrue(result.contains("哪个商品品类销量最高？"), "应包含示例问题");
    }

    @Test
    void testDescribeWithEmptySchema_ShowsPlaceholder() {
        CapabilityDescriptor descriptor =
                createDescriptor(Collections.emptyList(), Collections.emptyList());
        Agent agent = new Agent();

        String result = descriptor.describe(agent);

        assertTrue(result.contains("暂无"), "无指标时应展示占位符");
        assertTrue(result.contains("我可以帮您查询以下数据"), "应包含能力说明开头");
    }

    @Test
    void testDescribeWithoutExamples_OmitsExamplesSection() {
        CapabilityDescriptor descriptor =
                createDescriptor(Arrays.asList("销售额"), Arrays.asList("城市"));
        Agent agent = new Agent();

        String result = descriptor.describe(agent);

        assertTrue(result.contains("销售额"), "应包含指标");
        assertTrue(!result.contains("您可以这样问我"), "无示例时不应包含示例标题");
    }
}
