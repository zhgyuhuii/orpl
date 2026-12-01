package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：属于推送规则）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "属于推送规则",
        description = "方圆对象类型：属于推送规则"
)
public record ShuYuTuiSongGuiZeVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "事件推送规则", description = "事件推送规则", example = "[]") List<String> shiJianTuiSongGuiZe,
        @Schema(title = "专题", description = "专题", example = "[]") List<String> zhuanTi) {
}
