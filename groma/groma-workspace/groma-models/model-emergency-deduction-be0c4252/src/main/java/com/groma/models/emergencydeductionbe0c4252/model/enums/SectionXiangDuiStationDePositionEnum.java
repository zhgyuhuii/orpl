package com.groma.models.emergencydeductionbe0c4252.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：区间相对车站的位置（状态顺序与画布一致；默认初始状态：里程增大侧）
 */
@Schema(
        title = "区间相对车站的位置",
        description = "方圆枚举类型：区间相对车站的位置；状态顺序与画布一致"
)
@GromaMeta(
        id = "5fb684a7af594d10a896139254fbd228",
        zhName = "区间相对车站的位置",
        kind = "ENUM"
)
public enum SectionXiangDuiStationDePositionEnum {
    /**
     * 里程增大侧
     */
    MILEAGE_INCREASE_CE("里程增大侧"),

    /**
     * 里程减小侧
     */
    MILEAGE_DECREASE_CE("里程减小侧");

    private final String zhLabel;

    SectionXiangDuiStationDePositionEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
