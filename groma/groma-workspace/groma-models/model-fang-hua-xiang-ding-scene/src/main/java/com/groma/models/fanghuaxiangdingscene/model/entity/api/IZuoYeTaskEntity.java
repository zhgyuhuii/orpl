package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：作业任务；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "fdd63dbd19784a1ba463960156ad84b3",
        zhName = "作业任务",
        kind = "TYPE_API"
)
public interface IZuoYeTaskEntity extends ZuoYeTaskReadOnly {
    /**
     * 写入题面并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTiMian(String value, GromaWorldContext ctx);

    /**
     * 写入初始态势并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setChuShiTaiShi(String value, GromaWorldContext ctx);

    /**
     * 写入作业要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setZuoYeYaoQiu(String value, GromaWorldContext ctx);

    /**
     * 写入导调并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDaoDiao(String value, GromaWorldContext ctx);

    /**
     * 写入报告模板并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setBaoGaoMoBan(String value, GromaWorldContext ctx);
}
