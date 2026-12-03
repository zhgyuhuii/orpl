package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ReleaseAllowedRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：放行（方圆过程原名：放行；宿主对象：车站与列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "3c81f8d5776341a2bf5d58248f70dbc2",
        zhName = "放行",
        kind = "PROCESS_TASK"
)
public final class StationYuTrainReleaseAllowedProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站与列车）
     */
    private final StationYuTrainEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ReleaseAllowedRuntimeBO frame = new ReleaseAllowedRuntimeBO();

    public StationYuTrainReleaseAllowedProcessTask(GromaWorldContext ctx,
            StationYuTrainEntity self) {
        super(ctx, self, "dv:designView_8e0a954f243f475da69587590aaf0656", "放行", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 放行");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_8e0a954f243f475da69587590aaf0656", "3c81f8d5776341a2bf5d58248f70dbc2", "放行", "StationYuTrain", "车站与列车", "瞬时算子", false, "");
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
                fireLineProbe("90e1350059c34e80948e0d451511c4fe");
                // 赋值（assignment.assign） a = 允许离站; 写出: b → 本对象.离站是否允许;
                boolean v0 = frame.getDepartureAllowed();
                boolean r = v0;
                frame.setOut0(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                self.setDepartureAllowed(frame.getOut0(), ctx);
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
