package com.groma.models.fanghuaxiangdingscene.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「3-生成并对比候选方案」请求入参 DTO
 */
@Schema(
        title = "3-生成并对比候选方案请求参数"
)
@GromaMeta(
        id = "9bb4e3d31519444bb94334883bb93172#req_generateBingDuiBiCandidatePlan3",
        zhName = "3-生成并对比候选方案入参",
        kind = "REQ_DTO"
)
public class Scene1GenerateBingDuiBiCandidatePlan3ReqDTO {
    @Schema(
            title = "作业",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "0d85080a689e4fe5948042e07c54d1c6",
            zhName = "作业",
            kind = "PARAM_IN"
    )
    private String zuoYe;

    @Schema(
            title = "学生补充",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @GromaMeta(
            id = "668703a256444850a39b3ea6da86867b",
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
