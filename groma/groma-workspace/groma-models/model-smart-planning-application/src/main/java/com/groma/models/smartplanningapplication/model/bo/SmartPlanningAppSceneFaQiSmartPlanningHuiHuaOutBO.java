package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「发起智能筹划会话」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "3KzRbQVjm5pJADHZbue#outBo",
        zhName = "发起智能筹划会话输出BO",
        kind = "OUT_BO"
)
public final class SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：会话
     */
    private final String huiHua;

    public SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO(boolean succeeded, String huiHua) {
        this.succeeded = succeeded;
        this.huiHua = huiHua;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getHuiHua() {
        return this.huiHua;
    }
}
