package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;

/**
 * 过程「3-确认评价」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "8b5b74cb07d347c885c4431091b6f286#outBo",
        zhName = "3-确认评价输出BO",
        kind = "OUT_BO"
)
public final class Scene13QueRenPingJiaOutBO {
    private final boolean succeeded;

    /**
     * 双向形参：作业
     */
    private final ZuoYeEntity zuoYe;

    public Scene13QueRenPingJiaOutBO(boolean succeeded, ZuoYeEntity zuoYe) {
        this.succeeded = succeeded;
        this.zuoYe = zuoYe;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public ZuoYeEntity getZuoYe() {
        return this.zuoYe;
    }
}
