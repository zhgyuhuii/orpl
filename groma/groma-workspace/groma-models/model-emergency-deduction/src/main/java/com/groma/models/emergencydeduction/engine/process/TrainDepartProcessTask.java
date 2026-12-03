package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DepartRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.enums.TrainStateEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：离站（方圆过程原名：离站；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "db07a139cb484550ae3f3f88d777d8ee",
        zhName = "离站",
        kind = "PROCESS_TASK"
)
public final class TrainDepartProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：当前停靠关联
     */
    private StationWithParkedTrainEntity currentParkedRelation;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DepartRuntimeBO frame = new DepartRuntimeBO();

    public TrainDepartProcessTask(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainEntity currentParkedRelation) {
        super(ctx, self, "dv:designView_e8e26cda1c2f4b209ab2652be10091b7", "离站", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 离站");
        this.self = self;
        this.currentParkedRelation = currentParkedRelation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_e8e26cda1c2f4b209ab2652be10091b7", "db07a139cb484550ae3f3f88d777d8ee", "离站", "Train", "列车", "瞬时算子", false, "");
    }

    private void setCurrentParkedRelation(StationWithParkedTrainEntity value) {
        this.currentParkedRelation = value;
    }

    /**
     * 非空输入形参：当前停靠关联
     */
    public StationWithParkedTrainEntity getCurrentParkedRelation() {
        return this.currentParkedRelation;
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
                fireLineProbe("2cc06c404a09441aa917b2f1a56305d1");
                // 赋值（assignment.assign） a = 仿真时间.时间日期; 写出: b → 当前停靠关联.实际离站时刻;
                long v0 = ctx.currentWorldTimeMs();
                long r = v0;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("0461f3769c9b47b794945d78f5c90279");
                // 赋值（assignment.assign） a = 本对象.行驶速度; 写出: b → 本对象.当前速度;
                double v0 = self.getTravelSpeed();
                double r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("f00b96ea41f64c9fab58634e37fb9688");
                // 调用瞬时子过程：整理离站播报内容 车站名 = 当前停靠关联.车站.名称;
                frame.setChild2(new TrainZhengLiDepartBoBaoContentProcessTask(ctx, self, this.currentParkedRelation.getStation().getName(), ""));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("eaa35e54d2754af0a520acece7f8ce9d");
                // 调用瞬时子过程：关键事件记录 事件级别 = 普通事件; 事件内容 = 整理离站播报内容.播报内容;
                if (!spawnOrRun(3, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild2().getBoBaoContent(), frame.getPuTongShiJian()))) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                this.currentParkedRelation.setActualDepartureTime(frame.getOut0(), ctx);
                activate(1);
            }
            case 1 -> {
                self.setCurrentSpeed(frame.getOut1(), ctx);
                // 输出转换：本对象.列车状态 → 行驶
                self.setTrainState(TrainStateEnum.RUN, ctx);
                activate(2);
            }
            case 2 -> {
                activate(3);
            }
            case 3 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.currentParkedRelation == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("currentParkedRelation", GromaValues.encode(this.currentParkedRelation));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.currentParkedRelation = (StationWithParkedTrainEntity) GromaValues.decode(slots.get("currentParkedRelation"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((TrainZhengLiDepartBoBaoContentProcessTask) child);
        }
    }
}
