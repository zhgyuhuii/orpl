package com.groma.models.infohubv1bc37b778.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：数据源类型（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "数据源类型",
        description = "方圆枚举类型：数据源类型；状态顺序与画布一致"
)
@GromaMeta(
        id = "ozHnJXbj074z2kztWq9",
        zhName = "数据源类型",
        kind = "ENUM"
)
public enum ShuJuYuanTypeEnum {
    ;
    private final String zhLabel;

    ShuJuYuanTypeEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
