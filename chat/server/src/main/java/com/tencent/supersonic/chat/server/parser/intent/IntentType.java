package com.tencent.supersonic.chat.server.parser.intent;

/**
 * 用户查询意图分类。
 *
 * <p>
 * 意图路由层依据该枚举将用户输入分发到不同处理链路：
 * <ul>
 * <li>{@link #CLEAR_QUERY} - 放行给 NL2SQL 执行数据查询</li>
 * <li>{@link #VAGUE_QUERY} - 触发澄清/追问流程</li>
 * <li>{@link #META_QUESTION} - 生成能力说明文本</li>
 * <li>{@link #OUT_OF_SCOPE} - 返回友好拒绝话术</li>
 * </ul>
 */
public enum IntentType {
    /** A类: 明确数据查询，用户清楚说出指标/维度/时间范围，可直接转SQL */
    CLEAR_QUERY,
    /** B类: 模糊/不完整查询，缺少关键指标或维度 */
    VAGUE_QUERY,
    /** C类: 元问题，询问系统能问什么/会什么 */
    META_QUESTION,
    /** D类: 越界/闲聊，与数据查询无关 */
    OUT_OF_SCOPE
}
