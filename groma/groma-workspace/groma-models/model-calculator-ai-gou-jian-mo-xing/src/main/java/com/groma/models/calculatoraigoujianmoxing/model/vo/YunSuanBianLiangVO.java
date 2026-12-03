package com.groma.models.calculatoraigoujianmoxing.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：运算变量）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "运算变量",
        description = "方圆对象类型：运算变量"
)
public record YunSuanBianLiangVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "变量b", description = "变量b", example = "0.0") double bianLiangB,
        @Schema(title = "变量a", description = "变量a", example = "0.0") double bianLiangA) {
}
