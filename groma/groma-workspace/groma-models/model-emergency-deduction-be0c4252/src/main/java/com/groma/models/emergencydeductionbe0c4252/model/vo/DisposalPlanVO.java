package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：处置方案）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "处置方案",
        description = "方圆对象类型：处置方案"
)
public record DisposalPlanVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "方案编号", description = "方案编号", example = "planCode") String planCode,
        @Schema(title = "方案名称", description = "方案名称", example = "planName") String planName,
        @Schema(title = "关联列车", description = "关联列车", example = "associatedTrain_01") String associatedTrain,
        @Schema(title = "列车通过所需时间", description = "列车通过所需时间", example = "0.0") double trainPassTime,
        @Schema(title = "停运下达时刻", description = "停运下达时刻", example = "0.0") double suspensionIssueTime,
        @Schema(title = "停止放行时刻", description = "停止放行时刻", example = "0.0") double releaseStopTime) {
}
