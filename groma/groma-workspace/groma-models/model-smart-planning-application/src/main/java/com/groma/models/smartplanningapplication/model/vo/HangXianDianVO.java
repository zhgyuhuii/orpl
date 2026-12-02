package com.groma.models.smartplanningapplication.model.vo;

import com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：航线点）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "航线点",
        description = "方圆对象类型：航线点"
)
public record HangXianDianVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "对象标识", description = "对象标识", example = "objectIdentifier") String objectIdentifier,
        @Schema(title = "对象名称", description = "对象名称", example = "objectName") String objectName,
        @Schema(title = "对象类型", description = "对象类型", example = "objectType") String objectType,
        @Schema(title = "主题", description = "主题", example = "zhuTi") String zhuTi,
        @Schema(title = "图层", description = "图层", example = "tuCeng") String tuCeng,
        @Schema(title = "半径", description = "半径", example = "0.0") double banJing,
        @Schema(title = "状态标识", description = "状态标识；默认值：0", example = "0") long stateIdentifier,
        @Schema(title = "空间类型", description = "空间类型；默认值：点位；初始状态：点位", example = "点位") KongJianTypeEnum kongJianType,
        @Schema(title = "点位样式", description = "点位样式", example = "pointYangShi") String pointYangShi,
        @Schema(title = "路线样式", description = "路线样式", example = "routeYangShi") String routeYangShi,
        @Schema(title = "地理点位", description = "地理点位", example = "geoPoint") String geoPoint,
        @Schema(title = "地理路线", description = "地理路线", example = "geoRoute") String geoRoute,
        @Schema(title = "地理区域", description = "地理区域", example = "geoRegion") String geoRegion,
        @Schema(title = "区域样式", description = "区域样式", example = "areaYangShi") String areaYangShi,
        @Schema(title = "伴随信息", description = "伴随信息", example = "banSuiInfo") String banSuiInfo,
        @Schema(title = "经度", description = "经度", example = "longitude") String longitude,
        @Schema(title = "纬度", description = "纬度", example = "latitude") String latitude,
        @Schema(title = "高度", description = "高度", example = "height") String height,
        @Schema(title = "所属单元标识", description = "所属单元标识", example = "suoShuDanYuanIdentifier") String suoShuDanYuanIdentifier,
        @Schema(title = "所属航线标识", description = "所属航线标识", example = "suoShuHangXianIdentifier") String suoShuHangXianIdentifier,
        @Schema(title = "序号", description = "序号", example = "index") String index,
        @Schema(title = "计划标识", description = "计划标识", example = "plannedIdentifier") String plannedIdentifier,
        @Schema(title = "阵营标识", description = "阵营标识", example = "zhenYingIdentifier") String zhenYingIdentifier) {
}
