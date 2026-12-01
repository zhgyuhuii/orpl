package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengDiaoYunStateEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取移动水泵，编译期禁止误调写 Setter
 */
public interface YiDongShuiBengReadOnly {
    String getInstanceId();

    /**
     * 运行状态
     */
    ShuiBengRunningStateEnum getRunningState();

    /**
     * 调运状态
     */
    ShuiBengDiaoYunStateEnum getDiaoYunState();

    /**
     * 名称
     */
    String getName();

    /**
     * 额定排水能力
     */
    double getEDingDrainCapacity();
}
