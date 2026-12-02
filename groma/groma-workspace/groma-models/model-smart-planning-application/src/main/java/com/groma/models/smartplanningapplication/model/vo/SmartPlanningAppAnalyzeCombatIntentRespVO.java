package com.groma.models.smartplanningapplication.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「分析作战意图」响应出参 VO
 */
@Schema(
        title = "分析作战意图响应结果"
)
@GromaMeta(
        id = "CtlGDPMSyLoYo7ljKpc#resp_analyzeCombatIntent",
        zhName = "分析作战意图出参",
        kind = "RESP_VO"
)
public class SmartPlanningAppAnalyzeCombatIntentRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作战意图分析过程"
    )
    @GromaMeta(
            id = "CnyT7tzrQ1yrRAlKNwB",
            zhName = "作战意图分析过程",
            kind = "PARAM_OUT"
    )
    private String combatIntentAnalyzeProcedure;

    @Schema(
            title = "作战意图结果"
    )
    @GromaMeta(
            id = "cx129jE0NVHvSjHkAnT",
            zhName = "作战意图结果",
            kind = "PARAM_OUT"
    )
    private String combatIntentResult;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getCombatIntentAnalyzeProcedure() {
        return this.combatIntentAnalyzeProcedure;
    }

    public void setCombatIntentAnalyzeProcedure(String value) {
        this.combatIntentAnalyzeProcedure = value;
    }

    public String getCombatIntentResult() {
        return this.combatIntentResult;
    }

    public void setCombatIntentResult(String value) {
        this.combatIntentResult = value;
    }
}
