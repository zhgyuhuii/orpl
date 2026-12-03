package com.groma.models.duojichengmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.FuLei2Entity;

/**
 * 父类2 业务过程服务接口
 */
public interface IFuLei2Service {
    /**
     * 过程「过程」
     */
    boolean procedure(GromaWorldContext ctx, FuLei2Entity self);
}
