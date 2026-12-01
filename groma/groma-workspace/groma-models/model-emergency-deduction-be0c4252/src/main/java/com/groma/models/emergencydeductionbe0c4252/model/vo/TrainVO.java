package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.TrainStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：列车）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "列车",
        description = "方圆对象类型：列车"
)
public record TrainVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "当前速度", description = "当前速度；单位：m/min；默认值：0", example = "0.0") double currentSpeed,
        @Schema(title = "迫停时刻", description = "迫停时刻；单位：s", example = "0.0") double forcedStopTime,
        @Schema(title = "初始位置", description = "初始位置", example = "initialPosition_01") String initialPosition,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "列车状态", description = "列车状态；初始状态：待进入", example = "待进入") TrainStateEnum trainState,
        @Schema(title = "方向", description = "方向", example = "0.0") double direction,
        @Schema(title = "当前位置", description = "当前位置", example = "currentPosition_01") String currentPosition,
        @Schema(title = "行驶速度", description = "行驶速度；单位：m/min", example = "0.0") double travelSpeed,
        @Schema(title = "当前线路", description = "当前线路", example = "currentLine_01") String currentLine,
        @Schema(title = "是否到达终点站", description = "是否到达终点站；默认值：false", example = "false") boolean arriveTerminalStation) {
}
