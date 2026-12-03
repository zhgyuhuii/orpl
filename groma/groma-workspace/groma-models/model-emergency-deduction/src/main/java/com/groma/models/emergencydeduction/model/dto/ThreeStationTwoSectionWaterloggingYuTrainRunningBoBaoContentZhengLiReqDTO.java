package com.groma.models.emergencydeduction.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「播报内容整理」请求入参 DTO
 */
@Schema(
        title = "播报内容整理请求参数"
)
@GromaMeta(
        id = "b74e3c53f1954359ade679670b183da0#req_boBaoContentZhengLi",
        zhName = "播报内容整理入参",
        kind = "REQ_DTO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO {
    @Schema(
            title = "列车名称",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "e21c8207eb204740bc49728cd041b9ab",
            zhName = "列车名称",
            kind = "PARAM_IN"
    )
    private String trainName;

    @Schema(
            title = "线路名称",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "afe9ad468e554333ba40c69fe0d1a3a4",
            zhName = "线路名称",
            kind = "PARAM_IN"
    )
    private String lineName;

    @Schema(
            title = "车站名称",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "37a93567964d461ca5feb002dc554b94",
            zhName = "车站名称",
            kind = "PARAM_IN"
    )
    private String stationName;

    public String getTrainName() {
        return this.trainName;
    }

    public void setTrainName(String value) {
        this.trainName = value;
    }

    public String getLineName() {
        return this.lineName;
    }

    public void setLineName(String value) {
        this.lineName = value;
    }

    public String getStationName() {
        return this.stationName;
    }

    public void setStationName(String value) {
        this.stationName = value;
    }
}
