package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;

/**
 * 过程「列车进入线路」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "6cb3e50813844d968e93f7d52bc44d74#outBo",
        zhName = "列车进入线路输出BO",
        kind = "OUT_BO"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：线路与列车
     */
    private final LineWithTrainEntity lineWithTrain;

    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO(boolean succeeded,
            LineWithTrainEntity lineWithTrain) {
        this.succeeded = succeeded;
        this.lineWithTrain = lineWithTrain;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public LineWithTrainEntity getLineWithTrain() {
        return this.lineWithTrain;
    }
}
