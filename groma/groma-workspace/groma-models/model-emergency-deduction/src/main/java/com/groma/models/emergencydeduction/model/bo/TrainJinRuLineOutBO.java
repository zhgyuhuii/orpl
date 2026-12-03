package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;

/**
 * 过程「列车进入线路」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "712d0d0c239a41e79b7b4ebbdf98f74a#outBo",
        zhName = "列车进入线路输出BO",
        kind = "OUT_BO"
)
public final class TrainJinRuLineOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：运行关联
     */
    private final LineWithTrainEntity runningRelation;

    public TrainJinRuLineOutBO(boolean succeeded, LineWithTrainEntity runningRelation) {
        this.succeeded = succeeded;
        this.runningRelation = runningRelation;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public LineWithTrainEntity getRunningRelation() {
        return this.runningRelation;
    }
}
