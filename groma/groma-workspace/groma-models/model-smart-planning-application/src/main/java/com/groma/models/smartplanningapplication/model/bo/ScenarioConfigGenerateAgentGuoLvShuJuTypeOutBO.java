package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「过滤数据类型」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "269dca64d8b04b2daa6597bf50d478b2#outBo",
        zhName = "过滤数据类型输出BO",
        kind = "OUT_BO"
)
public final class ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：是否过滤
     */
    private final boolean guoLv;

    public ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO(boolean succeeded, boolean guoLv) {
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
