package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.StoppedAtStationRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.GeoPointEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：停站（方圆过程原名：停站；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "b4991ae9864a4b67ba3223b607170e2c",
        zhName = "停站",
        kind = "PROCESS_TASK"
)
public final class TrainStoppedAtStationProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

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
    private final StoppedAtStationRuntimeBO frame = new StoppedAtStationRuntimeBO();

    public TrainStoppedAtStationProcessTask(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainEntity currentParkedRelation) {
        super(ctx, self, "dv:designView_0a49a92c3611407694eaa35026ca0977", "停站", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 停站");
        this.self = self;
        this.currentParkedRelation = currentParkedRelation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_0a49a92c3611407694eaa35026ca0977", "b4991ae9864a4b67ba3223b607170e2c", "停站", "Train", "列车", "耗时过程", true, "");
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
                fireLineProbe("37e74eea59d848098ba8e74180792579");
                // 调用瞬时子过程：整理开始停站播报内容 停靠关联 = 当前停靠关联;
                frame.setChild0(new TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask(ctx, self, this.currentParkedRelation, ""));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            case 1 -> {
                fireLineProbe("df26f88e6605474d8692dfb5cbf9320a");
                // 调用瞬时子过程：关键事件记录 事件内容 = 整理开始停站播报内容.播报正文; 事件级别 = 普通事件;
                if (!spawnOrRun(1, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild0().getBoBaoZhengWen(), frame.getPuTongShiJian()))) return false;
            }
            case 2 -> {
                fireLineProbe("9802ac7e4418415fa41379cda6c87b2b");
                // 赋值（assignment.assign） a = 当前停靠关联.车站.位置; 写出: b → 本对象.初始位置;
                GeoPointEntity v0 = this.currentParkedRelation.getStation().getPosition();
                GeoPointEntity r = v0.copy(ctx);
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("59ee0a5788a04db9be2fba12defb88db");
                // 赋值（assignment.assign） a = 本对象.初始位置; 写出: b → 本对象.当前位置;
                GeoPointEntity v0 = self.getInitialPosition();
                GeoPointEntity r = v0.copy(ctx);
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("b4d553add66d40e19cab5cae7efcb975");
                // 赋值（assignment.assign） a = 仿真时间.时间日期; 写出: b → 当前停靠关联.实际到站时刻;
                long v0 = ctx.currentWorldTimeMs();
                long r = v0;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("b435372bd8734f27b50dae1603dc569c");
                // 大于（compare.gt） a = 当前停靠关联.规定停站时长; b = 等待时长;
                double v0 = this.currentParkedRelation.getPrescribedStopDuration();
                double v1 = frame.getWaitingDuration();
                boolean r = v0 > v1;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("01c7057f91f54cdfa30c472bec6bf612");
                // 赋值（assignment.assign） a = 允许离站; 写出: b → 当前停靠关联.离站是否允许;
                boolean v0 = frame.getDepartureAllowed();
                boolean r = v0;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("ce560ecf64b44745b88b7d933d230775");
                // 递增（automatic.inc） a = 等待时长; 写出: a → 等待时长;
                long v0 = frame.getWaitingDuration();
                frame.setWaitingDuration(v0 + 1L);
            }
            case 8 -> {
                fireLineProbe("9b8da5c86c5e4f6081d41c64110219d7");
                // 调用瞬时子过程：整理停站结束播报内容 车站名称 = 当前停靠关联.车站.名称;
                frame.setChild8(new TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask(ctx, self, this.currentParkedRelation.getStation().getName(), ""));
                if (!spawnOrRun(8, frame.getChild8())) return false;
            }
            case 9 -> {
                fireLineProbe("03af052ee036427da214017f3e90acc8");
                // 调用瞬时子过程：关键事件记录 事件级别 = 普通事件; 事件内容 = 整理停站结束播报内容.播报正文;
                if (!spawnOrRun(9, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild8().getBoBaoZhengWen(), frame.getPuTongShiJian()))) return false;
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
                self.setInitialPosition(frame.getOut2(), ctx);
                activate(3);
            }
            case 3 -> {
                self.setCurrentPosition(frame.getOut3(), ctx);
                activate(4);
            }
            case 4 -> {
                this.currentParkedRelation.setActualArrivalTime(frame.getOut4(), ctx);
                activate(5);
            }
            case 5 -> {
                if (!(frame.getOut5())) {
                    activate(6);
                }
                if (frame.getOut5()) {
                    activateAfter(7, 1L);
                }
            }
            case 6 -> {
                this.currentParkedRelation.setDepartureAllowed(frame.getOut6(), ctx);
                activate(8);
            }
            case 7 -> {
                activate(5);
            }
            case 8 -> {
                activate(9);
            }
            case 9 -> {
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
        if (pc == 0) {
            frame.setChild0((TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask) child);
        }
        if (pc == 8) {
            frame.setChild8((TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask) child);
        }
    }
}
