package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.StationDrainRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import java.lang.Math;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：车站排水（方圆过程原名：车站排水；宿主对象：车站）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "24e5278e1e344669af651c1e243375cd",
        zhName = "车站排水",
        kind = "PROCESS_TASK"
)
public final class StationStationDrainProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站）
     */
    private final StationEntity self;

    /**
     * 非空输入形参：排水能力
     */
    private double drainCapacity;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final StationDrainRuntimeBO frame = new StationDrainRuntimeBO();

    public StationStationDrainProcessTask(GromaWorldContext ctx, StationEntity self,
            double drainCapacity) {
        super(ctx, self, "dv:designView_3ae6607e8ea54081b9e1328c0b474001", "车站排水", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 车站排水");
        this.self = self;
        this.drainCapacity = drainCapacity;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_3ae6607e8ea54081b9e1328c0b474001", "24e5278e1e344669af651c1e243375cd", "车站排水", "Station", "车站", "耗时过程", true, "");
    }

    private void setDrainCapacity(double value) {
        this.drainCapacity = value;
    }

    /**
     * 非空输入形参：排水能力
     */
    public double getDrainCapacity() {
        return this.drainCapacity;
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
                fireLineProbe("e85a42021b0c49aa97a9b7d2e5176310");
                // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本3 = 定值c2b68fe75fe246758badbec68af9e49e;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("fb977956c9e944a9ac7e129335b1ca37");
                // 调用瞬时子过程：关键事件记录 事件级别 = 事件级别; 事件内容 = 拼接文本.结果文本;
                if (!spawnOrRun(1, new GuanKeyShiJianRecordProcessTask(ctx, frame.getOut0(), frame.getShiJianJiBie()))) return false;
            }
            case 2 -> {
                fireLineProbe("99ff16175e784f6896b31383834bd23c");
                // 赋值（assignment.assign） a = 仿真时间.持续运行时长; 写出: b → 当前步进秒;
                double v0 = ctx.elapsedSeconds();
                double r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("03adace94d354d5c9afb50781feb8786");
                // 赋值（assignment.assign） a = 仿真时间.持续运行时长; 写出: b → 下一步进秒;
                double v0 = ctx.elapsedSeconds();
                double r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("245e624b51794458bd1aaa99cae4a751");
                // 减（arithmetic.minus） a = 下一步进秒; b = 当前步进秒; 写出: c → 本步秒数;
                double v0 = frame.getNextStepSeconds();
                double v1 = frame.getCurrentStepSeconds();
                double r = v0 - v1;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("fca1f2a2f634424d9c5cbe688639cb97");
                // 除（arithmetic.divide） a = 排水能力; b = 定值b6c75fa4011c4cc8af06eb5caf86f6be;
                double v0 = this.drainCapacity;
                double v1 = 60.0D;
                double r = BuiltinTools.divide(v0, v1);
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("cfd0640835484cf9b99d492f83c954c4");
                // 乘（arithmetic.multiply） a = 除.c; b = 本步秒数;
                double v0 = frame.getOut5();
                double v1 = frame.getStepSeconds();
                double r = v0 * v1;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("90b61313911d427499afad038fc00187");
                // 取小（arithmetic.min） a = 乘.c; b = 本对象.站内积水量;
                double v0 = frame.getOut6();
                double v1 = self.getStationWaterVolume();
                double r = Math.min(v0, v1);
                frame.setOut7(r);
            }
            case 8 -> {
                fireLineProbe("0211b536f0174039a7610e33e9408e55");
                // 取相反数（arithmetic.reverse） a = 取小.c;
                double v0 = frame.getOut7();
                double r = -v0;
                frame.setOut8(r);
            }
            case 9 -> {
                fireLineProbe("d7684812907445e0a4af590f9e778fa9");
                // 调用瞬时子过程：积水变化 水量变化值 = 取相反数.b;
                if (!spawnOrRun(9, new StationWaterloggingChangeProcessTask(ctx, self, frame.getOut8()))) return false;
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
                frame.setCurrentStepSeconds(frame.getOut2());
                activateAfter(3, 1L);
            }
            case 3 -> {
                frame.setNextStepSeconds(frame.getOut3());
                activate(4);
            }
            case 4 -> {
                frame.setStepSeconds(frame.getOut4());
                activate(5);
            }
            case 5 -> {
                activate(6);
            }
            case 6 -> {
                activate(7);
            }
            case 7 -> {
                activate(8);
            }
            case 8 -> {
                activate(9);
            }
            case 9 -> {
                activate(2);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (!"开启".equals(BaseSimEntity.enumZhLabel((Enum<?>) (self.getStationShuiBengState())))) {
            return false;
        }
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("drainCapacity", GromaValues.encode(this.drainCapacity));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("drainCapacity") != null) this.drainCapacity = GromaValues.toDouble(slots.get("drainCapacity"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
