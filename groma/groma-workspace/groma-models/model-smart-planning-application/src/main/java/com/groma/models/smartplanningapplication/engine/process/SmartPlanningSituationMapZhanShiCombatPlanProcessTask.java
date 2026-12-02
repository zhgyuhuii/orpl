package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.ZhanShiCombatPlanRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：展示作战计划（方圆过程原名：展示作战计划；宿主对象：智能筹划态势地图）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "9980b64197834cdc9df48233c2d08d7c",
        zhName = "展示作战计划",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningSituationMapZhanShiCombatPlanProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划态势地图）
     */
    private final SmartPlanningSituationMapEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ZhanShiCombatPlanRuntimeBO frame = new ZhanShiCombatPlanRuntimeBO();

    public SmartPlanningSituationMapZhanShiCombatPlanProcessTask(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self) {
        super(ctx, self, "dv:designView_25ccd121ed1c42a7a52713bd7b2444a6", "展示作战计划", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 展示作战计划");
        this.self = self;
    }

    @Override
    protected boolean hasFlow() {
        return true;
    }

    @Override
    protected int[] entryNodes() {
        return new int[] {0};
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("8b8b741a597c475fa3353940fd3b9f76");
                // 调用瞬时子过程：初始化作战计划
                if (!spawnOrRun(0, new SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask(ctx, self))) return false;
            }
            case 1 -> {
                fireLineProbe("0a3a4218399641d1a6a9805b000e2eff");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.指定作战计划标识; 写出: 元素 → 指定作战计划;
                long v0 = self.getZhiDingCombatPlanIdentifier();
                CombatPlanEntity r = (CombatPlanEntity) BuiltinTools.getByIndex(self.getCombatPlan(), v0);
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("9927e9e078be4b11bd5a0958be4b9b41");
                // 调用瞬时子过程：根据计划标识查询时刻 指定作战计划的计划标识 = 指定作战计划.计划标识;
                if (!spawnOrRun(2, new SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask(ctx, self, frame.getZhiDingCombatPlan().getPlannedIdentifier()))) return false;
            }
            case 3 -> {
                fireLineProbe("1c0917c1769141758ae08fcbc63693b8");
                // 调用瞬时子过程：根据计划标识查询航线 指定作战计划的计划标识 = 指定作战计划.计划标识;
                if (!spawnOrRun(3, new SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask(ctx, self, frame.getZhiDingCombatPlan().getPlannedIdentifier()))) return false;
            }
            case 4 -> {
                fireLineProbe("4546022c68714436ab6ceb6eff2773df");
                // 调用瞬时子过程：作战计划上图
                if (!spawnOrRun(4, new SmartPlanningSituationMapCombatPlanShangTuProcessTask(ctx, self))) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                activate(1);
            }
            case 1 -> {
                frame.setZhiDingCombatPlan(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                activate(3);
            }
            case 3 -> {
                activate(4);
            }
            case 4 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
