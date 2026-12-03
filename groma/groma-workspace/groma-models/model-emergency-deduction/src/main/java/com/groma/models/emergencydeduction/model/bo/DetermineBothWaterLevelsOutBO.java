package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「确定两端水位」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "f3209b88378344bf9007d2f37a14b396#outBo",
        zhName = "确定两端水位输出BO",
        kind = "OUT_BO"
)
public final class DetermineBothWaterLevelsOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：第一侧水面高程
     */
    private final double firstSideWaterLevel;

    /**
     * 输出形参：第二侧水面高程
     */
    private final double secondSideWaterLevel;

    public DetermineBothWaterLevelsOutBO(boolean succeeded, double firstSideWaterLevel,
            double secondSideWaterLevel) {
        this.succeeded = succeeded;
        this.firstSideWaterLevel = firstSideWaterLevel;
        this.secondSideWaterLevel = secondSideWaterLevel;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public double getFirstSideWaterLevel() {
        return this.firstSideWaterLevel;
    }

    public double getSecondSideWaterLevel() {
        return this.secondSideWaterLevel;
    }
}
