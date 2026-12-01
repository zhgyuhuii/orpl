package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：定时报告任务）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "定时报告任务",
        description = "方圆对象类型：定时报告任务"
)
public record DingShiBaoGaoTaskVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "定时报告任务ID", description = "定时报告任务ID", example = "dingShiBaoGaoTaskId") String dingShiBaoGaoTaskId,
        @Schema(title = "任务名称", description = "任务名称", example = "taskName") String taskName,
        @Schema(title = "所属专题", description = "所属专题", example = "suoShuZhuanTi") String suoShuZhuanTi,
        @Schema(title = "执行日期", description = "执行日期", example = "executeRiQi") String executeRiQi,
        @Schema(title = "执行时间", description = "执行时间", example = "executeTime") String executeTime,
        @Schema(title = "补充要求", description = "补充要求", example = "buChongYaoQiu") String buChongYaoQiu,
        @Schema(title = "接收范围", description = "接收范围", example = "jieShouFanWei") String jieShouFanWei,
        @Schema(title = "创建人", description = "创建人", example = "createRen") String createRen,
        @Schema(title = "上次执行日期", description = "上次执行日期", example = "0") long shangCiExecuteRiQi,
        @Schema(title = "启用状态", description = "启用状态", example = "qiYongState") String qiYongState,
        @Schema(title = "所属专题ID", description = "所属专题ID", example = "suoShuZhuanTiId") String suoShuZhuanTiId) {
}
