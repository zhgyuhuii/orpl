package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取计算器综合测试，编译期禁止误调写 Setter
 */
public interface CalculatorZongHeCeShiReadOnly {
    String getInstanceId();

    /**
     * 计算器实例
     */
    CalculatorEntity getCalculatorShiLi();

    /**
     * 测试变量
     */
    YunSuanBianLiangEntity getCeShiBianLiang();
}
