package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「中止当前消息」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "ngFBq8qkGGHEivVx96u#outBo",
        zhName = "中止当前消息输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceZhongZhiCurrentXiaoXiOutBO {
    private final boolean succeeded1;

    /**
     * 输出形参：是否成功
     */
    private final boolean succeeded;

    public AgentServiceZhongZhiCurrentXiaoXiOutBO(boolean succeeded1, boolean succeeded) {
        this.succeeded1 = succeeded1;
        this.succeeded = succeeded;
    }

    public boolean isSucceeded() {
        return this.succeeded1;
    }

    public boolean getSucceeded() {
        return this.succeeded;
    }
}
