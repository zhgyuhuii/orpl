package com.groma.models.duojichengmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：父类3；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "xBRkF1VRdb44rODzYD8",
        zhName = "父类3",
        kind = "TYPE_API"
)
public interface IFuLei3Entity extends FuLei3ReadOnly {
    /**
     * 写入父类3成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFuLei3Member(String value, GromaWorldContext ctx);
}
