package com.groma.models.computeqiaigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeRainfallEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：计算器综合测试；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "6ghDhaPWyvThzNYY1vI",
        zhName = "计算器综合测试",
        kind = "TYPE_API"
)
public interface IComputeQiZongHeCeShiEntity extends ComputeQiZongHeCeShiReadOnly {
    /**
     * 写入计算器实例并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setComputeQiShiLi(ComputeEntity value, GromaWorldContext ctx);

    /**
     * 写入测试变量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCeShiBianLiang(ComputeRainfallEntity value, GromaWorldContext ctx);
}
