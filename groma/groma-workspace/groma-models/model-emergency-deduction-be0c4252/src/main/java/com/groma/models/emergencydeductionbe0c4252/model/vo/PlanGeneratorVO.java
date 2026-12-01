package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：方案生成器）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "方案生成器",
        description = "方圆对象类型：方案生成器"
)
public record PlanGeneratorVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "备选方案列表", description = "备选方案列表", example = "[]") List<String> candidatePlanList,
        @Schema(title = "降雨", description = "降雨", example = "rainfall_01") String rainfall,
        @Schema(title = "地面积水区", description = "地面积水区", example = "surfaceWaterloggingArea_01") String surfaceWaterloggingArea,
        @Schema(title = "挡水墙", description = "挡水墙", example = "floodWall_01") String floodWall,
        @Schema(title = "地铁区间", description = "地铁区间", example = "metroSection_01") String metroSection,
        @Schema(title = "列车", description = "列车", example = "train_01") String train) {
}
