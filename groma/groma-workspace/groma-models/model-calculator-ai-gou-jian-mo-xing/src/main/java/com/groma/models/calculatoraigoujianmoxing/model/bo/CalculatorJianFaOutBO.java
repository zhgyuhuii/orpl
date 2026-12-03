package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「减法」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "4ef0214d5b10446987512f70b87416ee#outBo",
        zhName = "减法输出BO",
        kind = "OUT_BO"
)
public final class CalculatorJianFaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：结果
     */
    private final double result;

    public CalculatorJianFaOutBO(boolean succeeded, double result) {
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
