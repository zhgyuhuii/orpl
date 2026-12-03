package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「整理停站结束播报内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "00e1ecd0cd0e46d491fc84b4b8f0e89a#outBo",
        zhName = "整理停站结束播报内容输出BO",
        kind = "OUT_BO"
)
public final class TrainZhengLiStoppedAtStationEndBoBaoContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：播报正文
     */
    private final String boBaoZhengWen;

    public TrainZhengLiStoppedAtStationEndBoBaoContentOutBO(boolean succeeded,
            String boBaoZhengWen) {
        this.succeeded = succeeded;
        this.boBaoZhengWen = boBaoZhengWen;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getBoBaoZhengWen() {
        return this.boBaoZhengWen;
    }
}
