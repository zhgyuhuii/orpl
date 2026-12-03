package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceFileExistsOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceFileInitOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceIsFileEmptyOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceReadTextContentOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileServiceEntity;
import java.lang.String;

/**
 * 文件服务 业务过程服务接口
 */
public interface IFileServiceService {
    /**
     * 过程「读取文本内容」
     */
    FileServiceReadTextContentOutBO readTextContent(GromaWorldContext ctx, FileServiceEntity self,
            String pathIdentifier, boolean succeeded, String fileContent);

    /**
     * 过程「判断文件是否为空」
     */
    FileServiceIsFileEmptyOutBO isFileEmpty(GromaWorldContext ctx, FileServiceEntity self,
            String pathIdentifier, boolean succeeded, boolean empty);

    /**
     * 过程「文件初始化」
     */
    FileServiceFileInitOutBO fileInit(GromaWorldContext ctx, FileServiceEntity self,
            String pathIdentifier, boolean succeeded, FileInfoEntity fileInfo, String errorMessage);

    /**
     * 过程「逐行读取文件内容」
     */
    GromaProcessTask readFileLineByLine(GromaWorldContext ctx, FileServiceEntity self,
            String pathIdentifier, long batchNo, String fileContent);

    /**
     * 过程「判断文件是否存在」
     */
    FileServiceFileExistsOutBO fileExists(GromaWorldContext ctx, FileServiceEntity self,
            String pathIdentifier, boolean exists, boolean succeeded);
}
