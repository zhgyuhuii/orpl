package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.FloodWallStateEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：车站）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "车站",
        description = "方圆对象类型：车站"
)
public record StationVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "站内积水量", description = "站内积水量；单位：m³", example = "0.0") double stationWaterVolume,
        @Schema(title = "失效超高阈值", description = "失效超高阈值；单位：m；默认值：0.02", example = "0.0") double failureThreshold,
        @Schema(title = "失效持续时间", description = "失效持续时间；单位：s；默认值：60", example = "0.0") double failureDuration,
        @Schema(title = "挡水墙顶高程", description = "挡水墙顶高程；单位：m；默认值：100.3", example = "0.0") double floodWallTopElevation,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "排水额定能力", description = "排水额定能力；单位：m³/min；默认值：30", example = "0.0") double ratedDrainCapacity,
        @Schema(title = "站内底高程", description = "站内底高程；单位：m", example = "0.0") double stationFloorElevation,
        @Schema(title = "等效蓄水面积", description = "等效蓄水面积；单位：m²", example = "0.0") double equivalentStorageArea,
        @Schema(title = "站内水深", description = "站内水深；单位：m", example = "0.0") double stationWaterDepth,
        @Schema(title = "疏散能力", description = "疏散能力；单位：人/min", example = "0.0") double evacuationCapacity,
        @Schema(title = "位置", description = "位置", example = "position_01") String position,
        @Schema(title = "积水状态", description = "积水状态；默认值：无积水；初始状态：无积水", example = "无积水") WaterloggingStateEnum waterloggingState,
        @Schema(title = "挡水墙状态", description = "挡水墙状态") FloodWallStateEnum floodWallState,
        @Schema(title = "完好时过水宽度", description = "完好时过水宽度；单位：m", example = "0.0") double intactFlowWidth,
        @Schema(title = "失效后过水宽度", description = "失效后过水宽度；单位：m", example = "0.0") double failedFlowWidth,
        @Schema(title = "入口底高程", description = "入口底高程；单位：m", example = "0.0") double inletFloorElevation,
        @Schema(title = "入口流量系数", description = "入口流量系数", example = "0.0") double inletFlowCoeff,
        @Schema(title = "超限累计时间", description = "超限累计时间；单位：s", example = "0.0") double overlimitDuration,
        @Schema(title = "车站水泵状态", description = "车站水泵状态；默认值：关闭；初始状态：关闭", example = "关闭") ShuiBengRunningStateEnum stationShuiBengState) {
}
