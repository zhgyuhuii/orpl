package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.FaCheZhunBeiRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import com.groma.models.emergencydeduction.model.enums.ZhanDianJiaoSeEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：发车准备（方圆过程原名：发车准备；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "94b1a4603f0d42b3a4ac052c23574c08",
        zhName = "发车准备",
        kind = "PROCESS_TASK"
)
public final class TrainFaCheZhunBeiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 输出形参：是否到达终点站
     */
    private boolean arriveTerminalStation;

    /**
     * 非空输入形参：当前停靠关联
     */
    private StationWithParkedTrainReadOnly currentParkedRelation;

    /**
     * 输出形参：本次是否到达终点站
     */
    private boolean time;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final FaCheZhunBeiRuntimeBO frame = new FaCheZhunBeiRuntimeBO();

    public TrainFaCheZhunBeiProcessTask(GromaWorldContext ctx, TrainEntity self,
            boolean arriveTerminalStation, StationWithParkedTrainReadOnly currentParkedRelation,
            boolean time) {
        super(ctx, self, "dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6", "发车准备", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 发车准备");
        this.self = self;
        this.arriveTerminalStation = arriveTerminalStation;
        this.currentParkedRelation = currentParkedRelation;
        this.time = time;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6", "94b1a4603f0d42b3a4ac052c23574c08", "发车准备", "Train", "列车", "瞬时算子", false, "");
    }

    private void setArriveTerminalStation(boolean value) {
        this.arriveTerminalStation = value;
    }

    /**
     * 输出形参：是否到达终点站
     */
    public boolean getArriveTerminalStation() {
        return this.arriveTerminalStation;
    }

    private void setCurrentParkedRelation(StationWithParkedTrainReadOnly value) {
        this.currentParkedRelation = value;
    }

    /**
     * 非空输入形参：当前停靠关联
     */
    public StationWithParkedTrainReadOnly getCurrentParkedRelation() {
        return this.currentParkedRelation;
    }

    private void setTime(boolean value) {
        this.time = value;
    }

    /**
     * 输出形参：本次是否到达终点站
     */
    public boolean getTime() {
        return this.time;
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
        return pc == 2 || pc == 4;
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("1fa5794773814cd296a042834b7a8511");
                // 大于等于（compare.ge） a = 实例5号线途径车站.长度; b = 标识;
                double v0 = BuiltinTools.length((List<LineWithStationEntity>) ctx.namedCollection("4950dd12549b4fcd9c77e955bb9b5f82"));
                double v1 = frame.getIdentifier();
                boolean r = v0 >= v1;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("75ed7d733eaa45748985ad168c462bd9");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 标识; 写出: 元素 → 当前线路与车站;
                long v0 = frame.getIdentifier();
                LineWithStationEntity r = (LineWithStationEntity) BuiltinTools.getByIndex((List<LineWithStationEntity>) ctx.namedCollection("4950dd12549b4fcd9c77e955bb9b5f82"), v0);
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("8dc544f344704e45a47ac7b4ddb9888b");
                // 是同一实例（compare.isSameObject） a = 本对象.当前线路; b = 当前线路与车站.地铁线路;
                MetroLineEntity v0 = self.getCurrentLine();
                MetroLineEntity v1 = frame.getCurrentLineWithStation().getMetroLine();
                boolean r = v0 == v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("3efc079d584f425b88a9c41bacbc9fd5");
                // 递增（automatic.inc） a = 标识; 写出: a → 标识;
                long v0 = frame.getIdentifier();
                frame.setIdentifier(v0 + 1L);
            }
            case 4 -> {
                fireLineProbe("5bd494705d90488987c44a7fd80af3f0");
                // 是同一实例（compare.isSameObject） a = 当前停靠关联.车站; b = 当前线路与车站.车站;
                StationEntity v0 = this.currentParkedRelation.getStation();
                StationEntity v1 = frame.getCurrentLineWithStation().getStation();
                boolean r = v0 == v1;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("cd3a9893fc4d43f5aa2c497bac76eba1");
                // 等于（compare.eq） a = 当前线路与车站.站点角色; b = 站点角色1; 写出: c → 本次是否到达终点站;
                ZhanDianJiaoSeEnum v0 = frame.getCurrentLineWithStation().getZhanDianJiaoSe();
                ZhanDianJiaoSeEnum v1 = frame.getZhanDianJiaoSe1();
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("d4ffdff355a742628479050969032765");
                // 赋值（assignment.assign） a = 本次是否到达终点站; 写出: b → 是否到达终点站;
                boolean v0 = this.time;
                boolean r = v0;
                frame.setOut6(r);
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
                frame.setCurrentLineWithStation(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                if (!(frame.getOut2())) {
                    activate(3);
                }
                if (frame.getOut2()) {
                    activate(4);
                }
            }
            case 3 -> {
                activate(0);
            }
            case 4 -> {
                if (!(frame.getOut4())) {
                    activate(3);
                }
                if (frame.getOut4()) {
                    activate(5);
                }
            }
            case 5 -> {
                this.time = frame.getOut5();
                activate(6);
            }
            case 6 -> {
                this.arriveTerminalStation = frame.getOut6();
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
