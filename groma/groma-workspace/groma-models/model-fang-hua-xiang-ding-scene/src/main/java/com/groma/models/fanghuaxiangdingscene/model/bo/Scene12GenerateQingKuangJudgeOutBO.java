package com.groma.models.fanghuaxiangdingscene.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import java.lang.String;

/**
 * 过程「2-生成情况判断」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "313458b5df304f9fbe47bcafc05b1030#outBo",
        zhName = "2-生成情况判断输出BO",
        kind = "OUT_BO"
)
public final class Scene12GenerateQingKuangJudgeOutBO {
    private final boolean succeeded;

    /**
     * 双向形参：作业
     */
    private final ZuoYeEntity zuoYe;

    /**
     * 输出形参：分析结果
     */
    private final String analyzeResult;

    public Scene12GenerateQingKuangJudgeOutBO(boolean succeeded, ZuoYeEntity zuoYe,
            String analyzeResult) {
        this.succeeded = succeeded;
        this.zuoYe = zuoYe;
        this.analyzeResult = analyzeResult;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public ZuoYeEntity getZuoYe() {
        return this.zuoYe;
    }

    public String getAnalyzeResult() {
        return this.analyzeResult;
    }
}
