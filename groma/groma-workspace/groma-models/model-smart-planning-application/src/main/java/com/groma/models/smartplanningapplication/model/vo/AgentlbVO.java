package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：agent列表）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "agent列表",
        description = "方圆对象类型：agent列表"
)
public record AgentlbVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "支持能力", description = "支持能力", example = "[]") List<String> zhiChiCapacity,
        @Schema(title = "是否可用", description = "是否可用", example = "false") boolean available,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "显示名称", description = "显示名称", example = "xianShiName") String xianShiName,
        @Schema(title = "默认模型", description = "默认模型", example = "moRenMoXing") String moRenMoXing,
        @Schema(title = "版本", description = "版本", example = "banBen") String banBen) {
}
