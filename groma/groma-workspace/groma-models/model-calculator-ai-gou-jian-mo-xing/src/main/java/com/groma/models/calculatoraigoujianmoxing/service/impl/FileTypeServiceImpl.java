package com.groma.models.calculatoraigoujianmoxing.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceFileExistsOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceFileInitOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceIsFileEmptyOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileServiceReadTextContentOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeFileExistsOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeIsEmptyFileOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeReadTextContentOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileServiceEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileTypeEntity;
import com.groma.models.calculatoraigoujianmoxing.service.IFileServiceService;
import com.groma.models.calculatoraigoujianmoxing.service.IFileTypeService;
import java.lang.Double;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 文件类型 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class FileTypeServiceImpl implements IFileTypeService {
    private final IFileServiceService fileServiceService;

    public FileTypeServiceImpl(@Lazy IFileServiceService fileServiceService) {
        this.fileServiceService = fileServiceService;
    }

    @Override
    public FileTypeFileExistsOutBO fileExists(GromaWorldContext ctx, FileTypeEntity self,
            boolean exists) {
        // @GromaUserCode-START ["ae6ce890734549a29aa10b5b358bab99"]
        // 过程「判断文件是否存在」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ae6ce890734549a29aa10b5b358bab99"]

        FileServiceEntity fileService1 = null;
        boolean succeeded = false;
        FileServiceFileExistsOutBO __res0 = null;
        __res0 = this.fileServiceService.fileExists(ctx, fileService1, self.getPath(), false, false);
        if (!__res0.isSucceeded()) {
            return new com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeFileExistsOutBO(false, false);
        }
        succeeded = __res0.getSucceeded();
        exists = __res0.getExists();
        return new FileTypeFileExistsOutBO(true, exists);
    }

    @Override
    public FileTypeIsEmptyFileOutBO isEmptyFile(GromaWorldContext ctx, FileTypeEntity self,
            boolean empty) {
        // @GromaUserCode-START ["4da6a71b5a2943d887fd9249ef48d05c"]
        // 过程「判断是否为空文件」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4da6a71b5a2943d887fd9249ef48d05c"]

        FileServiceEntity fileService1 = null;
        boolean succeeded = false;
        FileServiceIsFileEmptyOutBO __res0 = null;
        __res0 = this.fileServiceService.isFileEmpty(ctx, fileService1, self.getPath(), false, false);
        if (!__res0.isSucceeded()) {
            return new com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeIsEmptyFileOutBO(false, false);
        }
        succeeded = __res0.getSucceeded();
        empty = __res0.getEmpty();
        return new FileTypeIsEmptyFileOutBO(true, empty);
    }

    @Override
    public boolean fileInit(GromaWorldContext ctx, FileTypeEntity self) {
        // @GromaUserCode-START ["bf6717304c85425eb4e697d24ab6d95a"]
        // 过程「文件初始化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bf6717304c85425eb4e697d24ab6d95a"]

        FileServiceEntity fileService = null;
        FileInfoEntity fileInfo = null;
        String errorMessage = "";
        boolean succeeded = false;
        FileServiceFileInitOutBO __res0 = null;
        String __out1 = null;
        String __out2 = null;
        Double __out3 = null;
        Long __out4 = null;
        Long __out5 = null;
        String __out6 = null;
        __res0 = this.fileServiceService.fileInit(ctx, fileService, self.getPath(), false, null, "");
        if (!__res0.isSucceeded()) {
            return false;
        }
        fileInfo = __res0.getFileInfo();
        errorMessage = __res0.getErrorMessage();
        succeeded = __res0.getSucceeded();
         {
            // 赋值（assignment.assign） a = 文件信息.名称; 写出: b → 本对象.名称;
            String v0 = fileInfo.getName();
            String r = v0;
            __out1 = r;
            self.setName(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 文件信息.类型; 写出: b → 本对象.类型;
            String v0 = fileInfo.getType();
            String r = v0;
            __out2 = r;
            self.setType(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 文件信息.大小; 写出: b → 本对象.大小;
            double v0 = fileInfo.getSize();
            double r = v0;
            __out3 = r;
            self.setSize(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 文件信息.创建时间; 写出: b → 本对象.创建时间;
            long v0 = fileInfo.getCreateTime();
            long r = v0;
            __out4 = r;
            self.setCreateTime(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 文件信息.修改时间; 写出: b → 本对象.修改时间;
            long v0 = fileInfo.getModifyTime();
            long r = v0;
            __out5 = r;
            self.setModifyTime(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 文件信息.哈希值; 写出: b → 本对象.哈希值;
            String v0 = fileInfo.getHashValue();
            String r = v0;
            __out6 = r;
            self.setHashValue(r, ctx);
        }
        return true;
    }

    @Override
    public FileTypeReadTextContentOutBO readTextContent(GromaWorldContext ctx, FileTypeEntity self,
            String fileContent) {
        // @GromaUserCode-START ["615b216a7eba490a90e986eeae52eea9"]
        // 过程「读取文本内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["615b216a7eba490a90e986eeae52eea9"]

        FileServiceEntity fileService1 = null;
        boolean succeeded = false;
        FileServiceReadTextContentOutBO __res0 = null;
        __res0 = this.fileServiceService.readTextContent(ctx, fileService1, self.getPath(), false, "");
        if (!__res0.isSucceeded()) {
            return new com.groma.models.calculatoraigoujianmoxing.model.bo.FileTypeReadTextContentOutBO(false, "");
        }
        succeeded = __res0.getSucceeded();
        fileContent = __res0.getFileContent();
        return new FileTypeReadTextContentOutBO(true, fileContent);
    }
}
