package com.groma.models.calculatoraigoujianmoxing.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「计算器综合测试」过程「加法」响应出参 VO
 */
@Schema(
        title = "加法响应结果"
)
@GromaMeta(
        id = "90c6614f36484147a34e9dad1dccffb2#resp_jiaFa",
        zhName = "加法出参",
        kind = "RESP_VO"
)
public class CalculatorZongHeCeShiJiaFaRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "结果"
    )
    @GromaMeta(
            id = "60320c1ce2ef428b9f29d75b13cc9b8e",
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
