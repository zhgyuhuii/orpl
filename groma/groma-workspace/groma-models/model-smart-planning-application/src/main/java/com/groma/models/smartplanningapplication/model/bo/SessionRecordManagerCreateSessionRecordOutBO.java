package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;

/**
 * 过程「创建会话记录」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "97168cec377e44a09bb3a13402c8e441#outBo",
        zhName = "创建会话记录输出BO",
        kind = "OUT_BO"
)
public final class SessionRecordManagerCreateSessionRecordOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：当前会话记录
     */
    private final SessionRecordEntity currentSessionRecord;

    public SessionRecordManagerCreateSessionRecordOutBO(boolean succeeded,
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
