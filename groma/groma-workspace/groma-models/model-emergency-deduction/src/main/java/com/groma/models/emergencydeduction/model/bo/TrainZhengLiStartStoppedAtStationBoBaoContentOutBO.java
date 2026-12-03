package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「整理开始停站播报内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "575a88cce3f84667a13ef3a3dad186df#outBo",
        zhName = "整理开始停站播报内容输出BO",
        kind = "OUT_BO"
)
public final class TrainZhengLiStartStoppedAtStationBoBaoContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：播报正文
     */
    private final String boBaoZhengWen;

    public TrainZhengLiStartStoppedAtStationBoBaoContentOutBO(boolean succeeded,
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
