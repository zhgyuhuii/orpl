package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「健康检查」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "ubmhhAoQVtHwWA4gM1h#outBo",
        zhName = "健康检查输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceJianKangJianChaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：时间戳
     */
    private final String timeChuo;

    /**
     * 输出形参：状态
     */
    private final String state;

    public AgentServiceJianKangJianChaOutBO(boolean succeeded, String timeChuo, String state) {
        this.succeeded = succeeded;
        this.timeChuo = timeChuo;
        this.state = state;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getTimeChuo() {
        return this.timeChuo;
    }

    public String getState() {
        return this.state;
    }
}
