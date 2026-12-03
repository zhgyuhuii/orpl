package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeFileExistsOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeIsEmptyFileOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeReadTextContentOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileTypeEntity;
import java.lang.String;

/**
 * 文件类型 业务过程服务接口
 */
public interface IFileTypeService {
    /**
     * 过程「判断文件是否存在」
     */
    FileTypeFileExistsOutBO fileExists(GromaWorldContext ctx, FileTypeEntity self, boolean exists);

    /**
     * 过程「判断是否为空文件」
     */
    FileTypeIsEmptyFileOutBO isEmptyFile(GromaWorldContext ctx, FileTypeEntity self, boolean empty);

    /**
     * 过程「文件初始化」
     */
    boolean fileInit(GromaWorldContext ctx, FileTypeEntity self);

    /**
     * 过程「读取文本内容」
     */
    FileTypeReadTextContentOutBO readTextContent(GromaWorldContext ctx, FileTypeEntity self,
            String fileContent);
}
