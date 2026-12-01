package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：地铁线路）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "地铁线路",
        description = "方圆对象类型：地铁线路"
)
public record MetroLineVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "线路名称", description = "线路名称", example = "lineName") String lineName,
        @Schema(title = "起点里程", description = "起点里程；单位：m；默认值：0", example = "0.0") double startMileage,
        @Schema(title = "终点里程", description = "终点里程；单位：m；默认值：10000", example = "0.0") double endMileage,
        @Schema(title = "沿里程增大方向", description = "沿里程增大方向", example = "false") boolean alongIncreasingMileage) {
}
