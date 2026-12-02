package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：区域点）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "区域点",
        description = "方圆对象类型：区域点"
)
public record AreaDianVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "区域名称", description = "区域名称", example = "areaName") String areaName,
        @Schema(title = "区域点名称", description = "区域点名称", example = "areaDianName") String areaDianName,
        @Schema(title = "经度", description = "经度", example = "longitude") String longitude,
        @Schema(title = "纬度", description = "纬度", example = "latitude") String latitude,
        @Schema(title = "高度", description = "高度", example = "height") String height,
        @Schema(title = "计划标识", description = "计划标识", example = "plannedIdentifier") String plannedIdentifier,
        @Schema(title = "所属航线标识", description = "所属航线标识", example = "suoShuHangXianIdentifier") String suoShuHangXianIdentifier,
        @Schema(title = "所属单元标识", description = "所属单元标识", example = "suoShuDanYuanIdentifier") String suoShuDanYuanIdentifier) {
}
