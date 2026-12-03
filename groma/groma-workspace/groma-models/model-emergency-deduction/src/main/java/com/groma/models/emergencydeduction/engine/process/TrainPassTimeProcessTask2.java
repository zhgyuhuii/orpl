package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DetermineNextFlowRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：确定下一站（方圆过程原名：确定下一站；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "8dc2fb4c8ff847a593668e65a6d21a0a",
        zhName = "确定下一站",
        kind = "PROCESS_TASK"
)
public final class TrainPassTimeProcessTask2 extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：当前停靠关系
     */
    private StationWithParkedTrainReadOnly currentParkedRelation;

    /**
     * 输出形参：目标车站
     */
    private StationEntity targetStation;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DetermineNextFlowRuntimeBO frame = new DetermineNextFlowRuntimeBO();

    public TrainPassTimeProcessTask2(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainReadOnly currentParkedRelation, StationEntity targetStation) {
        super(ctx, self, "dv:designView_5ba52d31a62c4e58be7d57783e36ee7f", "确定下一站", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 确定下一站");
        this.self = self;
        this.currentParkedRelation = currentParkedRelation;
        this.targetStation = targetStation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_5ba52d31a62c4e58be7d57783e36ee7f", "8dc2fb4c8ff847a593668e65a6d21a0a", "确定下一站", "Train", "列车", "瞬时算子", false, "");
    }

    private void setCurrentParkedRelation(StationWithParkedTrainReadOnly value) {
        this.currentParkedRelation = value;
    }

    /**
     * 非空输入形参：当前停靠关系
     */
    public StationWithParkedTrainReadOnly getCurrentParkedRelation() {
        return this.currentParkedRelation;
    }

    private void setTargetStation(StationEntity value) {
        this.targetStation = value;
    }

    /**
     * 输出形参：目标车站
     */
    public StationEntity getTargetStation() {
        return this.targetStation;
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
        return pc == 2 || pc == 3;
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("a2e551c8a54a450c8c4b2a0823ad90d8");
                // 大于等于（compare.ge） a = 实例5号线途径车站.长度; b = 标识;
                double v0 = BuiltinTools.length((List<LineWithStationEntity>) ctx.namedCollection("4950dd12549b4fcd9c77e955bb9b5f82"));
                double v1 = frame.getIdentifier();
                boolean r = v0 >= v1;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("a0d5cbad92014685a47d14e46b45c581");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 标识; 写出: 元素 → 临时线路与车站;
                long v0 = frame.getIdentifier();
                LineWithStationEntity r = (LineWithStationEntity) BuiltinTools.getByIndex((List<LineWithStationEntity>) ctx.namedCollection("4950dd12549b4fcd9c77e955bb9b5f82"), v0);
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("2db3e8e5653143dfb95f040177ae8a56");
                // 是同一实例（compare.isSameObject） a = 本对象.当前线路; b = 临时线路与车站.地铁线路;
                MetroLineEntity v0 = self.getCurrentLine();
                MetroLineEntity v1 = frame.getTempLineWithStation().getMetroLine();
                boolean r = v0 == v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("9b153c1cbe2f4362ad90592b0390bc1b");
                // 是同一实例（compare.isSameObject） a = 当前停靠关系.车站; b = 临时线路与车站.车站;
                StationEntity v0 = this.currentParkedRelation.getStation();
                StationEntity v1 = frame.getTempLineWithStation().getStation();
                boolean r = v0 == v1;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("6556ebaa7b554efab846367a62ed5671");
                // 递增（automatic.inc） a = 标识; 写出: a → 标识;
                long v0 = frame.getIdentifier();
                frame.setIdentifier(v0 + 1L);
            }
            case 5 -> {
                fireLineProbe("05d795ed92d04397996f6122a19ce333");
                // 与（logic.logAnd） a = 是同一实例.c; b = 是同一实例.c;
                boolean v0 = frame.getOut2();
                boolean v1 = frame.getOut3();
                boolean r = v0 && v1;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("22e9ccbbeffe4680b5ac46a634e12db3");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 标识; 写出: 元素 → 临时线路与车站;
                long v0 = frame.getIdentifier();
                LineWithStationEntity r = (LineWithStationEntity) BuiltinTools.getByIndex((List<LineWithStationEntity>) ctx.namedCollection("4950dd12549b4fcd9c77e955bb9b5f82"), v0);
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("8edbc076b3544b3784181a179275a010");
                // 指向（assignment.assignRef） a = 临时线路与车站.车站; 写出: b → 目标车站;
                StationEntity v0 = frame.getTempLineWithStation().getStation();
                StationEntity r = v0;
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
                if (frame.getOut0()) {
                    activate(1);
                }
            }
            case 1 -> {
                frame.setTempLineWithStation(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                activate(3);
            }
            case 3 -> {
                activate(4);
            }
            case 4 -> {
                activate(5);
            }
            case 5 -> {
                if (!(frame.getOut5())) {
                    activate(0);
                }
                if (frame.getOut5()) {
                    activate(6);
                }
            }
            case 6 -> {
                frame.setTempLineWithStation(frame.getOut6());
                activate(7);
            }
            case 7 -> {
                this.targetStation = frame.getOut7();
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
        this.currentParkedRelation = (StationWithParkedTrainReadOnly) GromaValues.decode(slots.get("currentParkedRelation"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
