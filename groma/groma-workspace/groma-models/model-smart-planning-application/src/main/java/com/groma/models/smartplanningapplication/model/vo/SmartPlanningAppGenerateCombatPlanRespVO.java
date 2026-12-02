package com.groma.models.smartplanningapplication.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「生成作战计划」响应出参 VO
 */
@Schema(
        title = "生成作战计划响应结果"
)
@GromaMeta(
        id = "GFrbZ5S88IaxcXiB7iw#resp_generateCombatPlan",
        zhName = "生成作战计划出参",
        kind = "RESP_VO"
)
public class SmartPlanningAppGenerateCombatPlanRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作战计划生成过程"
    )
    @GromaMeta(
            id = "ubxMlN5ZhcdDQAfLNeh",
            zhName = "作战计划生成过程",
            kind = "PARAM_OUT"
    )
    private String combatPlanGenerateProcedure;

    @Schema(
            title = "作战计划"
    )
    @GromaMeta(
            id = "ekg5KtuX2Z3V6u0rR1S",
            zhName = "作战计划",
            kind = "PARAM_OUT"
    )
    private String combatPlan;

    @Schema(
            title = "智能筹划态势地图"
    )
    @GromaMeta(
            id = "3234cee8fd7d4255ba917dc4c480268a",
            zhName = "智能筹划态势地图",
            kind = "PARAM_OUT"
    )
    private SmartPlanningSituationMapVO smartPlanningSituationMap;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getCombatPlanGenerateProcedure() {
        return this.combatPlanGenerateProcedure;
    }

    public void setCombatPlanGenerateProcedure(String value) {
        this.combatPlanGenerateProcedure = value;
    }

    public String getCombatPlan() {
        return this.combatPlan;
    }

    public void setCombatPlan(String value) {
        this.combatPlan = value;
    }

    public SmartPlanningSituationMapVO getSmartPlanningSituationMap() {
        return this.smartPlanningSituationMap;
    }

    public void setSmartPlanningSituationMap(SmartPlanningSituationMapVO value) {
        this.smartPlanningSituationMap = value;
    }
}
