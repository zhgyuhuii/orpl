package com.groma.models.xunhuiv1bc37b778.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 方圆枚举类型：报告状态（状态顺序与画布一致；默认初始状态：）
 */
@GromaMeta(
        id = "Lw1ekYlC8EABPP5a95F",
        zhName = "报告状态",
        kind = "ENUM"
)
public enum BaoGaoStateEnum {
    ;
    private final String zhLabel;

    BaoGaoStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
