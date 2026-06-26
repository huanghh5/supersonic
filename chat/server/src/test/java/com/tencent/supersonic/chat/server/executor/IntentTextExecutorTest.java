package com.tencent.supersonic.chat.server.executor;

import com.tencent.supersonic.chat.api.pojo.response.QueryResult;
import com.tencent.supersonic.chat.server.pojo.ExecuteContext;
import com.tencent.supersonic.headless.api.pojo.SemanticParseInfo;
import com.tencent.supersonic.headless.api.pojo.response.QueryState;
import org.junit.Assert;
import org.junit.Test;

/**
 * IntentTextExecutor 单元测试。
 *
 * <p>
 * 覆盖 accept 的三种判定场景以及 execute 的关键字段透传逻辑。
 */
public class IntentTextExecutorTest {

    private static final String PLAIN_TEXT_MODE = "PLAIN_TEXT";

    private IntentTextExecutor executor = new IntentTextExecutor();

    /** 构造一个带指定 queryMode 与 textInfo 的 ExecuteContext。 */
    private ExecuteContext buildContext(String queryMode, String textInfo) {
        ExecuteContext context = new ExecuteContext(null);
        SemanticParseInfo parseInfo = new SemanticParseInfo();
        parseInfo.setQueryMode(queryMode);
        parseInfo.setTextInfo(textInfo);
        context.setParseInfo(parseInfo);
        return context;
    }

    /** accept 在 queryMode=PLAIN_TEXT 且 textInfo 非空时返回 true。 */
    @Test
    public void accept_plainTextModeWithNonEmptyTextInfo_returnsTrue() {
        ExecuteContext context = buildContext(PLAIN_TEXT_MODE, "你好，这是意图路由的文本结果");
        Assert.assertTrue(executor.accept(context));
    }

    /** accept 在 queryMode 非 PLAIN_TEXT 时返回 false。 */
    @Test
    public void accept_nonPlainTextMode_returnsFalse() {
        ExecuteContext context = buildContext("LLM_S2SQL", "不应被接受");
        Assert.assertFalse(executor.accept(context));
    }

    /** accept 在 textInfo 为空时返回 false。 */
    @Test
    public void accept_emptyTextInfo_returnsFalse() {
        ExecuteContext context = buildContext(PLAIN_TEXT_MODE, "");
        Assert.assertFalse(executor.accept(context));

        // textInfo 为 null 时同样不应被接受
        ExecuteContext nullTextContext = buildContext(PLAIN_TEXT_MODE, null);
        Assert.assertFalse(executor.accept(nullTextContext));
    }

    /** execute 正确将 textInfo 设入 QueryResult.textResult。 */
    @Test
    public void execute_setsTextResultFromTextInfo() {
        String textInfo = "这是 parser 写入的文本内容";
        ExecuteContext context = buildContext(PLAIN_TEXT_MODE, textInfo);

        QueryResult result = executor.execute(context);

        Assert.assertNotNull(result);
        Assert.assertEquals(textInfo, result.getTextResult());
        Assert.assertEquals(PLAIN_TEXT_MODE, result.getQueryMode());
    }

    /** execute 返回的 QueryResult.queryState 为 SUCCESS。 */
    @Test
    public void execute_returnsSuccessQueryState() {
        ExecuteContext context = buildContext(PLAIN_TEXT_MODE, "任意文本");

        QueryResult result = executor.execute(context);

        Assert.assertNotNull(result);
        Assert.assertEquals(QueryState.SUCCESS, result.getQueryState());
    }
}
