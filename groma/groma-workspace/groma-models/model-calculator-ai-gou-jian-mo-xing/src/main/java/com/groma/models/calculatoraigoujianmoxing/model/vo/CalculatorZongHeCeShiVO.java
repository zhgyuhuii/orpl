package com.groma.models.calculatoraigoujianmoxing.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：计算器综合测试）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "计算器综合测试",
        description = "方圆对象类型：计算器综合测试"
)
public record CalculatorZongHeCeShiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "计算器实例", description = "计算器实例", example = "calculatorShiLi_01") String calculatorShiLi,
        @Schema(title = "测试变量", description = "测试变量", example = "ceShiBianLiang_01") String ceShiBianLiang) {
}
