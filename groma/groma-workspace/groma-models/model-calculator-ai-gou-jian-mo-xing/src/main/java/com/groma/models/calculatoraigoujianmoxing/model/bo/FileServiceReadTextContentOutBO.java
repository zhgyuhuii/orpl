package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「读取文本内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "3UULlXsUgqgKXOiinlG#outBo",
        zhName = "读取文本内容输出BO",
        kind = "OUT_BO"
)
public final class FileServiceReadTextContentOutBO {
    private final boolean succeeded1;

    /**
     * 输出形参：是否成功
     */
    private final boolean succeeded;

    /**
     * 输出形参：文件内容
     */
    private final String fileContent;

    public FileServiceReadTextContentOutBO(boolean succeeded1, boolean succeeded,
            String fileContent) {
        this.succeeded1 = succeeded1;
        this.succeeded = succeeded;
        this.fileContent = fileContent;
    }

    public boolean isSucceeded() {
        return this.succeeded1;
    }

    public boolean getSucceeded() {
        return this.succeeded;
    }

    public String getFileContent() {
        return this.fileContent;
    }
}
