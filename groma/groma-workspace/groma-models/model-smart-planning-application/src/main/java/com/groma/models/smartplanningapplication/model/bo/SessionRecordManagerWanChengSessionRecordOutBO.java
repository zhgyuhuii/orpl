package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;

/**
 * 过程「完成会话记录」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "b78c46f2cc964d1ebcfcf4ba9d25f8af#outBo",
        zhName = "完成会话记录输出BO",
        kind = "OUT_BO"
)
public final class SessionRecordManagerWanChengSessionRecordOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：当前会话记录
     */
    private final SessionRecordEntity currentSessionRecord;

    public SessionRecordManagerWanChengSessionRecordOutBO(boolean succeeded,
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
