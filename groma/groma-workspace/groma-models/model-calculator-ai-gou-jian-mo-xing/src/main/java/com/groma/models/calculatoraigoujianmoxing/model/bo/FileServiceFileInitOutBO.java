package com.groma.models.calculatoraigoujianmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity;
import java.lang.String;

/**
 * 过程「文件初始化」同步执行输出聚合结果 BO
 */
@GromaMeta(
        id = "Ne04mUfbnKpBEjTlARK#outBo",
        zhName = "文件初始化输出BO",
        kind = "OUT_BO"
)
public final class FileServiceFileInitOutBO {
    private final boolean succeeded1;

    /**
     * 输出形参：是否成功
     */
    private final boolean succeeded;

    /**
     * 输出形参：文件信息
     */
    private final FileInfoEntity fileInfo;

    /**
     * 输出形参：错误信息
     */
    private final String errorMessage;

    public FileServiceFileInitOutBO(boolean succeeded1, boolean succeeded, FileInfoEntity fileInfo,
            String errorMessage) {
        this.succeeded1 = succeeded1;
        this.succeeded = succeeded;
        this.fileInfo = fileInfo;
        this.errorMessage = errorMessage;
    }

    public boolean isSucceeded() {
        return this.succeeded1;
    }

    public boolean getSucceeded() {
        return this.succeeded;
    }

    public FileInfoEntity getFileInfo() {
        return this.fileInfo;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }
}
