package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：地理点位）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "地理点位",
        description = "方圆对象类型：地理点位"
)
public record GeoPointVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "经度", description = "经度", example = "0.0") double longitude,
        @Schema(title = "纬度", description = "纬度", example = "0.0") double latitude,
        @Schema(title = "高度", description = "高度", example = "0.0") double height) {
}
