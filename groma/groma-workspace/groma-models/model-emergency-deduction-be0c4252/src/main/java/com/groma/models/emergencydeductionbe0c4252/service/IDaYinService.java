package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import java.lang.String;

/**
 * 打印 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IDaYinService {
    /**
     * 打印（方圆过程原名：打印）—— 瞬时算子：同步执行完毕
     */
    boolean daYin(GromaWorldContext ctx, DaYinEntity self, String shuRuContent);
}
