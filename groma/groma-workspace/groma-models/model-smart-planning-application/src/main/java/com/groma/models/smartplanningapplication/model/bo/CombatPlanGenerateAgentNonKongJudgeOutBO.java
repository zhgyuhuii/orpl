package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「非空判断」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "7181cfbba0994e38b1aae0e2b329eeba#outBo",
        zhName = "非空判断输出BO",
        kind = "OUT_BO"
)
public final class CombatPlanGenerateAgentNonKongJudgeOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：判断结果
     */
    private final boolean judgeResult;

    public CombatPlanGenerateAgentNonKongJudgeOutBO(boolean succeeded, boolean judgeResult) {
        this.succeeded = succeeded;
        this.judgeResult = judgeResult;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public boolean getJudgeResult() {
        return this.judgeResult;
    }
}
