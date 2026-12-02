package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.FaQiSmartPlanningHuiHuaRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：发起智能筹划会话（方圆过程原名：发起智能筹划会话；宿主对象：智能筹划应用场景）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "3KzRbQVjm5pJADHZbue",
        zhName = "发起智能筹划会话",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划应用场景）
     */
    private final SmartPlanningAppSceneEntity self;

    /**
     * 输出形参：会话
     */
    private String huiHua;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final FaQiSmartPlanningHuiHuaRuntimeBO frame = new FaQiSmartPlanningHuiHuaRuntimeBO();

    public SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask(GromaWorldContext ctx,
            SmartPlanningAppSceneEntity self, String huiHua) {
        super(ctx, self, "dv:designView_QpMddt64lf9nq5ocW8e", "发起智能筹划会话", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 发起智能筹划会话");
        this.self = self;
        this.huiHua = huiHua;
    }

    private void setHuiHua(String value) {
        this.huiHua = value;
    }

    /**
     * 输出形参：会话
     */
    public String getHuiHua() {
        return this.huiHua;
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
                fireLineProbe("CwNtbgAvEEJpI6mWo9Z");
                // 调用瞬时子过程：创建会话 工作路径 = 工作路径;
                frame.setChild0(new AgentServiceCreateHuiHuaProcessTask(ctx, frame.getAgentService(), "", "", frame.getGongZuoPath(), "", ""));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 回写：会话 ← 创建会话.sessionId
                this.huiHua = frame.getChild0().getSessionId();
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

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((AgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
