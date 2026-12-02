package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.smartplanningapplication.model.entity.SessionlbEntity;
import java.util.List;

/**
 * 过程「列出活跃会话」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "JQk3dCcQqbbCbtFG74s#outBo",
        zhName = "列出活跃会话输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceLieChuHuoYueHuiHuaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：session列表
     */
    private final List<SessionlbEntity> sessionList;

    public AgentServiceLieChuHuoYueHuiHuaOutBO(boolean succeeded,
            List<SessionlbEntity> sessionList) {
        this.succeeded = succeeded;
        this.sessionList = sessionList;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public List<SessionlbEntity> getSessionList() {
        return this.sessionList;
    }
}
