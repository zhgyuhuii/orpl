package com.groma.models.xunhuiv1bc37b778.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 方圆枚举类型：空间类型（状态顺序与画布一致；默认初始状态：点位）
 */
@GromaMeta(
        id = "6wNeBL4zjW2JVddLMgb",
        zhName = "空间类型",
        kind = "ENUM"
)
public enum KongJianTypeEnum {
    /**
     * 点位
     */
    POINT("点位"),

    /**
     * 路线
     */
    ROUTE("路线"),

    /**
     * 圆形区域
     */
    YUAN_XING_AREA("圆形区域"),

    /**
     * 多边形区域
     */
    DUO_BIAN_XING_AREA("多边形区域");

    private final String zhLabel;

    KongJianTypeEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
