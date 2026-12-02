package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「获取会话详情」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "UWZHPC5VngSnMdV3mRz#outBo",
        zhName = "获取会话详情输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceFetchHuiHuaXiangQingOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：工作路径
     */
    private final String gongZuoPath;

    /**
     * 输出形参：上次活跃时间
     */
    private final String shangCiHuoYueTime;

    /**
     * 输出形参：agent名称
     */
    private final String agentName;

    /**
     * 输出形参：创建时间
     */
    private final String createTime;

    public AgentServiceFetchHuiHuaXiangQingOutBO(boolean succeeded, String gongZuoPath,
            String shangCiHuoYueTime, String agentName, String createTime) {
        this.succeeded = succeeded;
        this.gongZuoPath = gongZuoPath;
        this.shangCiHuoYueTime = shangCiHuoYueTime;
        this.agentName = agentName;
        this.createTime = createTime;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getGongZuoPath() {
        return this.gongZuoPath;
    }

    public String getShangCiHuoYueTime() {
        return this.shangCiHuoYueTime;
    }

    public String getAgentName() {
        return this.agentName;
    }

    public String getCreateTime() {
        return this.createTime;
    }
}
