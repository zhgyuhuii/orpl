package com.groma.models.calculatoraigoujianmoxing.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「除法」响应出参 VO
 */
@Schema(
        title = "除法响应结果"
)
@GromaMeta(
        id = "54758b0729ed4c77a54775993a005175#resp_chuFa",
        zhName = "除法出参",
        kind = "RESP_VO"
)
public class CalculatorZongHeCeShiChuFaRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "结果"
    )
    @GromaMeta(
            id = "3c57be801e4e4175b60aec792d61cf66",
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
