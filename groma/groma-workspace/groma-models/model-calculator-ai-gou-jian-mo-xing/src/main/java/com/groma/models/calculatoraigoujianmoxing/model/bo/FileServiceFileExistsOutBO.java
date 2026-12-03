package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「判断文件是否存在」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "rxdnGDCWlbpOGBwd3RG#outBo",
        zhName = "判断文件是否存在输出BO",
        kind = "OUT_BO"
)
public final class FileServiceFileExistsOutBO {
    private final boolean succeeded1;

    /**
     * 输出形参：是否存在
     */
    private final boolean exists;

    /**
     * 输出形参：是否成功
     */
    private final boolean succeeded;

    public FileServiceFileExistsOutBO(boolean succeeded1, boolean exists, boolean succeeded) {
        this.succeeded1 = succeeded1;
        this.exists = exists;
        this.succeeded = succeeded;
    }

    public boolean isSucceeded() {
        return this.succeeded1;
    }

    public boolean getExists() {
        return this.exists;
    }

    public boolean getSucceeded() {
        return this.succeeded;
    }
}
