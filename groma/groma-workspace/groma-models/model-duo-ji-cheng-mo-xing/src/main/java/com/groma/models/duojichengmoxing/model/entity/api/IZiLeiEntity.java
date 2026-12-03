package com.groma.models.duojichengmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：子类；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "HcF2st0w4m9yfnKrTYG",
        zhName = "子类",
        kind = "TYPE_API"
)
public interface IZiLeiEntity extends ZiLeiReadOnly {
    /**
     * 写入成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMember(String value, GromaWorldContext ctx);

    /**
     * 写入父类3成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFuLei3Member(long value, GromaWorldContext ctx);
}
