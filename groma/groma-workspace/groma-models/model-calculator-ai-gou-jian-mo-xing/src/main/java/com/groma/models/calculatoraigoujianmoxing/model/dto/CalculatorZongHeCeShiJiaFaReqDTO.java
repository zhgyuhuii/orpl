package com.groma.models.calculatoraigoujianmoxing.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「加法」请求入参 DTO
 */
@Schema(
        title = "加法请求参数"
)
@GromaMeta(
        id = "90c6614f36484147a34e9dad1dccffb2#req_jiaFa",
        zhName = "加法入参",
        kind = "REQ_DTO"
)
public class CalculatorZongHeCeShiJiaFaReqDTO {
    @Schema(
            title = "数a",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "6a7dd31f0f854dd0a54f75ce32ccd312",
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
            id = "d499a1a664ea4e1a998772e113a178c0",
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
