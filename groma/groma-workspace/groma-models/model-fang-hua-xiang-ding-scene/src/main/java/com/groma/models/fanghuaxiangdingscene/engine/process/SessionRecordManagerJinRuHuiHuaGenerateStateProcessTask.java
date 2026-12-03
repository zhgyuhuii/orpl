package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.bo.JinRuHuiHuaGenerateStateRuntimeBO;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：进入会话生成状态（方圆过程原名：进入会话生成状态；宿主对象：会话记录管理）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "olKOZhkSnxEQB3GkZoL",
        zhName = "进入会话生成状态",
        kind = "PROCESS_TASK"
)
public final class SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：会话记录管理）
     */
    private final SessionRecordManagerEntity self;

    /**
     * 输出形参：当前会话记录
     */
    private SessionRecordEntity currentSessionRecord;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final JinRuHuiHuaGenerateStateRuntimeBO frame = new JinRuHuiHuaGenerateStateRuntimeBO();

    public SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(GromaWorldContext ctx,
            SessionRecordManagerEntity self, SessionRecordEntity currentSessionRecord) {
        super(ctx, self, "dv:designView_M7PYtPA5TuUnQiganWc", "进入会话生成状态", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 进入会话生成状态");
        this.self = self;
        this.currentSessionRecord = currentSessionRecord;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_M7PYtPA5TuUnQiganWc", "olKOZhkSnxEQB3GkZoL", "进入会话生成状态", "SessionRecordManager", "会话记录管理", "瞬时算子", false, "");
    }

    private void setCurrentSessionRecord(SessionRecordEntity value) {
        this.currentSessionRecord = value;
    }

    /**
     * 输出形参：当前会话记录
     */
    public SessionRecordEntity getCurrentSessionRecord() {
        return this.currentSessionRecord;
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
                fireLineProbe("Ll9dyqduFnv1JexR0YQ");
                // 赋值（assignment.assign） a = 生成状态; 写出: b → 当前会话记录.会话状态;
                String v0 = "streaming";
                String r = v0;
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
                this.currentSessionRecord.setHuiHuaState(frame.getOut0(), ctx);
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
