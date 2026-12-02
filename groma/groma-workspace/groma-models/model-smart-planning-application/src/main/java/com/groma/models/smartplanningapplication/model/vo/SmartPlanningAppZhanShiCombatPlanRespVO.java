package com.groma.models.smartplanningapplication.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「智能筹划应用场景」过程「展示作战计划」响应出参 VO
 */
@Schema(
        title = "展示作战计划响应结果"
)
@GromaMeta(
        id = "9980b64197834cdc9df48233c2d08d7c#resp_zhanShiCombatPlan",
        zhName = "展示作战计划出参",
        kind = "RESP_VO"
)
public class SmartPlanningAppZhanShiCombatPlanRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }
}
