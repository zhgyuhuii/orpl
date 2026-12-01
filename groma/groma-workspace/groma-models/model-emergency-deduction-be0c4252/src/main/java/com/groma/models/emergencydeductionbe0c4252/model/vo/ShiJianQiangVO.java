package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：事件墙）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "事件墙",
        description = "方圆对象类型：事件墙"
)
public record ShiJianQiangVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "事件列表", description = "事件列表", example = "[]") List<String> shiJianList,
        @Schema(title = "事件墙信息", description = "事件墙信息", example = "shiJianQiangInfo") String shiJianQiangInfo) {
}
