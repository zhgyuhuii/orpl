package com.groma.models.fanghuaxiangdingscene.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：作业阶段（状态顺序与画布一致；默认初始状态：枚举值1）
 */
@Schema(
        title = "作业阶段",
        description = "方圆枚举类型：作业阶段；状态顺序与画布一致"
)
@GromaMeta(
        id = "c3868211cd9e4794828900270eb52967",
        zhName = "作业阶段",
        kind = "ENUM"
)
public enum ZuoYeStageEnum {
    /**
     * 枚举值1
     */
    MEI_JU_VALUE_1("枚举值1"),

    /**
     * 枚举值2
     */
    MEI_JU_VALUE_2("枚举值2");

    private final String zhLabel;

    ZuoYeStageEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
