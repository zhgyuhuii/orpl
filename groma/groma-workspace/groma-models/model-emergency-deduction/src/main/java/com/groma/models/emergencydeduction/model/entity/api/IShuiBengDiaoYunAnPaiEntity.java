package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import java.util.List;

/**
 * 对象类型可变契约（方圆对象类型原名：水泵调运安排；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "480e35957e1c496d861845ea0d2d393c",
        zhName = "水泵调运安排",
        kind = "TYPE_API"
)
public interface IShuiBengDiaoYunAnPaiEntity extends ShuiBengDiaoYunAnPaiReadOnly {
    /**
     * 写入调运水泵并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDiaoYunShuiBeng(YiDongShuiBengEntity value, GromaWorldContext ctx);

    /**
     * 写入目标区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTargetSection(MetroSectionEntity value, GromaWorldContext ctx);

    /**
     * 写入目标车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTargetStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入水泵部署车站关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShuiBengBuShuStationRelation(StationYuYiDongShuiBengEntity value,
            GromaWorldContext ctx);

    /**
     * 写入水泵部署区间关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setShuiBengBuShuSectionRelation(SectionYuYiDongShuiBengEntity value,
            GromaWorldContext ctx);

    /**
     * 写入车站标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationIdentifier(long value, GromaWorldContext ctx);

    /**
     * 写入区间标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSectionIdentifier(long value, GromaWorldContext ctx);

    /**
     * 写入全部车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAllStation(List<StationEntity> value, GromaWorldContext ctx);

    /**
     * 写入全部区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAllSection(List<MetroSectionEntity> value, GromaWorldContext ctx);
}
