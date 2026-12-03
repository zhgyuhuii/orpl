package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：事件；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "DjVavK9aSh7j1B44r8S",
        zhName = "事件",
        kind = "TYPE_API"
)
public interface IShiJianEntity extends ShiJianReadOnly {
    /**
     * 写入时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTime(long value, GromaWorldContext ctx);

    /**
     * 写入事件内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianContent(String value, GromaWorldContext ctx);

    /**
     * 写入事件级别并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianJiBie(Object value, GromaWorldContext ctx);

    /**
     * 写入事件图片并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianTuPian(String value, GromaWorldContext ctx);

    /**
     * 写入事件链接并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianLianJie(String value, GromaWorldContext ctx);
}
