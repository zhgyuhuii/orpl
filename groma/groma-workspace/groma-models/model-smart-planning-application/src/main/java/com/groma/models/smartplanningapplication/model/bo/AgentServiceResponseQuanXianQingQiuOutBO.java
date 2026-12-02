package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「响应权限请求」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "VQqMpq3XBQ6jtkxZR47#outBo",
        zhName = "响应权限请求输出BO",
        kind = "OUT_BO"
)
public final class AgentServiceResponseQuanXianQingQiuOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：结果
     */
    private final boolean result;

    public AgentServiceResponseQuanXianQingQiuOutBO(boolean succeeded, boolean result) {
        this.succeeded = succeeded;
        this.result = result;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public boolean getResult() {
        return this.result;
    }
}
