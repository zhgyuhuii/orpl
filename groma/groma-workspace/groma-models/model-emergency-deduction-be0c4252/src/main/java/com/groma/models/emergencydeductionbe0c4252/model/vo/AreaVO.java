package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：区域）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "区域",
        description = "方圆对象类型：区域"
)
public record AreaVO(@Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "汇水面积", description = "汇水面积；单位：m²；默认值：10000", example = "0.0") double catchmentArea,
        @Schema(title = "径流系数", description = "径流系数；单位：0.8", example = "0.0") double runoffCoeff,
        @Schema(title = "等效蓄水面积", description = "等效蓄水面积；单位：m²；默认值：1000", example = "0.0") double equivalentStorageArea,
        @Schema(title = "地面高程", description = "地面高程；单位：m；默认值：100", example = "0.0") double groundElevation,
        @Schema(title = "地表排水能力", description = "地表排水能力；单位：m³/min；默认值：2", example = "0.0") double surfaceDrainCapacity,
        @Schema(title = "积水量", description = "积水量；单位：m³", example = "0.0") double waterVolume,
        @Schema(title = "积水深度", description = "积水深度；单位：m", example = "0.0") double waterDepth,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "位置", description = "位置", example = "position_01") String position,
        @Schema(title = "积水状态", description = "积水状态") WaterloggingStateEnum waterloggingState) {
}
