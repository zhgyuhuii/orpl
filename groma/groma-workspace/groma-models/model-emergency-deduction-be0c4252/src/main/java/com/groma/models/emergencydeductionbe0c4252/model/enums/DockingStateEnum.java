package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：停靠状态（状态顺序与画布一致；默认初始状态：未开始）
 */
@Schema(
        title = "停靠状态",
        description = "方圆枚举类型：停靠状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "fb5d9768226f4ea084499703aba34fd6",
        zhName = "停靠状态",
        kind = "ENUM"
)
public enum DockingStateEnum {
    /**
     * 未开始
     */
    NOT_STARTED("未开始"),

    /**
     * 停靠中
     */
    DOCKING("停靠中"),

    /**
     * 已结束
     */
    FINISHED("已结束");

    private final String zhLabel;

    DockingStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
