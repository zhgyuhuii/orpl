package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「判断文件是否为空」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "IeK32FL7HMYxvSd4PnP#outBo",
        zhName = "判断文件是否为空输出BO",
        kind = "OUT_BO"
)
public final class FileServiceIsFileEmptyOutBO {
    private final boolean succeeded1;

    /**
     * 输出形参：是否成功
     */
    private final boolean succeeded;

    /**
     * 输出形参：是否为空
     */
    private final boolean empty;

    public FileServiceIsFileEmptyOutBO(boolean succeeded1, boolean succeeded, boolean empty) {
        this.succeeded1 = succeeded1;
        this.succeeded = succeeded;
        this.empty = empty;
    }

    public boolean isSucceeded() {
        return this.succeeded1;
    }

    public boolean getSucceeded() {
        return this.succeeded;
    }

    public boolean getEmpty() {
        return this.empty;
    }
}
