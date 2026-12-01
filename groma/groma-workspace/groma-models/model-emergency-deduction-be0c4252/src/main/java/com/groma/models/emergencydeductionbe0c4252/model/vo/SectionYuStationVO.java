package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.SectionXiangDuiStationDePositionEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.StationXiangDuiSectionDePositionEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：区间与车站）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "区间与车站",
        description = "方圆对象类型：区间与车站"
)
public record SectionYuStationVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "区间", description = "区间", example = "section_01") String section,
        @Schema(title = "车站", description = "车站", example = "station_01") String station,
        @Schema(title = "区间相对车站的位置", description = "区间相对车站的位置") SectionXiangDuiStationDePositionEnum sectionXiangDuiStationDePosition,
        @Schema(title = "车站相对区间的位置", description = "车站相对区间的位置") StationXiangDuiSectionDePositionEnum stationXiangDuiSectionDePosition,
        @Schema(title = "本步过水量", description = "本步过水量；单位：m³", example = "0.0") double stepFlowVolume,
        @Schema(title = "连接处底高程", description = "连接处底高程；单位：m", example = "0.0") double junctionFloorElevation,
        @Schema(title = "有效过水宽度", description = "有效过水宽度；单位：m", example = "0.0") double effectiveFlowWidth,
        @Schema(title = "当前过水流量", description = "当前过水流量；单位：m³/min", example = "0.0") double currentFlowRate,
        @Schema(title = "水流系数", description = "水流系数", example = "0.0") double flowCoeff) {
}
