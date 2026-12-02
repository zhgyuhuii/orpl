package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：响应权限请求（方圆过程原名：响应权限请求；宿主对象：agent服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "VQqMpq3XBQ6jtkxZR47",
        zhName = "响应权限请求",
        kind = "PROCESS_TASK"
)
public final class AgentServiceResponseQuanXianQingQiuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：agent服务）
     */
    private final AgentfwEntity self;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 非空输入形参：决定(allow/deny)
     */
    private String jueDing;

    /**
     * 非空输入形参：请求id
     */
    private String qingQiuId;

    /**
     * 非空输入形参：原因
     */
    private String originalYin;

    /**
     * 输出形参：结果
     */
    private boolean result;

    public AgentServiceResponseQuanXianQingQiuProcessTask(GromaWorldContext ctx, AgentfwEntity self,
            String huiHuaId, String jueDing, String qingQiuId, String originalYin, boolean result) {
        super(ctx, self, "ent:VQqMpq3XBQ6jtkxZR47", "响应权限请求", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 响应权限请求");
        this.self = self;
        this.huiHuaId = huiHuaId;
        this.jueDing = jueDing;
        this.qingQiuId = qingQiuId;
        this.originalYin = originalYin;
        this.result = result;
    }

    private void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    /**
     * 非空输入形参：会话id
     */
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    private void setJueDing(String value) {
        this.jueDing = value;
    }

    /**
     * 非空输入形参：决定(allow/deny)
     */
    public String getJueDing() {
        return this.jueDing;
    }

    private void setQingQiuId(String value) {
        this.qingQiuId = value;
    }

    /**
     * 非空输入形参：请求id
     */
    public String getQingQiuId() {
        return this.qingQiuId;
    }

    private void setOriginalYin(String value) {
        this.originalYin = value;
    }

    /**
     * 非空输入形参：原因
     */
    public String getOriginalYin() {
        return this.originalYin;
    }

    private void setResult(boolean value) {
        this.result = value;
    }

    /**
     * 输出形参：结果
     */
    public boolean getResult() {
        return this.result;
    }

    @Override
    protected boolean hasFlow() {
        return false;
    }

    @Override
    protected int[] entryNodes() {
        return new int[0];
    }

    @Override
    protected void execLeafBody() {
    }

    @Override
    protected boolean execNode(int pc) {
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        if (pc == -1) return;
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("jueDing", GromaValues.encode(this.jueDing));
        slots.put("qingQiuId", GromaValues.encode(this.qingQiuId));
        slots.put("originalYin", GromaValues.encode(this.originalYin));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        this.jueDing = GromaValues.toText(slots.get("jueDing"));
        this.qingQiuId = GromaValues.toText(slots.get("qingQiuId"));
        this.originalYin = GromaValues.toText(slots.get("originalYin"));
    }
}
