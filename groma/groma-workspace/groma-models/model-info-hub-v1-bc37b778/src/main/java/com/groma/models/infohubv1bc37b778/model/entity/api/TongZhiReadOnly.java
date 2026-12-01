package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取通知，编译期禁止误调写 Setter
 */
public interface TongZhiReadOnly {
    String getInstanceId();

    /**
     * 通知ID
     */
    String getTongZhiId();

    /**
     * 接收人
     */
    String getJieShouRen();

    /**
     * 关联对象
     */
    String getRelationObject();

    /**
     * 内容
     */
    String getContent();

    /**
     * 发送时间
     */
    long getFaSongTime();
}
