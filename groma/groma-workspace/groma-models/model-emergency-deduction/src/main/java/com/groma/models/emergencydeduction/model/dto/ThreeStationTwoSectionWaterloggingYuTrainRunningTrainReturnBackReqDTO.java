package com.groma.models.emergencydeduction.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「列车折返」请求入参 DTO
 */
@Schema(
        title = "列车折返请求参数"
)
@GromaMeta(
        id = "7a33f666b2504f76af78878b07c5f1ba#req_trainReturnBack",
        zhName = "列车折返入参",
        kind = "REQ_DTO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO {
    @Schema(
            title = "当前运行关联",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "05ce5b12a7f74ddab867f1a60ab9c1b2",
            zhName = "当前运行关联",
            kind = "PARAM_IN"
    )
    private String currentRunningRelation;

    public String getCurrentRunningRelation() {
        return this.currentRunningRelation;
    }

    public void setCurrentRunningRelation(String value) {
        this.currentRunningRelation = value;
    }
}
