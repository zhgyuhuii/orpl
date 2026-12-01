package com.groma.models.infohubv1ffda3779.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import java.lang.String;

/**
 * 智能问答报告 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IZhiNengWenDaBaoGaoService {
    /**
     * 智能问答报告（方圆过程原名：问答过程）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask wenDaProcedure(GromaWorldContext ctx, ZhiNengWenDaBaoGaoEntity self,
            SessionRecordManagerEntity sessionRecordManager1, String huiHuaId, String yongHuWenTi,
            String tiShiCi, String siKaoProcedure, String wenDaResult);
}
