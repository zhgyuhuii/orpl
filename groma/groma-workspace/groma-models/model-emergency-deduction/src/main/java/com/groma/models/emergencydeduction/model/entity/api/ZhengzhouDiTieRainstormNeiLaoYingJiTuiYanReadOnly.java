package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取郑州地铁暴雨内涝应急推演，编译期禁止误调写 Setter
 */
public interface ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanReadOnly {
    String getInstanceId();

    /**
     * 郑州地铁5号线三站两区间
     */
    DiTieNeiLaoYingJiTuiYanXiTongEntity getZhengzhouDiTie5LineThreeStationTwoSection();
}
