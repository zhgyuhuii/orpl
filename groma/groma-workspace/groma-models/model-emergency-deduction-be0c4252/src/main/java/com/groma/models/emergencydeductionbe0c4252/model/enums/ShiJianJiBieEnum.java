package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：事件级别（状态顺序与画布一致；默认初始状态：普通）
 */
@Schema(
        title = "事件级别",
        description = "方圆枚举类型：事件级别；状态顺序与画布一致"
)
@GromaMeta(
        id = "ErxrbJSf3dfVcG3gscx",
        zhName = "事件级别",
        kind = "ENUM"
)
public enum ShiJianJiBieEnum {
    /**
     * 普通
     */
    PU_TONG("普通"),

    /**
     * 关键
     */
    GUAN_KEY("关键");

    private final String zhLabel;

    ShiJianJiBieEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
