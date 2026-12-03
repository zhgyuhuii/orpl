package com.groma.models.fanghuaxiangdingscene.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「1-受理任务」请求入参 DTO
 */
@Schema(
        title = "1-受理任务请求参数"
)
@GromaMeta(
        id = "7721b25cc12e4977aae4d5249bfeb6b5#req_geoRoute1",
        zhName = "1-受理任务入参",
        kind = "REQ_DTO"
)
public class Scene1GeoRoute1ReqDTO {
    @Schema(
            title = "作业任务",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "80cedc64d32047c2bb6f5262ce35daf3",
            zhName = "作业任务",
            kind = "PARAM_IN"
    )
    private String zuoYeTask;

    public String getZuoYeTask() {
        return this.zuoYeTask;
    }

    public void setZuoYeTask(String value) {
        this.zuoYeTask = value;
    }
}
