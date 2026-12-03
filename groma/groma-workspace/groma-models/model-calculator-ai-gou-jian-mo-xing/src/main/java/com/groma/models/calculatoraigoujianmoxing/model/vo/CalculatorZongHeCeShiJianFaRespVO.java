package com.groma.models.calculatoraigoujianmoxing.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「减法」响应出参 VO
 */
@Schema(
        title = "减法响应结果"
)
@GromaMeta(
        id = "4ef0214d5b10446987512f70b87416ee#resp_jianFa",
        zhName = "减法出参",
        kind = "RESP_VO"
)
public class CalculatorZongHeCeShiJianFaRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "结果"
    )
    @GromaMeta(
            id = "3de03e44788f4c74af3ce797082b444d",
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
