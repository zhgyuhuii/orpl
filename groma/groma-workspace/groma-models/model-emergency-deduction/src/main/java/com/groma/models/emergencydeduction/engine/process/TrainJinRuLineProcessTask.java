package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.TrainJinRuLineRuntimeBO2;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.MetroLineReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationYuTrainReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.TrainReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：列车进入线路（方圆过程原名：列车进入线路；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "712d0d0c239a41e79b7b4ebbdf98f74a",
        zhName = "列车进入线路",
        kind = "PROCESS_TASK"
)
public final class TrainJinRuLineProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：列车
     */
    private TrainReadOnly train;

    /**
     * 非空输入形参：线路
     */
    private MetroLineReadOnly line;

    /**
     * 输出形参：运行关联
     */
    private LineWithTrainEntity runningRelation;

    /**
     * 非空输入形参：当前停靠关联
     */
    private StationYuTrainReadOnly currentParkedRelation;

    /**
     * 非空输入形参：进入线路里程
     */
    private double jinRuLineMileage;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final TrainJinRuLineRuntimeBO2 frame = new TrainJinRuLineRuntimeBO2();

    public TrainJinRuLineProcessTask(GromaWorldContext ctx, TrainReadOnly train,
            MetroLineReadOnly line, LineWithTrainEntity runningRelation,
            StationYuTrainReadOnly currentParkedRelation, double jinRuLineMileage) {
        super(ctx, null, "dv:designView_36a9d8cc84dc4a028c6af1291adb38d3", "列车进入线路", TIMING);
        this.train = train;
        this.line = line;
        this.runningRelation = runningRelation;
        this.currentParkedRelation = currentParkedRelation;
        this.jinRuLineMileage = jinRuLineMileage;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_36a9d8cc84dc4a028c6af1291adb38d3", "712d0d0c239a41e79b7b4ebbdf98f74a", "列车进入线路", "", "独立过程", "瞬时算子", false, "");
    }

    private void setTrain(TrainReadOnly value) {
        this.train = value;
    }

    /**
     * 非空输入形参：列车
     */
    public TrainReadOnly getTrain() {
        return this.train;
    }

    private void setLine(MetroLineReadOnly value) {
        this.line = value;
    }

    /**
     * 非空输入形参：线路
     */
    public MetroLineReadOnly getLine() {
        return this.line;
    }

    private void setRunningRelation(LineWithTrainEntity value) {
        this.runningRelation = value;
    }

    /**
     * 输出形参：运行关联
     */
    public LineWithTrainEntity getRunningRelation() {
        return this.runningRelation;
    }

    private void setCurrentParkedRelation(StationYuTrainReadOnly value) {
        this.currentParkedRelation = value;
    }

    /**
     * 非空输入形参：当前停靠关联
     */
    public StationYuTrainReadOnly getCurrentParkedRelation() {
        return this.currentParkedRelation;
    }

    private void setJinRuLineMileage(double value) {
        this.jinRuLineMileage = value;
    }

    /**
     * 非空输入形参：进入线路里程
     */
    public double getJinRuLineMileage() {
        return this.jinRuLineMileage;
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
                fireLineProbe("041782b74bbb4265b894ff574556ab6b");
                // 调用瞬时子过程：创建运行关联
                if (!spawnOrRun(0, new CreateRunningRelationProcessTask(ctx))) return false;
            }
            case 1 -> {
                fireLineProbe("0ce6b6c690d44050a118e0f1d4cca4e6");
                // 指向（assignment.assignRef） a = 线路; 写出: b → 运行关联.地铁线路;
                MetroLineReadOnly v0 = this.line;
                MetroLineReadOnly r = v0;
                frame.setOut1((MetroLineEntity) (r));
            }
            case 2 -> {
                fireLineProbe("35e6863af98a4a8e98a55386ad87c2bb");
                // 指向（assignment.assignRef） a = 列车; 写出: b → 运行关联.列车;
                TrainReadOnly v0 = this.train;
                TrainReadOnly r = v0;
                frame.setOut2((TrainEntity) (r));
            }
            case 3 -> {
                fireLineProbe("c75e446aabb14ae3b1c17a871d6f4fde");
                // 指向（assignment.assignRef） a = 当前停靠关联; 写出: b → 运行关联.当前停靠关联;
                StationYuTrainReadOnly v0 = this.currentParkedRelation;
                StationYuTrainReadOnly r = v0;
                frame.setOut3((StationYuTrainEntity) (r));
            }
            case 4 -> {
                fireLineProbe("60aced2173f74fe2a1954a15138fb6df");
                // 赋值（assignment.assign） a = 进入线路里程; 写出: b → 运行关联.当前线路里程;
                double v0 = this.jinRuLineMileage;
                double r = v0;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("d4e06a0bc4f64692aa59009069a26a4f");
                // 赋值（assignment.assign） a = 是否到达终点站; 写出: b → 运行关联.是否到达终点站;
                boolean v0 = false;
                boolean r = v0;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("648f9b467a634e8fb766488aa39d9ecd");
                // 指向（assignment.assignRef） a = 线路; 写出: b → 运行关联.列车.当前线路;
                MetroLineReadOnly v0 = this.line;
                MetroLineReadOnly r = v0;
                frame.setOut6((MetroLineEntity) (r));
            }
            case 7 -> {
                fireLineProbe("7c8ebcc4fd774c789ffe36d18b4a39a4");
                // 指向（assignment.assignRef） a = 运行关联; 写出: b → 运行关联;
                LineWithTrainEntity v0 = frame.getRunningRelation2();
                LineWithTrainEntity r = v0;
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
                // 生成：运行关联
                frame.setRunningRelation2(ctx.spawn(new LineWithTrainEntity(ctx.nextInstanceId("LineWithTrain"))));
                activate(1);
            }
            case 1 -> {
                frame.getRunningRelation2().setMetroLine(frame.getOut1(), ctx);
                activate(2);
            }
            case 2 -> {
                frame.getRunningRelation2().setTrain(frame.getOut2(), ctx);
                activate(3);
            }
            case 3 -> {
                frame.getRunningRelation2().setCurrentParkedRelation(frame.getOut3(), ctx);
                activate(4);
            }
            case 4 -> {
                frame.getRunningRelation2().setCurrentLineMileage(frame.getOut4(), ctx);
                activate(5);
            }
            case 5 -> {
                frame.getRunningRelation2().setArriveTerminalStation(frame.getOut5(), ctx);
                activate(6);
            }
            case 6 -> {
                frame.getRunningRelation2().getTrain().setCurrentLine(frame.getOut6(), ctx);
                activate(7);
            }
            case 7 -> {
                this.runningRelation = frame.getOut7();
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.train == null) return false;
        if (this.line == null) return false;
        if (this.currentParkedRelation == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("train", GromaValues.encode(this.train));
        slots.put("line", GromaValues.encode(this.line));
        slots.put("currentParkedRelation", GromaValues.encode(this.currentParkedRelation));
        slots.put("jinRuLineMileage", GromaValues.encode(this.jinRuLineMileage));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.train = (TrainReadOnly) GromaValues.decode(slots.get("train"), ctx);
        this.line = (MetroLineReadOnly) GromaValues.decode(slots.get("line"), ctx);
        this.currentParkedRelation = (StationYuTrainReadOnly) GromaValues.decode(slots.get("currentParkedRelation"), ctx);
        if (slots.get("jinRuLineMileage") != null) this.jinRuLineMileage = GromaValues.toDouble(slots.get("jinRuLineMileage"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
