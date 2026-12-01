package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Double;
import java.lang.Long;
import java.lang.String;
import java.util.Map;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：降雨与区域）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "降雨与区域",
        description = "方圆对象类型：降雨与区域"
)
public record RainfallYuAreaVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "降雨", description = "降雨", example = "rainfall_01") String rainfall,
        @Schema(title = "区域", description = "区域", example = "area_01") String area,
        @Schema(title = "雨量序列", description = "雨量序列", example = "{}") Map<Long, Double> rainfallSeries,
        @Schema(title = "累计雨量", description = "累计雨量；单位：mm", example = "0.0") double cumulativeRainfall,
        @Schema(title = "当前雨强", description = "当前雨强；单位：mm/min", example = "0.0") double currentRainIntensity,
        @Schema(title = "当前汇水流量", description = "当前汇水流量；单位：m³/s", example = "0.0") double currentCatchmentFlow,
        @Schema(title = "本步进汇水量", description = "本步进汇水量；单位：m³", example = "0.0") double stepCatchmentVolume) {
}
