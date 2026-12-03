package com.groma.models.fanghuaxiangdingscene.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「2-生成初评」请求入参 DTO
 */
@Schema(
        title = "2-生成初评请求参数"
)
@GromaMeta(
        id = "2ca723a9adc94807a7b8694186fbca33#req_generateChuPing2",
        zhName = "2-生成初评入参",
        kind = "REQ_DTO"
)
public class Scene1GenerateChuPing2ReqDTO {
    @Schema(
            title = "作业",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "d75e5ea973c440a8b9235fcb6329c186",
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
