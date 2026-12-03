package com.groma.models.emergencydeduction.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「整理到达终点站播报内容」请求入参 DTO
 */
@Schema(
        title = "整理到达终点站播报内容请求参数"
)
@GromaMeta(
        id = "8873bc2ff1d94a6d83330aa16e88e544#req_zhengLiArriveTerminalStationBoBaoContent",
        zhName = "整理到达终点站播报内容入参",
        kind = "REQ_DTO"
)
public class ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO {
    @Schema(
            title = "列车名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "aef04fc7bfd742aba2862d94b5ddf62e",
            zhName = "列车名",
            kind = "PARAM_IN"
    )
    private String train;

    @Schema(
            title = "线路名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "77066192ad9d41c0876bce17cc0ee3dd",
            zhName = "线路名",
            kind = "PARAM_IN"
    )
    private String lineWithStation;

    @Schema(
            title = "车站名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "c50f911814774f97a3d1e9e00e3de36c",
            zhName = "车站名",
            kind = "PARAM_IN"
    )
    private String stationEvacuation;

    public String getTrain() {
        return this.train;
    }

    public void setTrain(String value) {
        this.train = value;
    }

    public String getLineWithStation() {
        return this.lineWithStation;
    }

    public void setLineWithStation(String value) {
        this.lineWithStation = value;
    }

    public String getStationEvacuation() {
        return this.stationEvacuation;
    }

    public void setStationEvacuation(String value) {
        this.stationEvacuation = value;
    }
}
