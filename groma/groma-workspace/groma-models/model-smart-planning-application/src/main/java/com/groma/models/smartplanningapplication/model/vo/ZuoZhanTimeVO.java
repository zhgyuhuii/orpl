package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：作战时刻）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "作战时刻",
        description = "方圆对象类型：作战时刻"
)
public record ZuoZhanTimeVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "阶段", description = "阶段", example = "stage") String stage,
        @Schema(title = "开始时间", description = "开始时间", example = "startTime") String startTime,
        @Schema(title = "计划标识", description = "计划标识", example = "plannedIdentifier") String plannedIdentifier,
        @Schema(title = "结束时间", description = "结束时间", example = "endTime") String endTime,
        @Schema(title = "时间单位", description = "时间单位", example = "timeDanWei") String timeDanWei,
        @Schema(title = "地域", description = "地域", example = "diYu") String diYu,
        @Schema(title = "任务名称", description = "任务名称", example = "taskName") String taskName,
        @Schema(title = "完成标志", description = "完成标志", example = "wanChengBiaoZhi") String wanChengBiaoZhi,
        @Schema(title = "阵营标识", description = "阵营标识", example = "zhenYingIdentifier") String zhenYingIdentifier,
        @Schema(title = "任务执行主体", description = "任务执行主体", example = "taskExecuteZhuTi") String taskExecuteZhuTi) {
}
