package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取事件墙，编译期禁止误调写 Setter
 */
public interface ShiJianQiangReadOnly {
    String getInstanceId();

    /**
     * 事件列表
     */
    List<ShiJianEntity> getShiJianList();

    /**
     * 事件墙信息
     */
    String getShiJianQiangInfo();
}
