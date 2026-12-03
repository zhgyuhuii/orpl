package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.bo.UpdateHuiHuaProcedureContentRuntimeBO;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：更新会话过程内容（方圆过程原名：更新会话过程内容；宿主对象：会话记录管理）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "jaCzz8WdhpHxyMXRAsX",
        zhName = "更新会话过程内容",
        kind = "PROCESS_TASK"
)
public final class SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask extends GromaProcessTask {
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
     * 非空输入形参：生成过程内容
     */
    private String generateProcedureContent;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final UpdateHuiHuaProcedureContentRuntimeBO frame = new UpdateHuiHuaProcedureContentRuntimeBO();

    public SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(GromaWorldContext ctx,
            SessionRecordManagerEntity self, SessionRecordEntity currentSessionRecord,
            String generateProcedureContent) {
        super(ctx, self, "dv:designView_2RVCCtB2TWy5LlOxdhf", "更新会话过程内容", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 更新会话过程内容");
        this.self = self;
        this.currentSessionRecord = currentSessionRecord;
        this.generateProcedureContent = generateProcedureContent;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_2RVCCtB2TWy5LlOxdhf", "jaCzz8WdhpHxyMXRAsX", "更新会话过程内容", "SessionRecordManager", "会话记录管理", "瞬时算子", false, "");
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

    private void setGenerateProcedureContent(String value) {
        this.generateProcedureContent = value;
    }

    /**
     * 非空输入形参：生成过程内容
     */
    public String getGenerateProcedureContent() {
        return this.generateProcedureContent;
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
                fireLineProbe("Zw8L6FHYU0kQR74oiO5");
                // 赋值（assignment.assign） a = 生成过程内容; 写出: b → 当前会话记录.生成过程内容;
                String v0 = this.generateProcedureContent;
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
                this.currentSessionRecord.setGenerateProcedureContent(frame.getOut0(), ctx);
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
        slots.put("generateProcedureContent", GromaValues.encode(this.generateProcedureContent));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.generateProcedureContent = GromaValues.toText(slots.get("generateProcedureContent"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
