package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：水泵运行状态（状态顺序与画布一致；默认初始状态：关闭）
 */
@Schema(
        title = "水泵运行状态",
        description = "方圆枚举类型：水泵运行状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "80da51e60cc447068ea55f16404af3a3",
        zhName = "水泵运行状态",
        kind = "ENUM"
)
public enum ShuiBengRunningStateEnum {
    /**
     * 关闭
     */
    GUAN_BI("关闭"),

    /**
     * 开启
     */
    KAI_QI("开启");

    private final String zhLabel;

    ShuiBengRunningStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
