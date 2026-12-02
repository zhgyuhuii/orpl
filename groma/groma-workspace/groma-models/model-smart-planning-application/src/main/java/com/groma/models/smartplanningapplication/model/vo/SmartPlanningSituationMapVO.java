package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：智能筹划态势地图）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "智能筹划态势地图",
        description = "方圆对象类型：智能筹划态势地图"
)
public record SmartPlanningSituationMapVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "筹划地图", description = "筹划地图", example = "chouHuaDiTu_01") String chouHuaDiTu,
        @Schema(title = "态势设施单元", description = "态势设施单元", example = "[]") List<String> taiShiSheShiDanYuan,
        @Schema(title = "作战时刻", description = "作战时刻", example = "[]") List<String> zuoZhanTime,
        @Schema(title = "航线点", description = "航线点", example = "[]") List<String> hangXianDian,
        @Schema(title = "作战计划", description = "作战计划", example = "[]") List<String> combatPlan,
        @Schema(title = "指定作战计划标识", description = "指定作战计划标识；默认值：1", example = "0") long zhiDingCombatPlanIdentifier) {
}
