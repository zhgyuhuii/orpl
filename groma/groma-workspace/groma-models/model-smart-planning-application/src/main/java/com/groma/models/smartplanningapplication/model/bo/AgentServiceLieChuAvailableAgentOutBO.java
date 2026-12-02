package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.smartplanningapplication.model.entity.AgentlbEntity;
import java.util.List;

/**
 * 过程「列出可用agent」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "QJsYCzHU5eiWKjxYiqr#outBo",
        zhName = "列出可用agent输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceLieChuAvailableAgentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：agent列表
     */
    private final List<AgentlbEntity> agentList;

    public AgentServiceLieChuAvailableAgentOutBO(boolean succeeded, List<AgentlbEntity> agentList) {
        this.succeeded = succeeded;
        this.agentList = agentList;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public List<AgentlbEntity> getAgentList() {
        return this.agentList;
    }
}
