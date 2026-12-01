package com.groma.models.infohubv1ffda3779.model.entity.api;

import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取结果信息清单，编译期禁止误调写 Setter
 */
public interface ResultInfoQingDanReadOnly {
    String getInstanceId();

    /**
     * 结果信息
     */
    ResultInfoEntity getResultInfo();

    /**
     * 结束原因
     */
    String getEndOriginalYin();
}
