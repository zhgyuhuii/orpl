package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.KouCheRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：扣车（方圆过程原名：扣车；宿主对象：车站与列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "6f6095c3e0fa4b94a0a9b699b95ce0f3",
        zhName = "扣车",
        kind = "PROCESS_TASK"
)
public final class StationYuTrainKouCheProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站与列车）
     */
    private final StationWithParkedTrainEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final KouCheRuntimeBO frame = new KouCheRuntimeBO();

    public StationYuTrainKouCheProcessTask(GromaWorldContext ctx,
            StationWithParkedTrainEntity self) {
        super(ctx, self, "dv:designView_3e96a74d4bb74d87a541bc4cc750e89a", "扣车", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 扣车");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_3e96a74d4bb74d87a541bc4cc750e89a", "6f6095c3e0fa4b94a0a9b699b95ce0f3", "扣车", "StationWithParkedTrain", "车站与列车", "瞬时算子", false, "");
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
                fireLineProbe("d88de582d4e04e478befae29133d1cc1");
                // 赋值（assignment.assign） a = 不允许离站;
                boolean v0 = frame.getNotDepartureAllowed();
                boolean r = v0;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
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
