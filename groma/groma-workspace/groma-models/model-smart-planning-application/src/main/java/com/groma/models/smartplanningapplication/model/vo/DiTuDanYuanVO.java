package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：地图单元）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "地图单元",
        description = "方圆对象类型：地图单元"
)
public record DiTuDanYuanVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "经度", description = "经度", example = "longitude") String longitude,
        @Schema(title = "纬度", description = "纬度", example = "latitude") String latitude,
        @Schema(title = "高度", description = "高度", example = "height") String height,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "类型", description = "类型", example = "type") String type,
        @Schema(title = "标识", description = "标识", example = "identifier") String identifier,
        @Schema(title = "计划标识", description = "计划标识", example = "plannedIdentifier") String plannedIdentifier,
        @Schema(title = "阵营标识", description = "阵营标识", example = "zhenYingIdentifier") String zhenYingIdentifier,
        @Schema(title = "数量", description = "数量", example = "count") String count,
        @Schema(title = "所属编组", description = "所属编组", example = "suoShuBianGroup") String suoShuBianGroup) {
}
