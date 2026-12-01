package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：区域与车站）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "区域与车站",
        description = "方圆对象类型：区域与车站"
)
public record AreaYuStationVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "区域", description = "区域", example = "area_01") String area,
        @Schema(title = "车站", description = "车站", example = "station_01") String station,
        @Schema(title = "本步过水量", description = "本步过水量；单位：m³", example = "0.0") double stepFlowVolume,
        @Schema(title = "当前过水流量", description = "当前过水流量；单位：m³/min", example = "0.0") double currentFlowRate) {
}
