package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.SectionDrainRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import java.lang.Math;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：区间排水（方圆过程原名：区间排水；宿主对象：地铁区间）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "Tz6Ao7NDKuc8ZRBoumy",
        zhName = "区间排水",
        kind = "PROCESS_TASK"
)
public final class MetroSectionSectionDrainProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：地铁区间）
     */
    private final MetroSectionEntity self;

    /**
     * 非空输入形参：排水能力
     */
    private double drainCapacity;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final SectionDrainRuntimeBO frame = new SectionDrainRuntimeBO();

    public MetroSectionSectionDrainProcessTask(GromaWorldContext ctx, MetroSectionEntity self,
            double drainCapacity) {
        super(ctx, self, "dv:designView_ujCv6uwwAu7p52ibjW8", "区间排水", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 区间排水");
        this.self = self;
        this.drainCapacity = drainCapacity;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_ujCv6uwwAu7p52ibjW8", "Tz6Ao7NDKuc8ZRBoumy", "区间排水", "MetroSection", "地铁区间", "耗时过程", true, "");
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
                fireLineProbe("7b6363cb47de42f39f041b302ad00b78");
                // 赋值（assignment.assign） a = 仿真时间.持续运行时长; 写出: b → 当前步进秒;
                double v0 = ctx.elapsedSeconds();
                double r = v0;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("ac5db744ce3b447486b21c8a6b3ce8c3");
                // 赋值（assignment.assign） a = 仿真时间.持续运行时长; 写出: b → 下一步进秒;
                double v0 = ctx.elapsedSeconds();
                double r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("7cff94ece0bc457aa8d35b537a0ff0fd");
                // 减（arithmetic.minus） a = 下一步进秒; b = 当前步进秒; 写出: c → 本步秒数;
                double v0 = frame.getNextStepSeconds();
                double v1 = frame.getCurrentStepSeconds();
                double r = v0 - v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("2FiGOTFReCNq6LUo0dw");
                // 除（arithmetic.divide） a = 本对象.排水额定能力; b = 定值fcc40fef14034824a526acaecf1cfb80;
                double v0 = self.getRatedDrainCapacity();
                double v1 = 60L;
                double r = BuiltinTools.divide(v0, v1);
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("c4d8915380dd48d1b9cb81bd797f4c56");
                // 乘（arithmetic.multiply） a = 除.c; b = 本步秒数;
                double v0 = frame.getOut3();
                double v1 = frame.getStepSeconds();
                double r = v0 * v1;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("8aca5fe71a7842ed99f8f7072028dddc");
                // 取小（arithmetic.min） a = 乘.c; b = 本对象.积水量;
                double v0 = frame.getOut4();
                double v1 = self.getWaterVolume();
                double r = Math.min(v0, v1);
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("b43a5a1c884f4eaa95bf32e8e67d0699");
                // 取相反数（arithmetic.reverse） a = 取小.c;
                double v0 = frame.getOut5();
                double r = -v0;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("2b3c8636d9b84c12b5803522a4758559");
                // 调用瞬时子过程：积水变化 水量变化 = 取相反数.b;
                if (!spawnOrRun(7, new MetroSectionWaterloggingChangeProcessTask(ctx, self, frame.getOut6()))) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                frame.setCurrentStepSeconds(frame.getOut0());
                activateAfter(1, 1L);
            }
            case 1 -> {
                frame.setNextStepSeconds(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                frame.setStepSeconds(frame.getOut2());
                activate(3);
            }
            case 3 -> {
                activate(4);
            }
            case 4 -> {
                activate(5);
            }
            case 5 -> {
                activate(6);
            }
            case 6 -> {
                activate(7);
            }
            case 7 -> {
                activate(0);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (!"开启".equals(BaseSimEntity.enumZhLabel((Enum<?>) (self.getSectionShuiBengState())))) {
            return false;
        }
        if (!"开启".equals(BaseSimEntity.enumZhLabel((Enum<?>) (self.getSectionShuiBengState())))) {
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
