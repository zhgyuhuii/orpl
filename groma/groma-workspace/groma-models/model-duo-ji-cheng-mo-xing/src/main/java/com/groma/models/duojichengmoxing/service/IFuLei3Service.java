package com.groma.models.duojichengmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.FuLei3Entity;

/**
 * 父类3 业务过程服务接口
 */
public interface IFuLei3Service {
    /**
     * 过程「父类3过程」
     */
    boolean fuLei3Procedure(GromaWorldContext ctx, FuLei3Entity self);
}
