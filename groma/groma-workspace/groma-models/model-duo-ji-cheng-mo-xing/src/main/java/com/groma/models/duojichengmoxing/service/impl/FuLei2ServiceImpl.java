package com.groma.models.duojichengmoxing.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.FuLei2Entity;
import com.groma.models.duojichengmoxing.service.IFuLei2Service;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 父类2 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class FuLei2ServiceImpl implements IFuLei2Service {
    @Override
    public boolean procedure(GromaWorldContext ctx, FuLei2Entity self) {
        // @GromaUserCode-START ["cfNcZ8Qy7rR7hWvjHyp"]
        // 过程「过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["cfNcZ8Qy7rR7hWvjHyp"]

        return true;
    }
}
