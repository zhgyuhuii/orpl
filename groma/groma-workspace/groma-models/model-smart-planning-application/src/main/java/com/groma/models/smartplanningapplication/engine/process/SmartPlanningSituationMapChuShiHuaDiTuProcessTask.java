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
 * 瞬时过程状态机：初始化地图（方圆过程原名：初始化地图；宿主对象：智能筹划态势地图）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "f1126840f313409f97e57c85cf3ea5ba",
        zhName = "初始化地图",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningSituationMapChuShiHuaDiTuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划态势地图）
     */
    private final SmartPlanningSituationMapEntity self;

    public SmartPlanningSituationMapChuShiHuaDiTuProcessTask(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self) {
        super(ctx, self, "dv:designView_bf75a7f6b5cd44458e48783b2f41de66", "初始化地图", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 初始化地图");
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
                fireLineProbe("7dca48186754447c884679f61115f498");
                // 调用瞬时子过程：清空场景 主题 = 地图主题;
                if (!spawnOrRun(0, new GisDiTuServiceQingKongSceneProcessTask(ctx, self.getChouHuaDiTu(), "chouhua"))) return false;
            }
            case 1 -> {
                fireLineProbe("f28b9668446646219d5631dc9f8fd81e");
                // 调用瞬时子过程：多对象上图 地图展示对象 = 本对象.态势设施单元;
                if (!spawnOrRun(1, new GisDiTuServiceDuoObjectShangTuProcessTask(ctx, self.getChouHuaDiTu(), new ArrayList<>(self.getTaiShiSheShiDanYuan())))) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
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
