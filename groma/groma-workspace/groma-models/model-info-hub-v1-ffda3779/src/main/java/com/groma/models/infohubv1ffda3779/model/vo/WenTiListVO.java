package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：问题列表）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "问题列表",
        description = "方圆对象类型：问题列表"
)
public record WenTiListVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "问题内容", description = "问题内容", example = "wenTiContent") String wenTiContent,
        @Schema(title = "用户角色", description = "用户角色", example = "yongHuJiaoSe") String yongHuJiaoSe) {
}
