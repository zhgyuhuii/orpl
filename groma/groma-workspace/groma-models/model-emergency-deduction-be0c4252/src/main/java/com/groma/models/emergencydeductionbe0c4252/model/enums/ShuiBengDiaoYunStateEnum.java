package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：水泵调运状态（状态顺序与画布一致；默认初始状态：待命）
 */
@Schema(
        title = "水泵调运状态",
        description = "方圆枚举类型：水泵调运状态；状态顺序与画布一致"
)
@GromaMeta(
        id = "96ffd149e71e4de1b27ece32171351b5",
        zhName = "水泵调运状态",
        kind = "ENUM"
)
public enum ShuiBengDiaoYunStateEnum {
    /**
     * 待命
     */
    DAI_MING("待命"),

    /**
     * 调运中
     */
    DIAO_YUN_ZHONG("调运中"),

    /**
     * 已到位
     */
    ALREADY_DAO_WEI("已到位");

    private final String zhLabel;

    ShuiBengDiaoYunStateEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
