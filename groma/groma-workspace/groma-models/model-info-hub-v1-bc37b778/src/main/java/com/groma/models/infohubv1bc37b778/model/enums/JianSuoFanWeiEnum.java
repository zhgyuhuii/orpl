package com.groma.models.infohubv1bc37b778.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：检索范围（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "检索范围",
        description = "方圆枚举类型：检索范围；状态顺序与画布一致"
)
@GromaMeta(
        id = "rIsDZpFlCNEnddabtxg",
        zhName = "检索范围",
        kind = "ENUM"
)
public enum JianSuoFanWeiEnum {
    ;
    private final String zhLabel;

    JianSuoFanWeiEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
