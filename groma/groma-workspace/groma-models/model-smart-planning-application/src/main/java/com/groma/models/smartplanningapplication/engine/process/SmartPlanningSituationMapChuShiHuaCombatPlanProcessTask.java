package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：初始化作战计划（方圆过程原名：初始化作战计划；宿主对象：智能筹划态势地图）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "c75fabb235f646dabd40b0161e54438f",
        zhName = "初始化作战计划",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划态势地图）
     */
    private final SmartPlanningSituationMapEntity self;

    public SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self) {
        super(ctx, self, "dv:designView_47ebdb7717294585af1ddde5d1f06a23", "初始化作战计划", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 初始化作战计划");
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
                fireLineProbe("08e5441f18e44a699a6b904b2e8aede7");
                // 清空（innerCollectionArray.clear）
                BuiltinTools.clearCollection(self.getZuoZhanTime());
            }
            case 1 -> {
                fireLineProbe("bbeb564f13ff4d70a5a4e95177177e6f");
                // 清空（innerCollectionArray.clear）
                BuiltinTools.clearCollection(self.getHangXianDian());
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
