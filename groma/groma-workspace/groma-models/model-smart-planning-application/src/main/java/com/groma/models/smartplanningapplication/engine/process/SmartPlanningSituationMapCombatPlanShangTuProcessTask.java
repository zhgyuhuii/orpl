package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Map;

/**
 * 瞬时过程状态机：作战计划上图（方圆过程原名：作战计划上图；宿主对象：智能筹划态势地图）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "53ec3166e3364456ae0d829e17171745",
        zhName = "作战计划上图",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningSituationMapCombatPlanShangTuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划态势地图）
     */
    private final SmartPlanningSituationMapEntity self;

    public SmartPlanningSituationMapCombatPlanShangTuProcessTask(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self) {
        super(ctx, self, "dv:designView_f3cea3408673443a82ccb55a198dc375", "作战计划上图", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 作战计划上图");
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
                fireLineProbe("ef8338bba6254d5d876cf2dccd4658b4");
                // 调用瞬时子过程：移除图层和对象 图层 = 图层; 主题 = 主题;
                if (!spawnOrRun(0, new GisDiTuServiceYiChuTuCengHeObjectProcessTask(ctx, self.getChouHuaDiTu(), "航线", "chouhua"))) return false;
            }
            case 1 -> {
                fireLineProbe("8a2ef6a2408c43ec854bbe017d14467c");
                // 调用瞬时子过程：多对象上图 地图展示对象 = 本对象.航线点;
                if (!spawnOrRun(1, new GisDiTuServiceDuoObjectShangTuProcessTask(ctx, self.getChouHuaDiTu(), new ArrayList<>(self.getHangXianDian())))) return false;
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
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
    }
}
