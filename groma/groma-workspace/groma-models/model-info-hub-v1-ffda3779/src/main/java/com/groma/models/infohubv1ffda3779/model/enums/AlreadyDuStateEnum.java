package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：已读状态（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "已读状态",
        description = "方圆枚举类型：已读状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "iEStM8hmZsxrBodZAMy",
        zhName = "已读状态",
        kind = "ENUM"
)
public enum AlreadyDuStateEnum {
    ;
    private final String zhLabel;

    AlreadyDuStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
