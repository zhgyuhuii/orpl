package com.groma.models.timeyouguannoguan.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.timeyouguannoguan.model.entity.DefaultSceneEntity;

/**
 * 默认场景 业务过程服务接口
 */
public interface IDefaultSceneService {
    /**
     * 过程「时间有关过程」
     */
    GromaProcessTask timeYouGuanProcedure(GromaWorldContext ctx, DefaultSceneEntity self);

    /**
     * 过程「算子过程」
     */
    boolean suanZiProcedure(GromaWorldContext ctx, DefaultSceneEntity self);
}
