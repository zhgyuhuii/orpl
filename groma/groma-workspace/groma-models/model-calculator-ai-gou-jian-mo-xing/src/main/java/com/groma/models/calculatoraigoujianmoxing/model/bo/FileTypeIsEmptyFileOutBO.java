package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「判断是否为空文件」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "4da6a71b5a2943d887fd9249ef48d05c#outBo",
        zhName = "判断是否为空文件输出BO",
        kind = "OUT_BO"
)
public final class FileTypeIsEmptyFileOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：是否为空
     */
    private final boolean empty;

    public FileTypeIsEmptyFileOutBO(boolean succeeded, boolean empty) {
        this.succeeded = succeeded;
        this.empty = empty;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public boolean getEmpty() {
        return this.empty;
    }
}
