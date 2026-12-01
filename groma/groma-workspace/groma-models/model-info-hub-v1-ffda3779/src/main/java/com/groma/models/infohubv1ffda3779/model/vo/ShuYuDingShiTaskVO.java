package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：属于定时任务）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "属于定时任务",
        description = "方圆对象类型：属于定时任务"
)
public record ShuYuDingShiTaskVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "定时报告任务", description = "定时报告任务", example = "[]") List<String> dingShiBaoGaoTask,
        @Schema(title = "专题", description = "专题", example = "[]") List<String> zhuanTi) {
}
