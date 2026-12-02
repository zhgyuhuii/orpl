package com.groma.models.smartplanningapplication.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「分析作战意图」请求入参 DTO
 */
@Schema(
        title = "分析作战意图请求参数"
)
@GromaMeta(
        id = "CtlGDPMSyLoYo7ljKpc#req_analyzeCombatIntent",
        zhName = "分析作战意图入参",
        kind = "REQ_DTO"
)
public class SmartPlanningAppAnalyzeCombatIntentReqDTO {
    @Schema(
            title = "会话记录管理",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "fb9bfa3266c743738fce9417df238805",
            zhName = "会话记录管理",
            kind = "PARAM_IN"
    )
    private String sessionRecordManager;

    @Schema(
            title = "问题内容",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "cIjCtTXO7AnpMSd2k8G",
            zhName = "问题内容",
            kind = "PARAM_IN"
    )
    private String wenTiContent;

    @Schema(
            title = "补充内容",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "jmbpI2ZDZqhCpoDq3ka",
            zhName = "补充内容",
            kind = "PARAM_IN"
    )
    private String buChongContent;

    @Schema(
            title = "会话id",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @GromaMeta(
            id = "UzlpijpmaoRmEpDiyoI",
            zhName = "会话id",
            kind = "PARAM_IN"
    )
    private String huiHuaId;

    public String getSessionRecordManager() {
        return this.sessionRecordManager;
    }

    public void setSessionRecordManager(String value) {
        this.sessionRecordManager = value;
    }

    public String getWenTiContent() {
        return this.wenTiContent;
    }

    public void setWenTiContent(String value) {
        this.wenTiContent = value;
    }

    public String getBuChongContent() {
        return this.buChongContent;
    }

    public void setBuChongContent(String value) {
        this.buChongContent = value;
    }

    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    public void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }
}
