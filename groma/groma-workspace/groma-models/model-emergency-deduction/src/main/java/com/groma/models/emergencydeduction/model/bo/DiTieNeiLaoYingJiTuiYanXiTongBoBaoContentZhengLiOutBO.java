package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「播报内容整理」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "bfca716e4f5a405c8374a7efe1bf6f0f#outBo",
        zhName = "播报内容整理输出BO",
        kind = "OUT_BO"
)
public final class DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：正文
     */
    private final String zhengWen;

    public DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO(boolean succeeded,
            String zhengWen) {
        this.succeeded = succeeded;
        this.zhengWen = zhengWen;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getZhengWen() {
        return this.zhengWen;
    }
}
