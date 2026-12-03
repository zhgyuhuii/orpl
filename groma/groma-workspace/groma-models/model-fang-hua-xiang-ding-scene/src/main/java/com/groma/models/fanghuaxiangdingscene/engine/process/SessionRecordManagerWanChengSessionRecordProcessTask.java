package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.bo.WanChengSessionRecordRuntimeBO;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：完成会话记录（方圆过程原名：完成会话记录；宿主对象：会话记录管理）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "CN6ZSutsB6mxhaMYNA0",
        zhName = "完成会话记录",
        kind = "PROCESS_TASK"
)
public final class SessionRecordManagerWanChengSessionRecordProcessTask extends GromaProcessTask {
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
     * 非空输入形参：生成结果内容
     */
    private String generateResultContent;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final WanChengSessionRecordRuntimeBO frame = new WanChengSessionRecordRuntimeBO();

    public SessionRecordManagerWanChengSessionRecordProcessTask(GromaWorldContext ctx,
            SessionRecordManagerEntity self, SessionRecordEntity currentSessionRecord,
            String generateResultContent) {
        super(ctx, self, "dv:designView_KXaQVB1TuGnUL8K6QjW", "完成会话记录", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 完成会话记录");
        this.self = self;
        this.currentSessionRecord = currentSessionRecord;
        this.generateResultContent = generateResultContent;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_KXaQVB1TuGnUL8K6QjW", "CN6ZSutsB6mxhaMYNA0", "完成会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, "");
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

    private void setGenerateResultContent(String value) {
        this.generateResultContent = value;
    }

    /**
     * 非空输入形参：生成结果内容
     */
    public String getGenerateResultContent() {
        return this.generateResultContent;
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
                fireLineProbe("iE8jybcLbOxu6ESxLcm");
                // 赋值（assignment.assign） a = 生成结果内容; 写出: b → 当前会话记录.生成结果内容;
                String v0 = this.generateResultContent;
                String r = v0;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("phoz3KPPSMttPMZWWzc");
                // 赋值（assignment.assign） a = 完成状态; 写出: b → 当前会话记录.会话状态;
                String v0 = "completed";
                String r = v0;
                frame.setOut1(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                this.currentSessionRecord.setGenerateResultContent(frame.getOut0(), ctx);
                activate(1);
            }
            case 1 -> {
                this.currentSessionRecord.setHuiHuaState(frame.getOut1(), ctx);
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
        slots.put("generateResultContent", GromaValues.encode(this.generateResultContent));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.generateResultContent = GromaValues.toText(slots.get("generateResultContent"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
