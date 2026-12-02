package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：session列表）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "session列表",
        description = "方圆对象类型：session列表"
)
public record SessionlbVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "创建时间", description = "创建时间", example = "createTime") String createTime,
        @Schema(title = "会话状态", description = "会话状态", example = "huiHuaState") String huiHuaState,
        @Schema(title = "agent名称", description = "agent名称", example = "agentName") String agentName,
        @Schema(title = "会话id", description = "会话id", example = "huiHuaId") String huiHuaId) {
}
