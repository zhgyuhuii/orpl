package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：站点角色（状态顺序与画布一致；默认初始状态：中间站）
 */
@Schema(
        title = "站点角色",
        description = "方圆枚举类型：站点角色；状态顺序与画布一致"
)
@GromaMeta(
        id = "ecf92b8069e84f0b857d5cb253578aa5",
        zhName = "站点角色",
        kind = "ENUM"
)
public enum ZhanDianJiaoSeEnum {
    /**
     * 始发站
     */
    ORIGIN_STATION("始发站"),

    /**
     * 终点站
     */
    TERMINAL_STATION("终点站"),

    /**
     * 中间站
     */
    INTERMEDIATE_STATION("中间站"),

    /**
     * 既是始发又是终点站
     */
    JI_SHI_SHI_FA_YOU_SHI_TERMINAL_STATION("既是始发又是终点站");

    private final String zhLabel;

    ZhanDianJiaoSeEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
