package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;

/**
 * 过程「2-生成初评」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "2ca723a9adc94807a7b8694186fbca33#outBo",
        zhName = "2-生成初评输出BO",
        kind = "OUT_BO"
)
public final class Scene12GenerateChuPingOutBO {
    private final boolean succeeded;

    /**
     * 双向形参：作业
     */
    private final ZuoYeEntity zuoYe;

    public Scene12GenerateChuPingOutBO(boolean succeeded, ZuoYeEntity zuoYe) {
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
