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
public class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO {
    @Schema(
            title = "列车名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "aef04fc7bfd742aba2862d94b5ddf62e",
            zhName = "列车名",
            kind = "PARAM_IN"
    )
    private String trainMing;

    @Schema(
            title = "线路名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "77066192ad9d41c0876bce17cc0ee3dd",
            zhName = "线路名",
            kind = "PARAM_IN"
    )
    private String lineMing;

    @Schema(
            title = "车站名",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "c50f911814774f97a3d1e9e00e3de36c",
            zhName = "车站名",
            kind = "PARAM_IN"
    )
    private String stationMing;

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

    public String getStationMing() {
        return this.stationMing;
    }

    public void setStationMing(String value) {
        this.stationMing = value;
    }
}
