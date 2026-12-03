package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取作业任务，编译期禁止误调写 Setter
 */
public interface ZuoYeTaskReadOnly {
    String getInstanceId();

    /**
     * 题面
     */
    String getTiMian();

    /**
     * 初始态势
     */
    String getChuShiTaiShi();

    /**
     * 作业要求
     */
    String getZuoYeYaoQiu();

    /**
     * 导调
     */
    String getDaoDiao();

    /**
     * 报告模板
     */
    String getBaoGaoMoBan();
}
