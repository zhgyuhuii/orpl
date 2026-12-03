package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「除法」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "54758b0729ed4c77a54775993a005175#outBo",
        zhName = "除法输出BO",
        kind = "OUT_BO"
)
public final class CalculatorChuFaOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：结果
     */
    private final double result;

    public CalculatorChuFaOutBO(boolean succeeded, double result) {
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
