package com.groma.models.emergencydeduction.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「整理折返播报内容」请求入参 DTO
 */
@Schema(
        title = "整理折返播报内容请求参数"
)
@GromaMeta(
        id = "3ecd0c702c284dc5ab8541fba5a9d4cc#req_zhengLiReturnBackBoBaoContent",
        zhName = "整理折返播报内容入参",
        kind = "REQ_DTO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO {
    @Schema(
            title = "列车名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "40cc9c9e52314b36b7a4bea3b02c6e31",
            zhName = "列车名",
            kind = "PARAM_IN"
    )
    private String trainMing;

    @Schema(
            title = "线路名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "2e01ba447a2a41468d785edb18dfb4bb",
            zhName = "线路名",
            kind = "PARAM_IN"
    )
    private String lineMing;

    public String getTrainMing() {
        return this.trainMing;
    }

    public void setTrainMing(String value) {
        this.trainMing = value;
    }

    public String getLineMing() {
        return this.lineMing;
    }

    public void setLineMing(String value) {
        this.lineMing = value;
    }
}
