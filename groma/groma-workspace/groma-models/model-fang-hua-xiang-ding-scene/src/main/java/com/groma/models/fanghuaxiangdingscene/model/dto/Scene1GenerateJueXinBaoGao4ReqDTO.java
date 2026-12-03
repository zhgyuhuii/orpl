package com.groma.models.fanghuaxiangdingscene.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「4-生成决心报告」请求入参 DTO
 */
@Schema(
        title = "4-生成决心报告请求参数"
)
@GromaMeta(
        id = "abfc3ba7f0e74209b32aa749f1711d7c#req_generateJueXinBaoGao4",
        zhName = "4-生成决心报告入参",
        kind = "REQ_DTO"
)
public class Scene1GenerateJueXinBaoGao4ReqDTO {
    @Schema(
            title = "作业",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "7394bcb99c7248f2bac22043da902876",
            zhName = "作业",
            kind = "PARAM_IN"
    )
    private String zuoYe;

    @Schema(
            title = "学生补充",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "0992423408e44750bcb4448562687f50",
            zhName = "学生补充",
            kind = "PARAM_IN"
    )
    private String xueShengBuChong;

    public String getZuoYe() {
        return this.zuoYe;
    }

    public void setZuoYe(String value) {
        this.zuoYe = value;
    }

    public String getXueShengBuChong() {
        return this.xueShengBuChong;
    }

    public void setXueShengBuChong(String value) {
        this.xueShengBuChong = value;
    }
}
