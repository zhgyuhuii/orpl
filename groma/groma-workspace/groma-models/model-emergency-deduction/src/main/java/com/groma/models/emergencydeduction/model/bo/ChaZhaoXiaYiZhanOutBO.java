package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「查找下一站」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "83e884099f1740a2b714d1cf935ea7b9#outBo",
        zhName = "查找下一站输出BO",
        kind = "OUT_BO"
)
public final class ChaZhaoXiaYiZhanOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：是否找到
     */
    private final boolean found;

    public ChaZhaoXiaYiZhanOutBO(boolean succeeded, boolean found) {
        this.succeeded = succeeded;
        this.found = found;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public boolean getFound() {
        return this.found;
    }
}
