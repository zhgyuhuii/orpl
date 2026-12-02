package com.groma.models.smartplanningapplication.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「智能生成想定配置」请求入参 DTO
 */
@Schema(
        title = "智能生成想定配置请求参数"
)
@GromaMeta(
        id = "YzjlbNNR3MJuuOext8I#req_zhiNengGenerateScenarioConfig",
        zhName = "智能生成想定配置入参",
        kind = "REQ_DTO"
)
public class SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO {
    @Schema(
            title = "会话记录管理",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "a4bf8a1257b3437ab1abe7e23be612ab",
            zhName = "会话记录管理",
            kind = "PARAM_IN"
    )
    private String sessionRecordManager;

    @Schema(
            title = "作战计划",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "rRShHLx38uunwLzOxNw",
            zhName = "作战计划",
            kind = "PARAM_IN"
    )
    private String combatPlan;

    @Schema(
            title = "会话id",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "8ieCLL0iu3jqDBuiaVg",
            zhName = "会话id",
            kind = "PARAM_IN"
    )
    private String huiHuaId;

    @Schema(
            title = "补充内容",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "3b4a895e581f419a93921d83273034e5",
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

    public String getCombatPlan() {
        return this.combatPlan;
    }

    public void setCombatPlan(String value) {
        this.combatPlan = value;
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
