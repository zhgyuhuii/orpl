package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ArriveZhanDianRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：到达站点（方圆过程原名：到达站点；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "3ed48efb20304acf861ea69ac4df472f",
        zhName = "到达站点",
        kind = "PROCESS_TASK"
)
public final class TrainArriveZhanDianProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：当前行驶关系
     */
    private SectionYuTrainEntity currentRunGuanXi;

    /**
     * 输出形参：当前停靠关系
     */
    private StationYuTrainEntity currentDockingGuanXi;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ArriveZhanDianRuntimeBO frame = new ArriveZhanDianRuntimeBO();

    public TrainArriveZhanDianProcessTask(GromaWorldContext ctx, TrainEntity self,
            SectionYuTrainEntity currentRunGuanXi, StationYuTrainEntity currentDockingGuanXi) {
        super(ctx, self, "dv:designView_8fb4f5d581f048299e16111bb3a905c3", "到达站点", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 到达站点");
        this.self = self;
        this.currentRunGuanXi = currentRunGuanXi;
        this.currentDockingGuanXi = currentDockingGuanXi;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_8fb4f5d581f048299e16111bb3a905c3", "3ed48efb20304acf861ea69ac4df472f", "到达站点", "Train", "列车", "瞬时算子", false, "");
    }

    private void setCurrentRunGuanXi(SectionYuTrainEntity value) {
        this.currentRunGuanXi = value;
    }

    /**
     * 非空输入形参：当前行驶关系
     */
    public SectionYuTrainEntity getCurrentRunGuanXi() {
        return this.currentRunGuanXi;
    }

    private void setCurrentDockingGuanXi(StationYuTrainEntity value) {
        this.currentDockingGuanXi = value;
    }

    /**
     * 输出形参：当前停靠关系
     */
    public StationYuTrainEntity getCurrentDockingGuanXi() {
        return this.currentDockingGuanXi;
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
                fireLineProbe("908702cb53aa4486a39c71fccf84dde9");
                // 调用瞬时子过程：生成停靠关联
                if (!spawnOrRun(0, new TrainGenerateDockingRelationProcessTask(ctx, self))) return false;
            }
            case 1 -> {
                fireLineProbe("a1e5d0130ef448a7a3d700c7855983c9");
                // 指向（assignment.assignRef） a = 当前行驶关系.目标车站; 写出: b → 临时停靠关联.车站;
                StationEntity v0 = this.currentRunGuanXi.getTargetStation();
                StationEntity r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("88670db85e3d45fa9232cec31f3342cc");
                // 指向（assignment.assignRef） a = 当前行驶关系.列车; 写出: b → 临时停靠关联.列车;
                TrainEntity v0 = this.currentRunGuanXi.getTrain();
                TrainEntity r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("343647651f7448fc85a18a3dd290cb0d");
                // 指向（assignment.assignRef） a = 临时停靠关联; 写出: b → 当前停靠关系;
                StationYuTrainEntity v0 = frame.getTempDockingRelation();
                StationYuTrainEntity r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("0cd5f0a7063640fdb48878063e05ad25");
                // 调用瞬时子过程：整理到达车站播报内容 车站名 = 当前停靠关系.车站.名称;
                frame.setChild4(new TrainZhengLiArriveStationBoBaoContentProcessTask(ctx, self, this.currentDockingGuanXi.getStation().getName(), ""));
                if (!spawnOrRun(4, frame.getChild4())) return false;
            }
            case 5 -> {
                fireLineProbe("e76956e2a95c498092ad48773e79271f");
                // 调用瞬时子过程：关键事件记录 事件级别 = 关键; 事件内容 = 整理到达车站播报内容.播报内容;
                if (!spawnOrRun(5, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild4().getBoBaoContent(), frame.getGuanKey()))) return false;
            }
            case 6 -> {
                fireLineProbe("900a45f4c4144f668b1fa490f8a80512");
                // 调用瞬时子过程：进站
                if (!spawnOrRun(6, new TrainEnterStationProcessTask(ctx, self))) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 生成：临时停靠关联
                frame.setTempDockingRelation(ctx.spawn(new StationYuTrainEntity(ctx.nextInstanceId("StationYuTrain"))));
                activate(1);
            }
            case 1 -> {
                frame.getTempDockingRelation().setStation(frame.getOut1(), ctx);
                activate(2);
            }
            case 2 -> {
                frame.getTempDockingRelation().setTrain(frame.getOut2(), ctx);
                activate(3);
            }
            case 3 -> {
                this.currentDockingGuanXi = frame.getOut3();
                activate(4);
            }
            case 4 -> {
                activate(5);
            }
            case 5 -> {
                activate(6);
            }
            case 6 -> {
                // 消耗：当前行驶关系
                SectionYuTrainEntity victim = this.currentRunGuanXi;
                if (victim != null && victim.isAlive()) {
                    victim.markConsumed(ctx);
                }
                this.currentRunGuanXi = null;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.currentRunGuanXi == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("currentRunGuanXi", GromaValues.encode(this.currentRunGuanXi));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.currentRunGuanXi = (SectionYuTrainEntity) GromaValues.decode(slots.get("currentRunGuanXi"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 4) {
            frame.setChild4((TrainZhengLiArriveStationBoBaoContentProcessTask) child);
        }
    }
}
