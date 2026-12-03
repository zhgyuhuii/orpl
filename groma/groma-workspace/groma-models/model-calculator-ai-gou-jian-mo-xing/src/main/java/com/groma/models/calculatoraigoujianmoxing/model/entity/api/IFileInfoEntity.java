package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：文件信息；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "kBqMrvjfh8tkTrIKWEk",
        zhName = "文件信息",
        kind = "TYPE_API"
)
public interface IFileInfoEntity extends FileInfoReadOnly {
    /**
     * 写入大小并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSize(double value, GromaWorldContext ctx);

    /**
     * 写入类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setType(String value, GromaWorldContext ctx);

    /**
     * 写入创建时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCreateTime(long value, GromaWorldContext ctx);

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setName(String value, GromaWorldContext ctx);

    /**
     * 写入修改时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setModifyTime(long value, GromaWorldContext ctx);

    /**
     * 写入哈希值并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setHashValue(String value, GromaWorldContext ctx);
}
