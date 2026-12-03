package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.StationFlowBackSurfaceRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：站内水回流地面（方圆过程原名：站内水回流地面；宿主对象：车站）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "06abcd24dc3d437d87848a530b6497c0",
        zhName = "站内水回流地面",
        kind = "PROCESS_TASK"
)
public final class StationStationFlowBackSurfaceProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站）
     */
    private final StationEntity self;

    /**
     * 非空输入形参：区域
     */
    private AreaEntity area;

    /**
     * 非空输入形参：本步过水量
     */
    private double stepFlowVolume;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final StationFlowBackSurfaceRuntimeBO frame = new StationFlowBackSurfaceRuntimeBO();

    public StationStationFlowBackSurfaceProcessTask(GromaWorldContext ctx, StationEntity self,
            AreaEntity area, double stepFlowVolume) {
        super(ctx, self, "dv:designView_842c3c685c2d44339b0e35f9711b8c64", "站内水回流地面", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 站内水回流地面");
        this.self = self;
        this.area = area;
        this.stepFlowVolume = stepFlowVolume;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_842c3c685c2d44339b0e35f9711b8c64", "06abcd24dc3d437d87848a530b6497c0", "站内水回流地面", "Station", "车站", "瞬时算子", false, "");
    }

    private void setArea(AreaEntity value) {
        this.area = value;
    }

    /**
     * 非空输入形参：区域
     */
    public AreaEntity getArea() {
        return this.area;
    }

    private void setStepFlowVolume(double value) {
        this.stepFlowVolume = value;
    }

    /**
     * 非空输入形参：本步过水量
     */
    public double getStepFlowVolume() {
        return this.stepFlowVolume;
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
                fireLineProbe("3c59970e5cce493e9b1294fe84617616");
                // 取相反数（arithmetic.reverse） a = 本步过水量;
                double v0 = this.stepFlowVolume;
                double r = -v0;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("aed3537cc64f4baf8a7a33fe2bf6e0ee");
                // 调用瞬时子过程：积水变化 水量变化值 = 取相反数.b;
                if (!spawnOrRun(1, new StationWaterloggingChangeProcessTask(ctx, self, frame.getOut0()))) return false;
            }
            case 2 -> {
                fireLineProbe("a0bef93e7d254aa9b2e90b57d973ac0f");
                // 调用瞬时子过程：积水变化 水量变化值 = 本步过水量;
                if (!spawnOrRun(2, new AreaWaterloggingChangeProcessTask(ctx, this.area, this.stepFlowVolume))) return false;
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
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.area == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("area", GromaValues.encode(this.area));
        slots.put("stepFlowVolume", GromaValues.encode(this.stepFlowVolume));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.area = (AreaEntity) GromaValues.decode(slots.get("area"), ctx);
        if (slots.get("stepFlowVolume") != null) this.stepFlowVolume = GromaValues.toDouble(slots.get("stepFlowVolume"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
