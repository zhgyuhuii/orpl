package com.groma.models.calculatoraigoujianmoxing.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「减法」请求入参 DTO
 */
@Schema(
        title = "减法请求参数"
)
@GromaMeta(
        id = "4ef0214d5b10446987512f70b87416ee#req_jianFa",
        zhName = "减法入参",
        kind = "REQ_DTO"
)
public class CalculatorZongHeCeShiJianFaReqDTO {
    @Schema(
            title = "数a",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "7083ff2fbf4945a38b2fb12fda5dba38",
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
            id = "6cca82e32cab4621af60de1f9ea386e4",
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
