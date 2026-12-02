package com.groma.models.smartplanningapplication.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「生成作战计划」请求入参 DTO
 */
@Schema(
        title = "生成作战计划请求参数"
)
@GromaMeta(
        id = "GFrbZ5S88IaxcXiB7iw#req_generateCombatPlan",
        zhName = "生成作战计划入参",
        kind = "REQ_DTO"
)
public class SmartPlanningAppGenerateCombatPlanReqDTO {
    @Schema(
            title = "会话记录管理",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "a80f25cdb02d4ef8bcdb218d6c35fddf",
            zhName = "会话记录管理",
            kind = "PARAM_IN"
    )
    private String sessionRecordManager;

    @Schema(
            title = "作战命令结果",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "dnCO6jpkySiUbOmazlL",
            zhName = "作战命令结果",
            kind = "PARAM_IN"
    )
    private String zuoZhanMingLingResult;

    @Schema(
            title = "会话id",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "6FwAWjuNvNjwsrzI161",
            zhName = "会话id",
            kind = "PARAM_IN"
    )
    private String huiHuaId;

    @Schema(
            title = "补充内容",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "Bm44SjDjTERdVTdRjz2",
            zhName = "补充内容",
            kind = "PARAM_IN"
    )
    private String buChongContent;

    public String getSessionRecordManager() {
        return this.sessionRecordManager;
    }

    public void setSessionRecordManager(String value) {
        this.sessionRecordManager = value;
    }

    public String getZuoZhanMingLingResult() {
        return this.zuoZhanMingLingResult;
    }

    public void setZuoZhanMingLingResult(String value) {
        this.zuoZhanMingLingResult = value;
    }

    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    public void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    public String getBuChongContent() {
        return this.buChongContent;
    }

    public void setBuChongContent(String value) {
        this.buChongContent = value;
    }
}
