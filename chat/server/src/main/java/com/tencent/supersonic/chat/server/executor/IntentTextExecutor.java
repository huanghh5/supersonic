package com.tencent.supersonic.chat.server.executor;

import com.tencent.supersonic.chat.api.pojo.response.QueryResult;
import com.tencent.supersonic.chat.server.pojo.ExecuteContext;
import com.tencent.supersonic.headless.api.pojo.response.QueryState;
import org.apache.commons.lang3.StringUtils;

/**
 * 意图文本执行器。
 *
 * <p>
 * 用于处理 queryMode 为 PLAIN_TEXT 的语义解析结果，将 parser 阶段写入的 textInfo 直接透传为 QueryResult.textResult，供前端展示。
 *
 * <p>
 * 与 {@link PlainTextExecutor} 的区别：本执行器不注册任何 ChatApp，因此不受 ChatApp.enable 门控影响；同时也不调用 LLM，仅做文本透传。这样即使
 * PlainTextExecutor 因 ChatApp 默认 enable(false) 而在 execute 中返回 null，本执行器仍能产出有效结果， 解决 PLAIN_TEXT
 * 执行链路断裂的问题。
 */
public class IntentTextExecutor implements ChatQueryExecutor {

    private static final String PLAIN_TEXT_MODE = "PLAIN_TEXT";

    @Override
    public boolean accept(ExecuteContext executeContext) {
        // 仅当 queryMode 为 PLAIN_TEXT 且 parser 已写入非空 textInfo 时才接收
        if (executeContext == null || executeContext.getParseInfo() == null) {
            return false;
        }
        String queryMode = executeContext.getParseInfo().getQueryMode();
        String textInfo = executeContext.getParseInfo().getTextInfo();
        return PLAIN_TEXT_MODE.equals(queryMode) && StringUtils.isNotBlank(textInfo);
    }

    @Override
    public QueryResult execute(ExecuteContext executeContext) {
        // 直接读取 parser 阶段写入的文本内容，不依赖 ChatApp 配置，不调用 LLM
        String textInfo = executeContext.getParseInfo().getTextInfo();

        QueryResult queryResult = new QueryResult();
        queryResult.setQueryState(QueryState.SUCCESS);
        queryResult.setQueryMode(PLAIN_TEXT_MODE);
        queryResult.setTextResult(textInfo);
        // 将 parseInfo（含 properties.intentType / properties.capabilityInfo）设入 chatContext，
        // 供前端通过 data.chatContext.properties 读取结构化数据
        queryResult.setChatContext(executeContext.getParseInfo());

        return queryResult;
    }
}
