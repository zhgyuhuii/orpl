package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：会话记录管理）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "会话记录管理",
        description = "方圆对象类型：会话记录管理"
)
public record SessionRecordManagerVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "会话记录列表", description = "会话记录列表", example = "[]") List<String> sessionRecordList,
        @Schema(title = "会话数据", description = "会话数据", example = "huiHuaShuJu") String huiHuaShuJu) {
}
