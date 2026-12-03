package com.groma.models.calculatoraigoujianmoxing.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「除法」请求入参 DTO
 */
@Schema(
        title = "除法请求参数"
)
@GromaMeta(
        id = "54758b0729ed4c77a54775993a005175#req_chuFa",
        zhName = "除法入参",
        kind = "REQ_DTO"
)
public class CalculatorZongHeCeShiChuFaReqDTO {
    @Schema(
            title = "数a",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "7c8a61356d484d6194ebb65a5e7544ef",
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
            id = "10c092ca9a0d44e3a192dd787a96ba86",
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
