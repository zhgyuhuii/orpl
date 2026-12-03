package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaYuStationEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallYuAreaEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuStationEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：三站两区间积水与列车运行；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "d1bcde361aa04509be8878d5de798984",
        zhName = "三站两区间积水与列车运行",
        kind = "TYPE_API"
)
public interface IThreeStationTwoSectionWaterloggingYuTrainRunningEntity extends ThreeStationTwoSectionWaterloggingYuTrainRunningReadOnly {
    /**
     * 写入金水区降雨并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setJinshuiRainfall(RainfallYuAreaEntity value, GromaWorldContext ctx);

    /**
     * 写入金水区海滩寺站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setJinshuiHaitansiZhan(AreaYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入海滩寺站与海沙区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setHaitansiZhanYuHaiShaSection(SectionYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入金水区沙口路站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setJinshuiShakouluZhan(AreaYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入金水区月季公园站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setJinshuiYueJiGongYuanZhan(AreaYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入沙口路站与海沙区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShakouluZhanYuHaiShaSection(SectionYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入沙口路站与沙月区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShakouluZhanYuShaYueSection(SectionYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入月季公园站与沙月区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setYueJiGongYuanZhanYuShaYueSection(SectionYuStationEntity value, GromaWorldContext ctx);

    /**
     * 写入线路与列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setLineWithTrain(LineWithTrainEntity value, GromaWorldContext ctx);

    /**
     * 写入水泵调运安排并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShuiBengDiaoYunAnPai(ShuiBengDiaoYunAnPaiEntity value, GromaWorldContext ctx);

    /**
     * 写入事件播报并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShiJianBoBao(ShiJianQiangEntity value, GromaWorldContext ctx);
}
