package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.WaterloggingForcedStopJianChaRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.SectionYuTrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：积水迫停检查（方圆过程原名：积水迫停检查；宿主对象：区间与列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "478d650877264457bc15597497fb7e05",
        zhName = "积水迫停检查",
        kind = "PROCESS_TASK"
)
public final class SectionYuTrainWaterloggingForcedStopJianChaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：区间与列车）
     */
    private final SectionYuTrainEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final WaterloggingForcedStopJianChaRuntimeBO frame = new WaterloggingForcedStopJianChaRuntimeBO();

    public SectionYuTrainWaterloggingForcedStopJianChaProcessTask(GromaWorldContext ctx,
            SectionYuTrainEntity self) {
        super(ctx, self, "dv:designView_31254b7e908e47ddbea2093954772a42", "积水迫停检查", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 积水迫停检查");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_31254b7e908e47ddbea2093954772a42", "478d650877264457bc15597497fb7e05", "积水迫停检查", "SectionYuTrain", "区间与列车", "耗时过程", true, "");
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
                fireLineProbe("c5484354845a44f2b069c3614a7593dc");
                // 大于等于（compare.ge） a = 本对象.地铁区间.代表性水深; b = 本对象.地铁区间.迫停水深;
                double v0 = self.getMetroSection().getRepresentativeDepth();
                double v1 = self.getMetroSection().getForcedStopDepth();
                boolean r = v0 >= v1;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("fcc08b8d22c140ba813cbfe11c0771e4");
                // 调用瞬时子过程：迫停
                if (!spawnOrRun(1, new TrainForcedStopProcessTask(ctx, self.getTrain()))) return false;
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
                activateAfter(0, 1L);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
