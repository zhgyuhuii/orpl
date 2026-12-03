package com.groma.models.duojichengmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.FuLei1Entity;

/**
 * 父类1 业务过程服务接口
 */
public interface IFuLei1Service {
    /**
     * 过程「过程」
     */
    boolean procedure(GromaWorldContext ctx, FuLei1Entity self);
}
