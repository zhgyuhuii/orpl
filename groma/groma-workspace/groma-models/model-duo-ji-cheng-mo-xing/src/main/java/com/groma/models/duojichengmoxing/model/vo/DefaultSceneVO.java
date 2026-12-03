package com.groma.models.duojichengmoxing.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：默认场景）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "默认场景",
        description = "方圆对象类型：默认场景"
)
public record DefaultSceneVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "子类1", description = "子类1", example = "ziLei1_01") String ziLei1,
        @Schema(title = "文本1", description = "文本1", example = "text1") String text1) {
}
