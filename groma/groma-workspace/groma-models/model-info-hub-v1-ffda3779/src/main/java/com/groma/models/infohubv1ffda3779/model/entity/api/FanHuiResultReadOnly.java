package com.groma.models.infohubv1ffda3779.model.entity.api;

import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取返回结果，编译期禁止误调写 Setter
 */
public interface FanHuiResultReadOnly {
    String getInstanceId();

    /**
     * 结果信息清单
     */
    List<ResultInfoQingDanEntity> getResultInfoQingDan();

    /**
     * 批次号
     */
    long getBatchNo();
}
