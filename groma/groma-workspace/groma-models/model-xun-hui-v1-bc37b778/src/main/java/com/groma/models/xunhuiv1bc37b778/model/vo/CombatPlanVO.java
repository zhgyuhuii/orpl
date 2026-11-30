package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：作战计划）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "作战计划"
)
public record CombatPlanVO(String instanceId, boolean alive, String name, String miaoShu,
        String plannedIdentifier, long createTime) {
}
