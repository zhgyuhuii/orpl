package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：挡水墙状态（状态顺序与画布一致；默认初始状态：完好）
 */
@Schema(
        title = "挡水墙状态",
        description = "方圆枚举类型：挡水墙状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "658386042f2d4451a616cae733dfde05",
        zhName = "挡水墙状态",
        kind = "ENUM"
)
public enum FloodWallStateEnum {
    /**
     * 完好
     */
    INTACT("完好"),

    /**
     * 失效
     */
    FAILED("失效");

    private final String zhLabel;

    FloodWallStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
