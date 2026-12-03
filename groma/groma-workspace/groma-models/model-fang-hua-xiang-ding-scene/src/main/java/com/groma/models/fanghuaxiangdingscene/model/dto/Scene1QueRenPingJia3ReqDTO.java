package com.groma.models.fanghuaxiangdingscene.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「3-确认评价」请求入参 DTO
 */
@Schema(
        title = "3-确认评价请求参数"
)
@GromaMeta(
        id = "8b5b74cb07d347c885c4431091b6f286#req_queRenPingJia3",
        zhName = "3-确认评价入参",
        kind = "REQ_DTO"
)
public class Scene1QueRenPingJia3ReqDTO {
    @Schema(
            title = "作业",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "e1776d810bd44e87b2b749803ceb886c",
            zhName = "作业",
            kind = "PARAM_IN"
    )
    private String zuoYe;

    public String getZuoYe() {
        return this.zuoYe;
    }

    public void setZuoYe(String value) {
        this.zuoYe = value;
    }
}
