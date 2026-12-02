package com.groma.models.smartplanningapplication.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：线条类型（状态顺序与画布一致；默认初始状态：实线）
 */
@Schema(
        title = "线条类型",
        description = "方圆枚举类型：线条类型；状态顺序与画布一致"
)
@GromaMeta(
        id = "RqQqZJLf1GISU4aVSWb",
        zhName = "线条类型",
        kind = "ENUM"
)
public enum XianTiaoTypeEnum {
    /**
     * 实线
     */
    SHI_XIAN("实线"),

    /**
     * 虚线
     */
    XU_XIAN("虚线");

    private final String zhLabel;

    XianTiaoTypeEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
