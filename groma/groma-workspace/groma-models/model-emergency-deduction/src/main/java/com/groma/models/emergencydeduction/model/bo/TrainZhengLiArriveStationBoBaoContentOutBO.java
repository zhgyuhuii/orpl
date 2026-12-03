package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「整理到达车站播报内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "395564f2fb0e488cb13e71e8ba730e98#outBo",
        zhName = "整理到达车站播报内容输出BO",
        kind = "OUT_BO"
)
public final class TrainZhengLiArriveStationBoBaoContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：播报内容
     */
    private final String boBaoContent;

    public TrainZhengLiArriveStationBoBaoContentOutBO(boolean succeeded, String boBaoContent) {
        this.succeeded = succeeded;
        this.boBaoContent = boBaoContent;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getBoBaoContent() {
        return this.boBaoContent;
    }
}
