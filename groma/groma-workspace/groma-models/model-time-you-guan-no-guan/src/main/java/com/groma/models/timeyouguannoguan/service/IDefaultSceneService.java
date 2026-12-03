package com.groma.models.timeyouguannoguan.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.timeyouguannoguan.model.entity.DefaultSceneEntity;

/**
 * 默认场景 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IDefaultSceneService {
    /**
     * 默认场景（方圆过程原名：时间有关过程）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask timeYouGuanProcedure(GromaWorldContext ctx, DefaultSceneEntity self);

    /**
     * 默认场景（方圆过程原名：算子过程）—— 瞬时算子：同步执行完毕
     */
    boolean suanZiProcedure(GromaWorldContext ctx, DefaultSceneEntity self);
}
