package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取结果信息，编译期禁止误调写 Setter
 */
public interface ResultInfoReadOnly {
    String getInstanceId();

    /**
     * 回答内容
     */
    String getHuiDaContent();
}
