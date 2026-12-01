package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.TaskStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：方案执行器）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "方案执行器",
        description = "方圆对象类型：方案执行器"
)
public record PlanExecutorVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "在行方案", description = "在行方案", example = "activePlan_01") String activePlan,
        @Schema(title = "当前方案阶段", description = "当前方案阶段；初始状态：待下达", example = "待下达") TaskStateEnum currentPlanStage,
        @Schema(title = "实际下达时刻", description = "实际下达时刻", example = "0.0") double actualIssueTime,
        @Schema(title = "实际生效时刻", description = "实际生效时刻", example = "0.0") double actualEffectiveTime) {
}
