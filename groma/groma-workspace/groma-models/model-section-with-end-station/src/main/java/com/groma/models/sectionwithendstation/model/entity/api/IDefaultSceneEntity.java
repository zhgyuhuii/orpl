package com.groma.models.sectionwithendstation.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：默认场景；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "JERevRDeQAIXE5xb41k",
        zhName = "默认场景",
        kind = "TYPE_API"
)
public interface IDefaultSceneEntity extends DefaultSceneReadOnly {
    /**
     * 写入文本1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setText1(String value, GromaWorldContext ctx);
}
