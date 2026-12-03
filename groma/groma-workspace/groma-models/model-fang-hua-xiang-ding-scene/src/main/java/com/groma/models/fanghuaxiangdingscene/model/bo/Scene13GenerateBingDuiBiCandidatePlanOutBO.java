package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import java.lang.String;

/**
 * 过程「3-生成并对比候选方案」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "9bb4e3d31519444bb94334883bb93172#outBo",
        zhName = "3-生成并对比候选方案输出BO",
        kind = "OUT_BO"
)
public final class Scene13GenerateBingDuiBiCandidatePlanOutBO {
    private final boolean succeeded;

    /**
     * 双向形参：作业
     */
    private final ZuoYeEntity zuoYe;

    /**
     * 输出形参：分析过程
     */
    private final String analyzeProcedure;

    public Scene13GenerateBingDuiBiCandidatePlanOutBO(boolean succeeded, ZuoYeEntity zuoYe,
            String analyzeProcedure) {
        this.succeeded = succeeded;
        this.zuoYe = zuoYe;
        this.analyzeProcedure = analyzeProcedure;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public ZuoYeEntity getZuoYe() {
        return this.zuoYe;
    }

    public String getAnalyzeProcedure() {
        return this.analyzeProcedure;
    }
}
