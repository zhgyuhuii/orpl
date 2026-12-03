package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;

/**
 * 过程「0-发布作业」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "1c50e8f7b5f84ec69425dba97135c393#outBo",
        zhName = "0-发布作业输出BO",
        kind = "OUT_BO"
)
public final class Scene10FaBuZuoYeOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：作业任务
     */
    private final ZuoYeTaskEntity zuoYeTask;

    public Scene10FaBuZuoYeOutBO(boolean succeeded, ZuoYeTaskEntity zuoYeTask) {
        this.succeeded = succeeded;
        this.zuoYeTask = zuoYeTask;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public ZuoYeTaskEntity getZuoYeTask() {
        return this.zuoYeTask;
    }
}
