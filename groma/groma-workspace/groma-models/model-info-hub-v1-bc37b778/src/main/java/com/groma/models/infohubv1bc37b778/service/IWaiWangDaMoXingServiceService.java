package com.groma.models.infohubv1bc37b778.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1bc37b778.model.entity.WenTiListEntity;
import java.lang.String;
import java.util.List;

/**
 * 外网大模型服务 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IWaiWangDaMoXingServiceService {
    /**
     * 外网大模型服务（方圆过程原名：大模型问答）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask daMoXingWenDa(GromaWorldContext ctx, WaiWangDaMoXingServiceEntity self,
            String shiYongMoXing, long batchNo, String shiYongLiuFanHuiShuJu,
            List<WenTiListEntity> wenTiList, List<ResultInfoQingDanEntity> resultInfoQingDan);
}
