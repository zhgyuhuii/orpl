package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import java.lang.String;
import java.util.List;

/**
 * 对象类型可变契约（方圆对象类型原名：事件墙；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "sCLEF7IEHAiLoO0gEq4",
        zhName = "事件墙",
        kind = "TYPE_API"
)
public interface IShiJianQiangEntity extends ShiJianQiangReadOnly {
    /**
     * 写入事件列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianList(List<ShiJianEntity> value, GromaWorldContext ctx);

    /**
     * 写入事件墙信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianQiangInfo(String value, GromaWorldContext ctx);
}
