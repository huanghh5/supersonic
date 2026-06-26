package com.tencent.supersonic.chat.server.parser.intent;

import com.tencent.supersonic.chat.server.agent.Agent;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 越界响应器。
 *
 * <p>
 * 不调用 LLM，返回固定的友好拒绝话术，并附上 Agent 配置的示例问题引导用户 重新提问。用于回应 D 类越界/闲聊意图。
 */
@Slf4j
public class BoundaryResponder {

    /**
     * 生成越界友好拒绝话术。
     *
     * @param agent 当前会话绑定的 Agent
     * @return 拒绝话术，含示例问题引导
     */
    public String respond(Agent agent) {
        List<String> examples =
                Objects.isNull(agent.getExamples()) ? Collections.emptyList() : agent.getExamples();

        StringBuilder sb = new StringBuilder();
        sb.append("抱歉，我目前只能回答与数据查询相关的问题。\n");

        if (!examples.isEmpty()) {
            sb.append("\n您可以试试问我：\n");
            for (String example : examples) {
                sb.append("• ").append(example).append("\n");
            }
        }

        return sb.toString();
    }
}
