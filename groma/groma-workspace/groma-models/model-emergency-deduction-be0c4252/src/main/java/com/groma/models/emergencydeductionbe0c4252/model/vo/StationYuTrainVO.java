package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：车站与列车）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "车站与列车",
        description = "方圆对象类型：车站与列车"
)
public record StationYuTrainVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "车站", description = "车站", example = "station_01") String station,
        @Schema(title = "列车", description = "列车", example = "train_01") String train,
        @Schema(title = "离站是否允许", description = "离站是否允许；默认值：false", example = "false") boolean departureAllowed,
        @Schema(title = "规定停站时长", description = "规定停站时长；单位：s；默认值：30", example = "0") long prescribedStopDuration,
        @Schema(title = "实际到站时刻", description = "实际到站时刻", example = "0") long actualArrivalTime,
        @Schema(title = "实际离站时刻", description = "实际离站时刻", example = "0") long actualDepartureTime) {
}
