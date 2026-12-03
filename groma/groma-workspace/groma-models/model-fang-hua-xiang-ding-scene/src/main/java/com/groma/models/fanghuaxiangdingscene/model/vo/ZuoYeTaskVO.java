package com.groma.models.fanghuaxiangdingscene.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：作业任务）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "作业任务",
        description = "方圆对象类型：作业任务"
)
public record ZuoYeTaskVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "题面", description = "题面", example = "tiMian") String tiMian,
        @Schema(title = "初始态势", description = "初始态势", example = "chuShiTaiShi") String chuShiTaiShi,
        @Schema(title = "作业要求", description = "作业要求", example = "zuoYeYaoQiu") String zuoYeYaoQiu,
        @Schema(title = "导调", description = "导调", example = "daoDiao") String daoDiao,
        @Schema(title = "报告模板", description = "报告模板", example = "baoGaoMoBan") String baoGaoMoBan) {
}
