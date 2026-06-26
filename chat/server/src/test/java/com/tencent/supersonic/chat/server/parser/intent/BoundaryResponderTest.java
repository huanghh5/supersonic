package com.tencent.supersonic.chat.server.parser.intent;

import com.tencent.supersonic.chat.server.agent.Agent;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * BoundaryResponder 单元测试。
 *
 * <p>
 * 验证越界拒绝话术包含固定友好提示及 Agent 配置的示例问题引导。
 */
public class BoundaryResponderTest {

    @Test
    void testRespondContainsApologyAndExamples() {
        BoundaryResponder responder = new BoundaryResponder();
        Agent agent = new Agent();
        agent.setExamples(Arrays.asList("上个月各城市销售额是多少？", "哪个商品品类销量最高？"));

        String result = responder.respond(agent);

        assertTrue(result.contains("抱歉"), "应包含友好拒绝话术");
        assertTrue(result.contains("数据查询"), "应包含能力范围说明");
        assertTrue(result.contains("您可以试试问我"), "应包含引导标题");
        assertTrue(result.contains("上个月各城市销售额是多少？"), "应包含第一个示例问题");
        assertTrue(result.contains("哪个商品品类销量最高？"), "应包含第二个示例问题");
    }

    @Test
    void testRespondWithoutExamples_OmitsGuideSection() {
        BoundaryResponder responder = new BoundaryResponder();
        Agent agent = new Agent();
        agent.setExamples(Collections.emptyList());

        String result = responder.respond(agent);

        assertTrue(result.contains("抱歉"), "无示例时仍应包含拒绝话术");
        assertTrue(!result.contains("您可以试试问我"), "无示例时不应包含引导标题");
    }
}
