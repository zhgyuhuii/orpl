package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：会话记录）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "会话记录",
        description = "方圆对象类型：会话记录"
)
public record SessionRecordVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "会话标识", description = "会话标识", example = "huiHuaIdentifier") String huiHuaIdentifier,
        @Schema(title = "提交内容", description = "提交内容", example = "tiJiaoContent") String tiJiaoContent,
        @Schema(title = "会话状态", description = "会话状态", example = "huiHuaState") String huiHuaState,
        @Schema(title = "生成过程内容", description = "生成过程内容", example = "generateProcedureContent") String generateProcedureContent,
        @Schema(title = "生成结果内容", description = "生成结果内容", example = "generateResultContent") String generateResultContent,
        @Schema(title = "错误信息", description = "错误信息", example = "errorMessage") String errorMessage) {
}
