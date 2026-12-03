package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;

/**
 * 过程「到达站点」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "3ed48efb20304acf861ea69ac4df472f#outBo",
        zhName = "到达站点输出BO",
        kind = "OUT_BO"
)
public final class TrainArriveZhanDianOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：当前停靠关系
     */
    private final StationYuTrainEntity currentDockingGuanXi;

    public TrainArriveZhanDianOutBO(boolean succeeded, StationYuTrainEntity currentDockingGuanXi) {
        this.succeeded = succeeded;
        this.currentDockingGuanXi = currentDockingGuanXi;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public StationYuTrainEntity getCurrentDockingGuanXi() {
        return this.currentDockingGuanXi;
    }
}
