package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：车站相对区间的位置（状态顺序与画布一致；默认初始状态：小里程端）
 */
@Schema(
        title = "车站相对区间的位置",
        description = "方圆枚举类型：车站相对区间的位置；状态顺序与画布一致"
)
@GromaMeta(
        id = "6045abd38d25402780d17ec434e67c87",
        zhName = "车站相对区间的位置",
        kind = "ENUM"
)
public enum StationXiangDuiSectionDePositionEnum {
    /**
     * 小里程端
     */
    XIAO_MILEAGE_DUAN("小里程端"),

    /**
     * 大里程端
     */
    DA_MILEAGE_DUAN("大里程端");

    private final String zhLabel;

    StationXiangDuiSectionDePositionEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
