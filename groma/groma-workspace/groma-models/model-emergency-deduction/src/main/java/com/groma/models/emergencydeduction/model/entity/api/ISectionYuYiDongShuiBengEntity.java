package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：区间与移动水泵；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "cabfc1c40cf24a5ba7ebd32cf52d07bb",
        zhName = "区间与移动水泵",
        kind = "TYPE_API"
)
public interface ISectionYuYiDongShuiBengEntity extends SectionYuYiDongShuiBengReadOnly {
    /**
     * 写入地铁区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroSection(MetroSectionEntity value, GromaWorldContext ctx);

    /**
     * 写入移动水泵并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setYiDongShuiBeng(YiDongShuiBengEntity value, GromaWorldContext ctx);
}
