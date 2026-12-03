package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.enums.ShuiBengDiaoYunStateEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：移动水泵；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "b2895f11e30541b7a0d47bdeaac90403",
        zhName = "移动水泵",
        kind = "TYPE_API"
)
public interface IYiDongShuiBengEntity extends YiDongShuiBengReadOnly {
    /**
     * 写入运行状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRunningState(ShuiBengRunningStateEnum value, GromaWorldContext ctx);

    /**
     * 写入调运状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSuspensionState(ShuiBengDiaoYunStateEnum value, GromaWorldContext ctx);

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setName(String value, GromaWorldContext ctx);

    /**
     * 写入额定排水能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDetermineDrain(double value, GromaWorldContext ctx);
}
