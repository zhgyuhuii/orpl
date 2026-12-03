package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import java.lang.String;
import java.util.List;

/**
 * 对象类型可变契约（方圆对象类型原名：场景1；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "f7b78c9d420c4e6e8bd6d9341cce68d6",
        zhName = "场景1",
        kind = "TYPE_API"
)
public interface IScene1Entity extends Scene1ReadOnly {
    /**
     * 写入作业并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setZuoYe(ZuoYeEntity value, GromaWorldContext ctx);

    /**
     * 写入学生补充并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setXueShengBuChong(String value, GromaWorldContext ctx);

    /**
     * 写入分析过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAnalyzeProcedure(String value, GromaWorldContext ctx);

    /**
     * 写入已提交作业集合并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAlreadyTiJiaoZuoYeSet(List<ZuoYeEntity> value, GromaWorldContext ctx);

    /**
     * 写入本次批改作业并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setThisTimePiGaiZuoYe(ZuoYeEntity value, GromaWorldContext ctx);

    /**
     * 写入学生补充2并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setXueShengBuChong2(String value, GromaWorldContext ctx);

    /**
     * 写入分析过程2并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAnalyzeProcedure2(String value, GromaWorldContext ctx);

    /**
     * 写入学生补充3并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setXueShengBuChong3(String value, GromaWorldContext ctx);

    /**
     * 写入分析过程3并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAnalyzeProcedure3(String value, GromaWorldContext ctx);
}
