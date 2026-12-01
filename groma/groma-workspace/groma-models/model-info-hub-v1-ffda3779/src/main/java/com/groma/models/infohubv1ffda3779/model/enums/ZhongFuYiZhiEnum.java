package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 方圆枚举类型：重复抑制（状态顺序与画布一致；默认初始状态：）
 */
@Schema(
        title = "重复抑制",
        description = "方圆枚举类型：重复抑制；状态顺序与画布一致"
)
@GromaMeta(
        id = "3OfctVP851mwE2cwlgf",
        zhName = "重复抑制",
        kind = "ENUM"
)
public enum ZhongFuYiZhiEnum {
    ;
    private final String zhLabel;

    ZhongFuYiZhiEnum(String zhLabel) {
        this.zhLabel = zhLabel;
    }

    /**
     * 状态中文原名
     */
    public String getZhLabel() {
        return this.zhLabel;
    }
}
