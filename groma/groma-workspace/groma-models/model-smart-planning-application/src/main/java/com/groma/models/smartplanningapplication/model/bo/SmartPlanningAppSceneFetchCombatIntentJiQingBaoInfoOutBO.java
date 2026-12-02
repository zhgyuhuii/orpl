package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「获取作战意图及情报信息」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "c1cd44f6445740bf98e7d5e528e62bc3#outBo",
        zhName = "获取作战意图及情报信息输出BO",
        kind = "OUT_BO"
)
public final class SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：请求文字
     */
    private final String qingQiuWenZi;

    public SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO(boolean succeeded,
            String qingQiuWenZi) {
        this.succeeded = succeeded;
        this.qingQiuWenZi = qingQiuWenZi;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getQingQiuWenZi() {
        return this.qingQiuWenZi;
    }
}
