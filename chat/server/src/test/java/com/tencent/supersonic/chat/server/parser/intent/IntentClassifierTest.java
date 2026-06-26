package com.tencent.supersonic.chat.server.parser.intent;

import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.common.pojo.ChatApp;
import dev.langchain4j.model.input.Prompt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * IntentClassifier 单元测试。
 *
 * <p>
 * chat-server 模块未传递 mockito 依赖，故通过子类重写 {@link IntentClassifier#invokeLLM} 模拟 LLM 返回，验证四类分类结果及降级逻辑。
 */
public class IntentClassifierTest {

    /** 构造一个用固定 LLM 响应进行分类的分类器 */
    private IntentType classifyWithResponse(String llmResponse) {
        IntentClassifier classifier = new IntentClassifier() {
            @Override
            protected String invokeLLM(ChatApp chatApp, Prompt prompt) {
                return llmResponse;
            }
        };
        Agent agent = new Agent();
        return classifier.classify("测试问题", agent);
    }

    @Test
    void testClassifyA_ReturnsClearQuery() {
        assertEquals(IntentType.CLEAR_QUERY, classifyWithResponse("A"));
    }

    @Test
    void testClassifyB_ReturnsVagueQuery() {
        assertEquals(IntentType.VAGUE_QUERY, classifyWithResponse("B"));
    }

    @Test
    void testClassifyC_ReturnsMetaQuestion() {
        assertEquals(IntentType.META_QUESTION, classifyWithResponse("C"));
    }

    @Test
    void testClassifyD_ReturnsOutOfScope() {
        assertEquals(IntentType.OUT_OF_SCOPE, classifyWithResponse("D"));
    }

    @Test
    void testClassifyLowercaseLetter_NormalizedToIntent() {
        assertEquals(IntentType.META_QUESTION, classifyWithResponse("c"));
    }

    @Test
    void testClassifyWithSurroundingText_UsesFirstLetter() {
        // LLM 可能返回 "A. 明确数据查询" 这样的带解释内容
        assertEquals(IntentType.CLEAR_QUERY, classifyWithResponse("A. 明确数据查询"));
        assertEquals(IntentType.OUT_OF_SCOPE, classifyWithResponse("D 越界闲聊"));
    }

    @Test
    void testClassifyUnparsableResponse_DefaultsToClearQuery() {
        assertEquals(IntentType.CLEAR_QUERY, classifyWithResponse("无法分类"));
    }

    @Test
    void testClassifyBlankResponse_DefaultsToClearQuery() {
        assertEquals(IntentType.CLEAR_QUERY, classifyWithResponse(""));
        assertEquals(IntentType.CLEAR_QUERY, classifyWithResponse(null));
    }

    @Test
    void testClassifyLLMException_DefaultsToClearQuery() {
        IntentClassifier classifier = new IntentClassifier() {
            @Override
            protected String invokeLLM(ChatApp chatApp, Prompt prompt) {
                throw new RuntimeException("LLM 服务不可用");
            }
        };
        Agent agent = new Agent();
        assertEquals(IntentType.CLEAR_QUERY, classifier.classify("测试问题", agent));
    }
}
