package com.groma.models.smartplanningapplication.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「智能生成想定配置」响应出参 VO
 */
@Schema(
        title = "智能生成想定配置响应结果"
)
@GromaMeta(
        id = "YzjlbNNR3MJuuOext8I#resp_zhiNengGenerateScenarioConfig",
        zhName = "智能生成想定配置出参",
        kind = "RESP_VO"
)
public class SmartPlanningAppZhiNengGenerateScenarioConfigRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "输出内容"
    )
    @GromaMeta(
            id = "x2kLWZUfjVcz5zdWv3e",
            zhName = "输出内容",
            kind = "PARAM_OUT"
    )
    private String shuChuContent;

    @Schema(
            title = "想定配置结果"
    )
    @GromaMeta(
            id = "ivbw0ubLNPqEhuZtsHC",
            zhName = "想定配置结果",
            kind = "PARAM_OUT"
    )
    private String scenarioConfigResult;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getShuChuContent() {
        return this.shuChuContent;
    }

    public void setShuChuContent(String value) {
        this.shuChuContent = value;
    }

    public String getScenarioConfigResult() {
        return this.scenarioConfigResult;
    }

    public void setScenarioConfigResult(String value) {
        this.scenarioConfigResult = value;
    }
}
