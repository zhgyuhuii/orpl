package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「播报内容整理」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "b74e3c53f1954359ade679670b183da0#outBo",
        zhName = "播报内容整理输出BO",
        kind = "OUT_BO"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：正文
     */
    private final String zhengWen;

    public ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO(
            boolean succeeded, String zhengWen) {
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
