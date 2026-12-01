package com.groma.models.infohubv1bc37b778.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：通用状态（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "通用状态",
        description = "方圆枚举类型：通用状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "1LvvifBOh9STchb3VNw",
        zhName = "通用状态",
        kind = "ENUM"
)
public enum TongYongStateEnum {
    ;
    private final String zhLabel;

    TongYongStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
