package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「创建会话」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "U5LBQc1EkEarJ9G0Ax1#outBo",
        zhName = "创建会话输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceCreateHuiHuaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：sessionId
     */
    private final String sessionId;

    /**
     * 输出形参：状态
     */
    private final String state;

    /**
     * 输出形参：时间戳
     */
    private final String timeChuo;

    public AgentServiceCreateHuiHuaOutBO(boolean succeeded, String sessionId, String state,
            String timeChuo) {
        this.succeeded = succeeded;
        this.sessionId = sessionId;
        this.state = state;
        this.timeChuo = timeChuo;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getState() {
        return this.state;
    }

    public String getTimeChuo() {
        return this.timeChuo;
    }
}
