package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;

/**
 * 过程「进入会话生成状态」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "1c4a8f0fdc0d45d3830022092e4894f7#outBo",
        zhName = "进入会话生成状态输出BO",
        kind = "OUT_BO"
)
public final class SessionRecordManagerJinRuHuiHuaGenerateStateOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：当前会话记录
     */
    private final SessionRecordEntity currentSessionRecord;

    public SessionRecordManagerJinRuHuiHuaGenerateStateOutBO(boolean succeeded,
            SessionRecordEntity currentSessionRecord) {
        this.succeeded = succeeded;
        this.currentSessionRecord = currentSessionRecord;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public SessionRecordEntity getCurrentSessionRecord() {
        return this.currentSessionRecord;
    }
}
