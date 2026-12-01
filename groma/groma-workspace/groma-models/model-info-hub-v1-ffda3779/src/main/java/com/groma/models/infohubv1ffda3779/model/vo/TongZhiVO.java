package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：通知）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "通知",
        description = "方圆对象类型：通知"
)
public record TongZhiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "通知ID", description = "通知ID", example = "tongZhiId") String tongZhiId,
        @Schema(title = "接收人", description = "接收人", example = "jieShouRen") String jieShouRen,
        @Schema(title = "关联对象", description = "关联对象", example = "relationObject") String relationObject,
        @Schema(title = "内容", description = "内容", example = "content") String content,
        @Schema(title = "发送时间", description = "发送时间", example = "0") long faSongTime) {
}
