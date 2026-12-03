package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import java.lang.String;

/**
 * 过程「4-生成决心报告」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "abfc3ba7f0e74209b32aa749f1711d7c#outBo",
        zhName = "4-生成决心报告输出BO",
        kind = "OUT_BO"
)
public final class Scene14GenerateJueXinBaoGaoOutBO {
    private final boolean succeeded;

    /**
     * 双向形参：作业
     */
    private final ZuoYeEntity zuoYe;

    /**
     * 输出形参：分析过程
     */
    private final String analyzeProcedure;

    public Scene14GenerateJueXinBaoGaoOutBO(boolean succeeded, ZuoYeEntity zuoYe,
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
