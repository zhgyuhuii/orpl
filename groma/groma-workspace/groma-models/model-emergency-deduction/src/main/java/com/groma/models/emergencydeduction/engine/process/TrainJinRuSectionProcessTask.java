package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.JinRuSectionRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationYuTrainReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：进入区间（方圆过程原名：进入区间；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "b5ba1c22ab084b48878a54ca62aa96f4",
        zhName = "进入区间",
        kind = "PROCESS_TASK"
)
public final class TrainJinRuSectionProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：当前停靠关系
     */
    private StationYuTrainReadOnly currentDockingGuanXi;

    /**
     * 输出形参：当前行驶关系
     */
    private SectionYuTrainEntity currentRunGuanXi;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final JinRuSectionRuntimeBO frame = new JinRuSectionRuntimeBO();

    public TrainJinRuSectionProcessTask(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly currentDockingGuanXi, SectionYuTrainEntity currentRunGuanXi) {
        super(ctx, self, "dv:designView_93b5c2afe97f4f76a72e6b7ea320098f", "进入区间", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 进入区间");
        this.self = self;
        this.currentDockingGuanXi = currentDockingGuanXi;
        this.currentRunGuanXi = currentRunGuanXi;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_93b5c2afe97f4f76a72e6b7ea320098f", "b5ba1c22ab084b48878a54ca62aa96f4", "进入区间", "Train", "列车", "瞬时算子", false, "");
    }

    private void setCurrentDockingGuanXi(StationYuTrainReadOnly value) {
        this.currentDockingGuanXi = value;
    }

    /**
     * 非空输入形参：当前停靠关系
     */
    public StationYuTrainReadOnly getCurrentDockingGuanXi() {
        return this.currentDockingGuanXi;
    }

    private void setCurrentRunGuanXi(SectionYuTrainEntity value) {
        this.currentRunGuanXi = value;
    }

    /**
     * 输出形参：当前行驶关系
     */
    public SectionYuTrainEntity getCurrentRunGuanXi() {
        return this.currentRunGuanXi;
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
                fireLineProbe("b3fa7e209a3848faa52fc947b4cdf8e5");
                // 调用瞬时子过程：确定下一站 当前停靠关系 = 当前停靠关系;
                frame.setChild0(new TrainQueDingXiaYiZhanProcessTask(ctx, self, this.currentDockingGuanXi, null));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            case 1 -> {
                fireLineProbe("04581a1712114fddb59fe8457affee89");
                // 调用瞬时子过程：确定行驶区间 出发车站 = 当前停靠关系.车站; 目标车站 = 目标车站;
                frame.setChild1(new TrainQueDingRunSectionProcessTask(ctx, self, this.currentDockingGuanXi.getStation(), null, frame.getTargetStation()));
                if (!spawnOrRun(1, frame.getChild1())) return false;
            }
            case 2 -> {
                fireLineProbe("a1f4be58764740a78de72cfbed22da83");
                // 调用瞬时子过程：生成关联
                if (!spawnOrRun(2, new TrainGenerateRelationProcessTask(ctx, self))) return false;
            }
            case 3 -> {
                fireLineProbe("af5af73dfabf4441b88a0650680136a4");
                // 指向（assignment.assignRef） a = 当前停靠关系.车站; 写出: b → 临时行驶关联.出发车站;
                StationEntity v0 = this.currentDockingGuanXi.getStation();
                StationEntity r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("d85bcd6727144bacb9d0dee4f3c42ab2");
                // 指向（assignment.assignRef） a = 目标车站; 写出: b → 临时行驶关联.目标车站;
                StationEntity v0 = frame.getTargetStation();
                StationEntity r = v0;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("132c981fcbf540ddb1de45b987b9efda");
                // 指向（assignment.assignRef） a = 本对象; 写出: b → 临时行驶关联.列车;
                TrainEntity v0 = self;
                TrainEntity r = v0;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("dfae0d1e121a44f89a95944d101c19df");
                // 指向（assignment.assignRef） a = 本次行驶区间; 写出: b → 临时行驶关联.地铁区间;
                MetroSectionEntity v0 = frame.getThisTimeRunSection();
                MetroSectionEntity r = v0;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("5eaae581e6844760b60f933ca49ffeb8");
                // 指向（assignment.assignRef） a = 临时行驶关联; 写出: b → 当前行驶关系;
                SectionYuTrainEntity v0 = frame.getTempRunRelation();
                SectionYuTrainEntity r = v0;
                frame.setOut7(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 回写：目标车站 ← 确定下一站.目标车站
                frame.setTargetStation(frame.getChild0().getTargetStation());
                activate(1);
            }
            case 1 -> {
                // 回写：本次行驶区间 ← 确定行驶区间.行驶区间
                frame.setThisTimeRunSection(frame.getChild1().getRunSection());
                activate(2);
            }
            case 2 -> {
                // 生成：临时行驶关联
                frame.setTempRunRelation(ctx.spawn(new SectionYuTrainEntity(ctx.nextInstanceId("SectionYuTrain"))));
                activate(3);
            }
            case 3 -> {
                frame.getTempRunRelation().setDepartureStation(frame.getOut3(), ctx);
                activate(4);
            }
            case 4 -> {
                frame.getTempRunRelation().setTargetStation(frame.getOut4(), ctx);
                activate(5);
            }
            case 5 -> {
                frame.getTempRunRelation().setTrain(frame.getOut5(), ctx);
                activate(6);
            }
            case 6 -> {
                frame.getTempRunRelation().setMetroSection(frame.getOut6(), ctx);
                activate(7);
            }
            case 7 -> {
                this.currentRunGuanXi = frame.getOut7();
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.currentDockingGuanXi == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("currentDockingGuanXi", GromaValues.encode(this.currentDockingGuanXi));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.currentDockingGuanXi = (StationYuTrainReadOnly) GromaValues.decode(slots.get("currentDockingGuanXi"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((TrainQueDingXiaYiZhanProcessTask) child);
        }
        if (pc == 1) {
            frame.setChild1((TrainQueDingRunSectionProcessTask) child);
        }
    }
}
