package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;

/**
 * 过程「判断文件是否存在」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "ae6ce890734549a29aa10b5b358bab99#outBo",
        zhName = "判断文件是否存在输出BO",
        kind = "OUT_BO"
)
public final class FileTypeFileExistsOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：是否存在
     */
    private final boolean exists;

    public FileTypeFileExistsOutBO(boolean succeeded, boolean exists) {
        this.succeeded = succeeded;
        this.exists = exists;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public boolean getExists() {
        return this.exists;
    }
}
