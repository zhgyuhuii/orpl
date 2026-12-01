package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：合规状态（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "合规状态",
        description = "方圆枚举类型：合规状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "89YRQer3nKfbLr52IL0",
        zhName = "合规状态",
        kind = "ENUM"
)
public enum HeGuiStateEnum {
    ;
    private final String zhLabel;

    HeGuiStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
