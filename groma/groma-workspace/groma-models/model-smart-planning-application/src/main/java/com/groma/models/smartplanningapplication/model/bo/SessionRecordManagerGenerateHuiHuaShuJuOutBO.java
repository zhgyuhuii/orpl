package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「生成会话数据」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "b2ebdc49f50d405c9f7eb7fabc64425a#outBo",
        zhName = "生成会话数据输出BO",
        kind = "OUT_BO"
)
public final class SessionRecordManagerGenerateHuiHuaShuJuOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：会话数据
     */
    private final String huiHuaShuJu;

    public SessionRecordManagerGenerateHuiHuaShuJuOutBO(boolean succeeded, String huiHuaShuJu) {
        this.succeeded = succeeded;
        this.huiHuaShuJu = huiHuaShuJu;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getHuiHuaShuJu() {
        return this.huiHuaShuJu;
    }
}
