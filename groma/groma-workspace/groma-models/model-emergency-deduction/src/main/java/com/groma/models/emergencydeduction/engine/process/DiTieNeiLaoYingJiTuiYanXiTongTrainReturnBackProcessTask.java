package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.TrainReturnBackRuntimeBO2;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：列车折返（方圆过程原名：列车折返；宿主对象：地铁内涝应急推演系统）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "fceae21af0534063b83853dd21192a34",
        zhName = "列车折返",
        kind = "PROCESS_TASK"
)
public final class DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：地铁内涝应急推演系统）
     */
    private final DiTieNeiLaoYingJiTuiYanXiTongEntity self;

    /**
     * 双向形参：当前运行关联
     */
    private LineWithTrainEntity currentRunningRelation;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final TrainReturnBackRuntimeBO2 frame = new TrainReturnBackRuntimeBO2();

    public DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self, LineWithTrainEntity currentRunningRelation) {
        super(ctx, self, "dv:designView_fc7bbb25288b4eba80ef2370cb060a1e", "列车折返", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 列车折返");
        this.self = self;
        this.currentRunningRelation = currentRunningRelation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_fc7bbb25288b4eba80ef2370cb060a1e", "fceae21af0534063b83853dd21192a34", "列车折返", "DiTieNeiLaoYingJiTuiYanXiTong", "地铁内涝应急推演系统", "瞬时算子", false, "");
    }

    private void setCurrentRunningRelation(LineWithTrainEntity value) {
        this.currentRunningRelation = value;
    }

    /**
     * 双向形参：当前运行关联
     */
    public LineWithTrainEntity getCurrentRunningRelation() {
        return this.currentRunningRelation;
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
    protected boolean isSlowToolNode(int pc) {
        return pc == 2;
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("ec0df7eb1b234b989be2e584bcb1bd12");
                // 调用瞬时子过程：整理到达终点站播报内容
                if (!spawnOrRun(0, new DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentProcessTask(ctx, self, "", "", "", ""))) return false;
            }
            case 1 -> {
                fireLineProbe("429d279eb0ad4968a276c4d796c9fd57");
                // 调用瞬时子过程：关键事件记录 事件级别 = 事件级别;
                if (!spawnOrRun(1, new GuanKeyShiJianRecordProcessTask(ctx, "", frame.getShiJianJiBie()))) return false;
            }
            case 2 -> {
                fireLineProbe("d9e1bd86d3c5490abac399c3f56a3fdc");
                // 是同一实例（compare.isSameObject）
                Object v0 = null;
                Object v1 = null;
                boolean r = v0 == v1;
            }
            case 3 -> {
                fireLineProbe("34037c843eb643abb748695ec98d59c9");
                // 调用瞬时子过程：列车进入线路
                if (!spawnOrRun(3, new TrainPassTimeProcessTask(ctx, null, null, null, null, 0.0D))) return false;
            }
            case 4 -> {
                fireLineProbe("bb66e768513a4c2c90d6d66db7cefc0b");
                // 指向（assignment.assignRef）
                Object v0 = null;
                Object r = v0;
            }
            case 5 -> {
                fireLineProbe("c132ada0e2ab4aacb12683a9dac98c27");
                // 调用瞬时子过程：关键事件记录
                if (!spawnOrRun(5, new GuanKeyShiJianRecordProcessTask(ctx, "", null))) return false;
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
            case 2 -> {
            }
            case 3 -> {
            }
            case 4 -> {
            }
            case 5 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.currentRunningRelation == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("currentRunningRelation", GromaValues.encode(this.currentRunningRelation));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.currentRunningRelation = (LineWithTrainEntity) GromaValues.decode(slots.get("currentRunningRelation"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
