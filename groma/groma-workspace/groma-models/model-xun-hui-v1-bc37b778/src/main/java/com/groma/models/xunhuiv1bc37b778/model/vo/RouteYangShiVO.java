package com.groma.models.xunhuiv1bc37b778.model.vo;

import com.groma.models.xunhuiv1bc37b778.model.enums.XianTiaoTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：路线样式）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "路线样式"
)
public record RouteYangShiVO(String instanceId, boolean alive, XianTiaoTypeEnum xianTiaoType,
        String yanSe, String jianGeYanSe, double xianTiaoWidth, double touMingDu,
        double jianGeLength, double moShi) {
}
