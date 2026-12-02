package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;

/**
 * 过程「更新会话过程内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "1519c5a6cbe7440fb8d85d351506fec5#outBo",
        zhName = "更新会话过程内容输出BO",
        kind = "OUT_BO"
)
public final class SessionRecordManagerUpdateHuiHuaProcedureContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：当前会话记录
     */
    private final SessionRecordEntity currentSessionRecord;

    public SessionRecordManagerUpdateHuiHuaProcedureContentOutBO(boolean succeeded,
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
