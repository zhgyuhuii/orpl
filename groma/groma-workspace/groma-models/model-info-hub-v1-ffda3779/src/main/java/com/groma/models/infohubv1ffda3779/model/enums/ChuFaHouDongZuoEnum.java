package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：触发后动作（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "触发后动作",
        description = "方圆枚举类型：触发后动作；状态顺序与画布一致"
)
@GromaMeta(
        id = "re7YnbwiO6twEMfxXZq",
        zhName = "触发后动作",
        kind = "ENUM"
)
public enum ChuFaHouDongZuoEnum {
    ;
    private final String zhLabel;

    ChuFaHouDongZuoEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
