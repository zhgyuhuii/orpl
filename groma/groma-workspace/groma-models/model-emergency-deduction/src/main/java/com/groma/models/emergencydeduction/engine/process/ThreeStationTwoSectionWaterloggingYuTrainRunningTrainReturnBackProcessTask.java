package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.TrainReturnBackRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：列车折返（方圆过程原名：列车折返；宿主对象：三站两区间积水与列车运行）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "7a33f666b2504f76af78878b07c5f1ba",
        zhName = "列车折返",
        kind = "PROCESS_TASK"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：三站两区间积水与列车运行）
     */
    private final ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self;

    /**
     * 双向形参：当前运行关联
     */
    private LineWithTrainEntity currentRunningRelation;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final TrainReturnBackRuntimeBO frame = new TrainReturnBackRuntimeBO();

    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity currentRunningRelation) {
        super(ctx, self, "dv:designView_604fee110de149528658fca26b9bc1be", "列车折返", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 列车折返");
        this.self = self;
        this.currentRunningRelation = currentRunningRelation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_604fee110de149528658fca26b9bc1be", "7a33f666b2504f76af78878b07c5f1ba", "列车折返", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, "");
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
        return pc == 3;
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("bb10eee799fd4b2da8db0677f1f3f025");
                // 调用瞬时子过程：整理到达终点站播报内容 列车名 = 当前运行关联.列车.名称; 线路名 = 当前运行关联.地铁线路.线路名称; 车站名 = 当前运行关联.当前停靠关联.车站.名称;
                frame.setChild0(new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask(ctx, self, this.currentRunningRelation.getTrain().getName(), this.currentRunningRelation.getMetroLine().getLineName(), "", this.currentRunningRelation.getCurrentParkedRelation().getStation().getName()));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            case 1 -> {
                fireLineProbe("b87d87a53ac44ed6859bdec4c4b32c54");
                // 调用瞬时子过程：关键事件记录 事件级别 = 普通; 事件内容 = 整理到达终点站播报内容.内容;
                if (!spawnOrRun(1, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild0().getContent(), frame.getPuTong()))) return false;
            }
            case 2 -> {
                fireLineProbe("b8ceeff7139c4c599b81c32ba87148e0");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 定值0befcd0f2bb649ef91c83cf17bdd8253; 写出: 元素 → 临时地铁线路;
                long v0 = 1L;
                MetroLineEntity r = (MetroLineEntity) BuiltinTools.getByIndex((List<MetroLineEntity>) ctx.namedCollection("45b813df91214064bfb77813450cba54"), v0);
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("35aad92f469a48fc98a2a183062642a9");
                // 是同一实例（compare.isSameObject） a = 当前运行关联.地铁线路; b = 临时地铁线路;
                MetroLineEntity v0 = this.currentRunningRelation.getMetroLine();
                MetroLineEntity v1 = frame.getTempMetroLine();
                boolean r = v0 == v1;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("a42080147fa44df9bc4b42910abed8fa");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 定值88d967d9434747668f8f948ad7cbdda9; 写出: 元素 → 临时地铁线路;
                long v0 = 2L;
                MetroLineEntity r = (MetroLineEntity) BuiltinTools.getByIndex((List<MetroLineEntity>) ctx.namedCollection("45b813df91214064bfb77813450cba54"), v0);
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("3570673425df4abd9a484d545f15464d");
                // 调用瞬时子过程：列车进入线路 当前停靠关联 = 当前运行关联.当前停靠关联; 线路 = 临时地铁线路; 进入线路里程 = 当前运行关联.当前线路里程; 列车 = 当前运行关联.列车;
                frame.setChild5(new TrainJinRuLineProcessTask(ctx, this.currentRunningRelation.getTrain(), frame.getTempMetroLine(), null, this.currentRunningRelation.getCurrentParkedRelation(), this.currentRunningRelation.getCurrentLineMileage()));
                if (!spawnOrRun(5, frame.getChild5())) return false;
            }
            case 6 -> {
                fireLineProbe("b97db232270c40568227eef29b92690b");
                // 指向（assignment.assignRef） a = 新运行关联; 写出: b → 当前运行关联;
                LineWithTrainEntity v0 = frame.getNewRunningRelation();
                LineWithTrainEntity r = v0;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("05dfe85341004d2fbe96b534f567a559");
                // 调用瞬时子过程：整理折返播报内容 列车名 = 当前运行关联.列车.名称; 线路名 = 当前运行关联.地铁线路.线路名称;
                frame.setChild7(new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask(ctx, self, this.currentRunningRelation.getTrain().getName(), this.currentRunningRelation.getMetroLine().getLineName(), ""));
                if (!spawnOrRun(7, frame.getChild7())) return false;
            }
            case 8 -> {
                fireLineProbe("49deffbe486c4d36a225f0f62ccead35");
                // 调用瞬时子过程：关键事件记录 事件级别 = 关键; 事件内容 = 整理折返播报内容.内容;
                if (!spawnOrRun(8, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild7().getContent(), frame.getGuanKey()))) return false;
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
                activate(2);
            }
            case 2 -> {
                frame.setTempMetroLine(frame.getOut2());
                activate(3);
            }
            case 3 -> {
                if (frame.getOut3()) {
                    activate(4);
                }
                if (!(frame.getOut3())) {
                    activate(5);
                }
            }
            case 4 -> {
                frame.setTempMetroLine(frame.getOut4());
                activate(5);
            }
            case 5 -> {
                // 回写：新运行关联 ← 列车进入线路.运行关联
                frame.setNewRunningRelation(frame.getChild5().getRunningRelation());
                // 消耗：当前运行关联
                LineWithTrainEntity victim = this.currentRunningRelation;
                if (victim != null && victim.isAlive()) {
                    victim.markConsumed(ctx);
                }
                this.currentRunningRelation = null;
                activate(6);
            }
            case 6 -> {
                this.currentRunningRelation = frame.getOut6();
                activate(7);
            }
            case 7 -> {
                activate(8);
            }
            case 8 -> {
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

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask) child);
        }
        if (pc == 5) {
            frame.setChild5((TrainJinRuLineProcessTask) child);
        }
        if (pc == 7) {
            frame.setChild7((ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask) child);
        }
    }
}
