package com.groma.models.calculatoraigoujianmoxing.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「乘法」响应出参 VO
 */
@Schema(
        title = "乘法响应结果"
)
@GromaMeta(
        id = "947301348f2840e29de54e12517a8d4b#resp_chengFa",
        zhName = "乘法出参",
        kind = "RESP_VO"
)
public class CalculatorZongHeCeShiChengFaRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "结果"
    )
    @GromaMeta(
            id = "8b09d6cb392048faa97324fecf0185fb",
            zhName = "结果",
            kind = "PARAM_OUT",
            direction = "OUT"
    )
    private double result;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public double getResult() {
        return this.result;
    }

    public void setResult(double value) {
        this.result = value;
    }
}
