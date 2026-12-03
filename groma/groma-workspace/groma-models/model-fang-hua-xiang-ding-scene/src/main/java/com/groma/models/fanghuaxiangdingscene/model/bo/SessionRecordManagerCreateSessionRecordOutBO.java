package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;

/**
 * 过程「创建会话记录」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "LP940vfglK732MqQRWV#outBo",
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
