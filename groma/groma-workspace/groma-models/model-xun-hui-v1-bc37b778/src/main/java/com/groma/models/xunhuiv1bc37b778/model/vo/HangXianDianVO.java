package com.groma.models.xunhuiv1bc37b778.model.vo;

import com.groma.models.xunhuiv1bc37b778.model.enums.KongJianTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：航线点）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "航线点"
)
public record HangXianDianVO(String instanceId, boolean alive, String objectIdentifier,
        String objectName, String objectType, String zhuTi, String tuCeng, double banJing,
        long stateIdentifier, KongJianTypeEnum kongJianType, String pointYangShi,
        String routeYangShi, String geoPoint, String geoRoute, String geoRegion, String areaYangShi,
        String banSuiInfo, String longitude, String latitude, String height,
        String suoShuDanYuanIdentifier, String suoShuHangXianIdentifier, String index,
        String plannedIdentifier, String zhenYingIdentifier) {
}
