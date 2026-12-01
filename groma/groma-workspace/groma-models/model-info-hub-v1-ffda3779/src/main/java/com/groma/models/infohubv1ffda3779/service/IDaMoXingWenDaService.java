package com.groma.models.infohubv1ffda3779.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.DaMoXingWenDaEntity;
import java.lang.String;

/**
 * 大模型问答 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IDaMoXingWenDaService {
    /**
     * 大模型问答（方圆过程原名：执行回答）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask executeHuiDa(GromaWorldContext ctx, DaMoXingWenDaEntity self, String moXing,
            String daAn, String wenTi);
}
