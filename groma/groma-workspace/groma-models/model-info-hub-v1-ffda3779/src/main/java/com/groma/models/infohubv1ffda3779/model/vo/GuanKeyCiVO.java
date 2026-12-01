package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：关键词）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "关键词",
        description = "方圆对象类型：关键词"
)
public record GuanKeyCiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "关键词ID", description = "关键词ID", example = "guanKeyCiId") String guanKeyCiId,
        @Schema(title = "关键词内容", description = "关键词内容", example = "guanKeyCiContent") String guanKeyCiContent,
        @Schema(title = "所属报告", description = "所属报告", example = "suoShuBaoGao") String suoShuBaoGao) {
}
