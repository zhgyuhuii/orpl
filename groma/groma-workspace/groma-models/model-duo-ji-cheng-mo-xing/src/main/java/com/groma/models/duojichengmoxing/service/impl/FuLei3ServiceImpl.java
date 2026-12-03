package com.groma.models.duojichengmoxing.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.FuLei3Entity;
import com.groma.models.duojichengmoxing.service.IFuLei3Service;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 父类3 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class FuLei3ServiceImpl implements IFuLei3Service {
    @Override
    public boolean fuLei3Procedure(GromaWorldContext ctx, FuLei3Entity self) {
        // @GromaUserCode-START ["lZE5f5ns3Ttq10zNRDn"]
        // 过程「父类3过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["lZE5f5ns3Ttq10zNRDn"]

        return true;
    }
}
