package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「过滤数据类型」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "Et6agC23COkJj06kUMt#outBo",
        zhName = "过滤数据类型输出BO",
        kind = "OUT_BO"
)
public final class CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：是否过滤
     */
    private final boolean guoLv;

    public CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO(boolean succeeded, boolean guoLv) {
        this.succeeded = succeeded;
        this.guoLv = guoLv;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public boolean getGuoLv() {
        return this.guoLv;
    }
}
