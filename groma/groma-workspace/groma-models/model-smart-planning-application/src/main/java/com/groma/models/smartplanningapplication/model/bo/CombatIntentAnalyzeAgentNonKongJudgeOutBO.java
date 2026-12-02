package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「非空判断」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "e1ba4f783dc042a0b11c8731a1b67cc4#outBo",
        zhName = "非空判断输出BO",
        kind = "OUT_BO"
)
public final class CombatIntentAnalyzeAgentNonKongJudgeOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：判断结果
     */
    private final boolean judgeResult;

    public CombatIntentAnalyzeAgentNonKongJudgeOutBO(boolean succeeded, boolean judgeResult) {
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
