package com.groma.models.computeqiaigoujianmoxing.model.entity.api;

import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeRainfallEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取计算器综合测试，编译期禁止误调写 Setter
 */
public interface ComputeQiZongHeCeShiReadOnly {
    String getInstanceId();

    /**
     * 计算器实例
     */
    ComputeEntity getComputeQiShiLi();

    /**
     * 测试变量
     */
    ComputeRainfallEntity getCeShiBianLiang();
}
