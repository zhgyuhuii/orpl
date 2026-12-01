package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：通知类型（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "通知类型",
        description = "方圆枚举类型：通知类型；状态顺序与画布一致"
)
@GromaMeta(
        id = "ymX7nQjccwqngfa399w",
        zhName = "通知类型",
        kind = "ENUM"
)
public enum TongZhiTypeEnum {
    ;
    private final String zhLabel;

    TongZhiTypeEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
