package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：作战计划）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "作战计划",
        description = "方圆对象类型：作战计划"
)
public record CombatPlanVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "描述", description = "描述", example = "miaoShu") String miaoShu,
        @Schema(title = "计划标识", description = "计划标识", example = "plannedIdentifier") String plannedIdentifier,
        @Schema(title = "创建时间", description = "创建时间", example = "0") long createTime) {
}
