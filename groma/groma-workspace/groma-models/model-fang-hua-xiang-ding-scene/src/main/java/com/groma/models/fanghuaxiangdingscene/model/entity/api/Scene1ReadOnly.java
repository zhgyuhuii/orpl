package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取场景1，编译期禁止误调写 Setter
 */
public interface Scene1ReadOnly {
    String getInstanceId();

    /**
     * 作业
     */
    ZuoYeEntity getZuoYe();

    /**
     * 学生补充
     */
    String getXueShengBuChong();

    /**
     * 分析过程
     */
    String getAnalyzeProcedure();

    /**
     * 已提交作业集合
     */
    List<ZuoYeEntity> getAlreadyTiJiaoZuoYeSet();

    /**
     * 本次批改作业
     */
    ZuoYeEntity getThisTimePiGaiZuoYe();

    /**
     * 学生补充2
     */
    String getXueShengBuChong2();

    /**
     * 分析过程2
     */
    String getAnalyzeProcedure2();

    /**
     * 学生补充3
     */
    String getXueShengBuChong3();

    /**
     * 分析过程3
     */
    String getAnalyzeProcedure3();
}
