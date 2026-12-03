package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DetermineSectionFlowLevelsRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：确定行驶区间（方圆过程原名：确定行驶区间；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "bd278e90714846c3ae0b62155038aaf4",
        zhName = "确定行驶区间",
        kind = "PROCESS_TASK"
)
public final class TrainTwoPassengerFlowProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：出发车站
     */
    private StationReadOnly departureStation;

    /**
     * 输出形参：行驶区间
     */
    private MetroSectionEntity runSection;

    /**
     * 非空输入形参：目标车站
     */
    private StationReadOnly targetStation;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DetermineSectionFlowLevelsRuntimeBO frame = new DetermineSectionFlowLevelsRuntimeBO();

    public TrainTwoPassengerFlowProcessTask(GromaWorldContext ctx, TrainEntity self,
            StationReadOnly departureStation, MetroSectionEntity runSection,
            StationReadOnly targetStation) {
        super(ctx, self, "dv:designView_8eb98d33373142d4bccc741b8030ad79", "确定行驶区间", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 确定行驶区间");
        this.self = self;
        this.departureStation = departureStation;
        this.runSection = runSection;
        this.targetStation = targetStation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_8eb98d33373142d4bccc741b8030ad79", "bd278e90714846c3ae0b62155038aaf4", "确定行驶区间", "Train", "列车", "瞬时算子", false, "");
    }

    private void setDepartureStation(StationReadOnly value) {
        this.departureStation = value;
    }

    /**
     * 非空输入形参：出发车站
     */
    public StationReadOnly getDepartureStation() {
        return this.departureStation;
    }

    private void setRunSection(MetroSectionEntity value) {
        this.runSection = value;
    }

    /**
     * 输出形参：行驶区间
     */
    public MetroSectionEntity getRunSection() {
        return this.runSection;
    }

    private void setTargetStation(StationReadOnly value) {
        this.targetStation = value;
    }

    /**
     * 非空输入形参：目标车站
     */
    public StationReadOnly getTargetStation() {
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
        return pc == 2 || pc == 7 || pc == 8;
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("d1d971beef3b4ecf9f7d09488a36b073");
                // 大于等于（compare.ge） a = 实例车站区间集.长度; b = 外层标识;
                double v0 = BuiltinTools.length((List<SectionWithTrainEntity>) ctx.namedCollection("34c7a142938b4a81a139b43fcb270560"));
                double v1 = frame.getWaiCengIdentifier();
                boolean r = v0 >= v1;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("1aa95fd4ea2a47cc844dde7b2cbd2227");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 外层标识; 写出: 元素 → 出发站与关联;
                long v0 = frame.getWaiCengIdentifier();
                SectionWithTrainEntity r = (SectionWithTrainEntity) BuiltinTools.getByIndex((List<SectionWithTrainEntity>) ctx.namedCollection("34c7a142938b4a81a139b43fcb270560"), v0);
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("10d27aca44214e92a57a8087e9c4c226");
                // 是同一实例（compare.isSameObject） a = 出发车站; b = 出发站与关联.车站;
                StationReadOnly v0 = this.departureStation;
                StationEntity v1 = frame.getDepartureStationTwoStation().getStation();
                boolean r = v0 == v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("3d94ab6e07ef4c31838e2a020816275a");
                // 递增（automatic.inc） a = 外层标识; 写出: a → 外层标识;
                long v0 = frame.getWaiCengIdentifier();
                frame.setWaiCengIdentifier(v0 + 1L);
            }
            case 4 -> {
                fireLineProbe("34355acbe2f54ca1bc8386b487303bc3");
                // 重置为1（assignment.resetToOne） a = 内层标识; 写出: a → 内层标识;
                frame.setNeiCengIdentifier(1L);
            }
            case 5 -> {
                fireLineProbe("7546591902bc4ba49b00fccf868e9114");
                // 大于等于（compare.ge） a = 实例车站区间集.长度; b = 内层标识;
                double v0 = BuiltinTools.length((List<SectionWithTrainEntity>) ctx.namedCollection("34c7a142938b4a81a139b43fcb270560"));
                double v1 = frame.getNeiCengIdentifier();
                boolean r = v0 >= v1;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("a8a72e62b7d047bca97b67c157544a1a");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 内层标识; 写出: 元素 → 目标站关联;
                long v0 = frame.getNeiCengIdentifier();
                SectionWithTrainEntity r = (SectionWithTrainEntity) BuiltinTools.getByIndex((List<SectionWithTrainEntity>) ctx.namedCollection("34c7a142938b4a81a139b43fcb270560"), v0);
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("4d59bb133df44db6959042666e348f22");
                // 是同一实例（compare.isSameObject） a = 目标车站; b = 目标站关联.车站;
                StationReadOnly v0 = this.targetStation;
                StationEntity v1 = frame.getTargetRelatedApplication().getStation();
                boolean r = v0 == v1;
                frame.setOut7(r);
            }
            case 8 -> {
                fireLineProbe("2370ab5c93764ed5ab56f9c5cc86947d");
                // 是同一实例（compare.isSameObject） a = 出发站与关联.区间; b = 目标站关联.区间;
                MetroSectionEntity v0 = frame.getDepartureStationTwoStation().getSection();
                MetroSectionEntity v1 = frame.getTargetRelatedApplication().getSection();
                boolean r = v0 == v1;
                frame.setOut8(r);
            }
            case 9 -> {
                fireLineProbe("ea7aa880ba014450995729bf0c75b44c");
                // 与（logic.logAnd） a = 是同一实例.c; b = 是同一实例.c;
                boolean v0 = frame.getOut7();
                boolean v1 = frame.getOut8();
                boolean r = v0 && v1;
                frame.setOut9(r);
            }
            case 10 -> {
                fireLineProbe("039162166ef2420aa0a8339c7e6fc734");
                // 递增（automatic.inc） a = 内层标识; 写出: a → 内层标识;
                long v0 = frame.getNeiCengIdentifier();
                frame.setNeiCengIdentifier(v0 + 1L);
            }
            case 11 -> {
                fireLineProbe("0c5a9b4ec20b4c4ca710818e5805b687");
                // 指向（assignment.assignRef） a = 目标站关联.区间; 写出: b → 行驶区间;
                MetroSectionEntity v0 = frame.getTargetRelatedApplication().getSection();
                MetroSectionEntity r = v0;
                frame.setOut11(r);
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
                frame.setDepartureStationTwoStation(frame.getOut1());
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
                activate(5);
            }
            case 5 -> {
                if (!(frame.getOut5())) {
                    activate(3);
                }
                if (frame.getOut5()) {
                    activate(6);
                }
            }
            case 6 -> {
                frame.setTargetRelatedApplication(frame.getOut6());
                activate(7);
            }
            case 7 -> {
                activate(8);
            }
            case 8 -> {
                activate(9);
            }
            case 9 -> {
                if (!(frame.getOut9())) {
                    activate(10);
                }
                if (frame.getOut9()) {
                    activate(11);
                }
            }
            case 10 -> {
                activate(5);
            }
            case 11 -> {
                this.runSection = frame.getOut11();
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.departureStation == null) return false;
        if (this.targetStation == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("departureStation", GromaValues.encode(this.departureStation));
        slots.put("targetStation", GromaValues.encode(this.targetStation));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.departureStation = (StationReadOnly) GromaValues.decode(slots.get("departureStation"), ctx);
        this.targetStation = (StationReadOnly) GromaValues.decode(slots.get("targetStation"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
