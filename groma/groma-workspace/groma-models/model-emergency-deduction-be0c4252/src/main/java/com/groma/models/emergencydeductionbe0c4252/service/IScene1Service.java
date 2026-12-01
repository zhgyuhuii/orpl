package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.Scene1Entity;

/**
 * 场景1 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IScene1Service {
    /**
     * 场景1（方圆过程原名：过程成员1）—— 瞬时算子：同步执行完毕
     */
    boolean procedureMember1(GromaWorldContext ctx, Scene1Entity self);
}
