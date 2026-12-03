package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「整理到达终点站播报内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "8873bc2ff1d94a6d83330aa16e88e544#outBo",
        zhName = "整理到达终点站播报内容输出BO",
        kind = "OUT_BO"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：内容
     */
    private final String content;

    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO(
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
