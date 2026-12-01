package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import java.lang.Object;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取事件，编译期禁止误调写 Setter
 */
public interface ShiJianReadOnly {
    String getInstanceId();

    /**
     * 时间
     */
    long getTime();

    /**
     * 事件内容
     */
    String getShiJianContent();

    /**
     * 事件级别
     */
    Object getShiJianJiBie();

    /**
     * 事件图片
     */
    String getShiJianTuPian();

    /**
     * 事件链接
     */
    String getShiJianLianJie();
}
