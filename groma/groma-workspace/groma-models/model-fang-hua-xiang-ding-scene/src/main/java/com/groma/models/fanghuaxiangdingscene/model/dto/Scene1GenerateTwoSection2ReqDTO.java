package com.groma.models.fanghuaxiangdingscene.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「2-生成情况判断」请求入参 DTO
 */
@Schema(
        title = "2-生成情况判断请求参数"
)
@GromaMeta(
        id = "313458b5df304f9fbe47bcafc05b1030#req_generateTwoSection2",
        zhName = "2-生成情况判断入参",
        kind = "REQ_DTO"
)
public class Scene1GenerateTwoSection2ReqDTO {
    @Schema(
            title = "作业",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "2910af24cf24462a8987cf014645ad73",
            zhName = "作业",
            kind = "PARAM_IN"
    )
    private String zuoYe;

    @Schema(
            title = "学生补充",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "0908b3f5fc834315922f21d1d8b7620d",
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
