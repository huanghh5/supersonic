package com.tencent.supersonic.chat.server.parser;

import com.tencent.supersonic.chat.api.pojo.request.ChatParseReq;
import com.tencent.supersonic.chat.api.pojo.response.ChatParseResp;
import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.chat.server.parser.intent.IntentClassifier;
import com.tencent.supersonic.chat.server.parser.intent.IntentType;
import com.tencent.supersonic.chat.server.pojo.ParseContext;
import com.tencent.supersonic.headless.api.pojo.SemanticParseInfo;
import com.tencent.supersonic.headless.api.pojo.response.ParseResp;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

/**
 * IntentRouterParser 单元测试。
 *
 * <p>
 * 风格与 {@code IntentTextExecutorTest} 一致：使用 junit4，不引入 mockito， 通过子类重写
 * {@link IntentRouterParser#createIntentClassifier()} 注入返回固定意图的桩件， 覆盖 A/B/C/D 四类意图的分支行为。
 */
public class IntentRouterParserTest {

    private static final String PLAIN_TEXT_MODE = "PLAIN_TEXT";

    /** 构造一个 ParseContext，request 含 queryText，agent 已设置但无 toolConfig。 */
    private ParseContext buildContext(String queryText) {
        ChatParseReq request = new ChatParseReq();
        request.setQueryText(queryText);
        ChatParseResp response = new ChatParseResp(1L);
        ParseContext context = new ParseContext(request, response);
        context.setAgent(new Agent());
        return context;
    }

    /** 构造一个 IntentRouterParser 子类，其 IntentClassifier.classify 固定返回指定意图。 */
    private IntentRouterParser createParser(IntentType intentType) {
        return new IntentRouterParser() {
            @Override
            protected IntentClassifier createIntentClassifier() {
                return new IntentClassifier() {
                    @Override
                    public IntentType classify(String queryText, Agent agent) {
                        return intentType;
                    }
                };
            }
        };
    }

    /** A类 明确查询：不修改 parseContext，selectedParses 仍为空。 */
    @Test
    public void parse_clearQuery_leavesSelectedParsesEmpty() {
        ParseContext context = buildContext("上个月各城市销售额");

        createParser(IntentType.CLEAR_QUERY).parse(context);

        Assert.assertTrue(context.getResponse().getSelectedParses().isEmpty());
        // 未设置 state，仍为默认 PENDING
        Assert.assertEquals(ParseResp.ParseState.PENDING, context.getResponse().getState());
    }

    /** B类 模糊查询：设置 selectedParses，queryMode=PLAIN_TEXT，textInfo 含"开发中"，state=COMPLETED。 */
    @Test
    public void parse_vagueQuery_setsPlainTextWithDevText() {
        ParseContext context = buildContext("看一下数据");

        createParser(IntentType.VAGUE_QUERY).parse(context);

        List<SemanticParseInfo> parses = context.getResponse().getSelectedParses();
        Assert.assertFalse(parses.isEmpty());
        SemanticParseInfo parseInfo = parses.get(0);
        Assert.assertEquals(PLAIN_TEXT_MODE, parseInfo.getQueryMode());
        Assert.assertTrue(parseInfo.getTextInfo().contains("开发中"));
        Assert.assertEquals(ParseResp.ParseState.COMPLETED, context.getResponse().getState());
    }

    /** C类 元问题：设置 selectedParses，queryMode=PLAIN_TEXT，state=COMPLETED。 */
    @Test
    public void parse_metaQuestion_setsPlainTextCompleted() {
        ParseContext context = buildContext("你能查什么数据");

        createParser(IntentType.META_QUESTION).parse(context);

        List<SemanticParseInfo> parses = context.getResponse().getSelectedParses();
        Assert.assertFalse(parses.isEmpty());
        SemanticParseInfo parseInfo = parses.get(0);
        Assert.assertEquals(PLAIN_TEXT_MODE, parseInfo.getQueryMode());
        Assert.assertNotNull(parseInfo.getTextInfo());
        Assert.assertEquals(ParseResp.ParseState.COMPLETED, context.getResponse().getState());
    }

    /** D类 越界闲聊：设置 selectedParses，queryMode=PLAIN_TEXT，state=COMPLETED。 */
    @Test
    public void parse_outOfScope_setsPlainTextCompleted() {
        ParseContext context = buildContext("今天天气怎么样");

        createParser(IntentType.OUT_OF_SCOPE).parse(context);

        List<SemanticParseInfo> parses = context.getResponse().getSelectedParses();
        Assert.assertFalse(parses.isEmpty());
        SemanticParseInfo parseInfo = parses.get(0);
        Assert.assertEquals(PLAIN_TEXT_MODE, parseInfo.getQueryMode());
        Assert.assertNotNull(parseInfo.getTextInfo());
        Assert.assertEquals(ParseResp.ParseState.COMPLETED, context.getResponse().getState());
    }
}
