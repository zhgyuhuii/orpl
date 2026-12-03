package com.groma.models.computeqiaigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「加法」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "90c6614f36484147a34e9dad1dccffb2#outBo",
        zhName = "加法输出BO",
        kind = "OUT_BO"
)
public final class ComputeQiJiaFaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：结果
     */
    private final double result;

    public ComputeQiJiaFaOutBO(boolean succeeded, double result) {
        this.succeeded = succeeded;
        this.result = result;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public double getResult() {
        return this.result;
    }
}
