package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：是否（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "是否",
        description = "方圆枚举类型：是否；状态顺序与画布一致"
)
@GromaMeta(
        id = "pzfJHtggngOC7ivtAh7",
        zhName = "是否",
        kind = "ENUM"
)
public enum ShiFouEnum {
    ;
    private final String zhLabel;

    ShiFouEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
