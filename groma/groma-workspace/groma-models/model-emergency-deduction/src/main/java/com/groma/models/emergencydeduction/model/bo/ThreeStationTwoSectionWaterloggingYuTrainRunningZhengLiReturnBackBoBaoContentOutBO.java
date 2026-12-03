package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「整理折返播报内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "3ecd0c702c284dc5ab8541fba5a9d4cc#outBo",
        zhName = "整理折返播报内容输出BO",
        kind = "OUT_BO"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：内容
     */
    private final String content;

    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO(
            boolean succeeded, String content) {
        this.succeeded = succeeded;
        this.content = content;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getContent() {
        return this.content;
    }
}
