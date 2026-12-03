package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「乘法」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "947301348f2840e29de54e12517a8d4b#outBo",
        zhName = "乘法输出BO",
        kind = "OUT_BO"
)
public final class CalculatorChengFaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：结果
     */
    private final double result;

    public CalculatorChengFaOutBO(boolean succeeded, double result) {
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
