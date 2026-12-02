package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：展示作战计划）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "9980b64197834cdc9df48233c2d08d7c#bo",
        zhName = "展示作战计划运行帧",
        kind = "RUNTIME_BO"
)
public final class ZhanShiCombatPlanRuntimeBO {
    /**
     * 局部量（方圆原名：指定作战计划）
     */
    private CombatPlanEntity zhiDingCombatPlan = null;

    /**
     * 节点输出：按标识取元素
     */
    private CombatPlanEntity out1;

    /**
     * 局部量：指定作战计划
     */
    public CombatPlanEntity getZhiDingCombatPlan() {
        return this.zhiDingCombatPlan;
    }

    public void setZhiDingCombatPlan(CombatPlanEntity value) {
        this.zhiDingCombatPlan = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public CombatPlanEntity getOut1() {
        return this.out1;
    }

    public void setOut1(CombatPlanEntity value) {
        this.out1 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("zhiDingCombatPlan", GromaValues.encode(this.zhiDingCombatPlan));
        state.put("out1", GromaValues.encode(this.out1));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.zhiDingCombatPlan = (CombatPlanEntity) GromaValues.decode(state.get("zhiDingCombatPlan"), ctx);
        this.out1 = (CombatPlanEntity) GromaValues.decode(state.get("out1"), ctx);
    }
}
