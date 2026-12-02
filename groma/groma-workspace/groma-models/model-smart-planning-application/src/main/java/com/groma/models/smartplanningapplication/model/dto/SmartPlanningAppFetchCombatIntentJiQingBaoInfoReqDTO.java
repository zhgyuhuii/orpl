package com.groma.models.smartplanningapplication.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「获取作战意图及情报信息」请求入参 DTO
 */
@Schema(
        title = "获取作战意图及情报信息请求参数"
)
@GromaMeta(
        id = "c1cd44f6445740bf98e7d5e528e62bc3#req_fetchCombatIntentJiQingBaoInfo",
        zhName = "获取作战意图及情报信息入参",
        kind = "REQ_DTO"
)
public class SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO {
    @Schema(
            title = "意图",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "8eec4e13129b4058b5d00de9e9d1a9f3",
            zhName = "意图",
            kind = "PARAM_IN"
    )
    private String yiTu;

    @Schema(
            title = "约束",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "a4e0bb3db57f4e48bbdf865aa7fcc3f3",
            zhName = "约束",
            kind = "PARAM_IN"
    )
    private String yueShu;

    @Schema(
            title = "兵力",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "45287faf1eec4f22adb8f79235b0c51e",
            zhName = "兵力",
            kind = "PARAM_IN"
    )
    private String bingLi;

    @Schema(
            title = "敌方情报",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "cc15c03140304c30b94a8056a3c25dd0",
            zhName = "敌方情报",
            kind = "PARAM_IN"
    )
    private String diFangQingBao;

    public String getYiTu() {
        return this.yiTu;
    }

    public void setYiTu(String value) {
        this.yiTu = value;
    }

    public String getYueShu() {
        return this.yueShu;
    }

    public void setYueShu(String value) {
        this.yueShu = value;
    }

    public String getBingLi() {
        return this.bingLi;
    }

    public void setBingLi(String value) {
        this.bingLi = value;
    }

    public String getDiFangQingBao() {
        return this.diFangQingBao;
    }

    public void setDiFangQingBao(String value) {
        this.diFangQingBao = value;
    }
}
