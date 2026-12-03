package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 过程「读取文本内容」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "615b216a7eba490a90e986eeae52eea9#outBo",
        zhName = "读取文本内容输出BO",
        kind = "OUT_BO"
)
public final class FileTypeReadTextContentOutBO {
    private final boolean succeeded;

    /**
     * 输出形参：文件内容
     */
    private final String fileContent;

    public FileTypeReadTextContentOutBO(boolean succeeded, String fileContent) {
        this.succeeded = succeeded;
        this.fileContent = fileContent;
    }

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public String getFileContent() {
        return this.fileContent;
    }
}
