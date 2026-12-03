package com.groma.base.common.agent;

/**
 * 智能体会话流式单帧（1202-7 挂账收割）：SSE 事件流的最小语义单元——
 * batchNo 为会话内递增批次号（画布 局部对象.批次号 event=v 订阅的驱动键）、
 * dataType 为帧类型（text/thinking/tool_call/tool_result/delta/done 等服务方语义）、
 * content 为本帧增量文本；done 帧表示流结束。
 */
public record AgentStreamFrame(long batchNo, String dataType, String content) {

    /** 流结束帧（服务方 [DONE] 哨兵归一） */
    public static final String TYPE_DONE = "done";

    public boolean isDone() {
        return TYPE_DONE.equals(dataType);
    }
}
