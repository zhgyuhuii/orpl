package com.groma.models.duojichengmoxing.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：子类）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "子类",
        description = "方圆对象类型：子类"
)
public record ZiLeiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "成员", description = "成员；默认值：1", example = "member") String member,
        @Schema(title = "成员", description = "成员；默认值：2", example = "member") String member,
        @Schema(title = "父类3成员", description = "父类3成员；默认值：5", example = "0") long fuLei3Member) {
}
