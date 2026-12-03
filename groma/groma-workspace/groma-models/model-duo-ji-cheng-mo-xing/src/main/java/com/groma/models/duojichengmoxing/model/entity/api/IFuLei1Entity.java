package com.groma.models.duojichengmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：父类1；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "5OCcqxPlAu6W2xO7MuK",
        zhName = "父类1",
        kind = "TYPE_API"
)
public interface IFuLei1Entity extends FuLei1ReadOnly {
    /**
     * 写入成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMember(String value, GromaWorldContext ctx);
}
