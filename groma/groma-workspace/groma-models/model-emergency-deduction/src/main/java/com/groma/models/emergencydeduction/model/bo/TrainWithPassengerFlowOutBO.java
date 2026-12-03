package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;

/**
 * 过程「到达站点」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "3ed48efb20304acf861ea69ac4df472f#outBo",
        zhName = "到达站点输出BO",
        kind = "OUT_BO"
)
public final class TrainWithPassengerFlowOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：当前停靠关系
     */
    private final StationWithParkedTrainEntity currentParkedRelation;

    public TrainWithPassengerFlowOutBO(boolean succeeded,
            StationWithParkedTrainEntity currentParkedRelation) {
        this.succeeded = succeeded;
        this.currentParkedRelation = currentParkedRelation;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public StationWithParkedTrainEntity getCurrentParkedRelation() {
        return this.currentParkedRelation;
    }
}
