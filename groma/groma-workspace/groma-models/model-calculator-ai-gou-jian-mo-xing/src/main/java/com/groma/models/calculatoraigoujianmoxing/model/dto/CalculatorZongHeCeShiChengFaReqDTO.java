package com.groma.models.calculatoraigoujianmoxing.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「乘法」请求入参 DTO
 */
@Schema(
        title = "乘法请求参数"
)
@GromaMeta(
        id = "947301348f2840e29de54e12517a8d4b#req_chengFa",
        zhName = "乘法入参",
        kind = "REQ_DTO"
)
public class CalculatorZongHeCeShiChengFaReqDTO {
    @Schema(
            title = "数a",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "9178e8b7147849b887355c4b0a181104",
            zhName = "数a",
            kind = "PARAM_IN",
            direction = "IN"
    )
    private double shuA;

    @Schema(
            title = "数b",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "99c82f192e9644eabc85bad6b73ab1e5",
            zhName = "数b",
            kind = "PARAM_IN",
            direction = "IN"
    )
    private double shuB;

    public double getShuA() {
        return this.shuA;
    }

    public void setShuA(double value) {
        this.shuA = value;
    }

    public double getShuB() {
        return this.shuB;
    }

    public void setShuB(double value) {
        this.shuB = value;
    }
}
