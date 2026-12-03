package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「转换JSON」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "WgK8PvOdlWTIEGBJmhY#outBo",
        zhName = "转换JSON输出BO",
        kind = "OUT_BO"
)
public final class ShiJianQiangZhuanHuanJsonOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：文本
     */
    private final String text;

    public ShiJianQiangZhuanHuanJsonOutBO(boolean succeeded, String text) {
        this.succeeded = succeeded;
        this.text = text;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getText() {
        return this.text;
    }
}
