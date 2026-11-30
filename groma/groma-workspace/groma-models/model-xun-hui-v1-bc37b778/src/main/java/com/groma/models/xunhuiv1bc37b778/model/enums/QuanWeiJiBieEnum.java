package com.groma.models.xunhuiv1bc37b778.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 方圆枚举类型：权威级别（状态顺序与画布一致；默认初始状态：）
 */
@GromaMeta(
        id = "KRpYySX0rRVxRdS5NAg",
        zhName = "权威级别",
        kind = "ENUM"
)
public enum QuanWeiJiBieEnum {
    ;
    private final String zhLabel;

    QuanWeiJiBieEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
