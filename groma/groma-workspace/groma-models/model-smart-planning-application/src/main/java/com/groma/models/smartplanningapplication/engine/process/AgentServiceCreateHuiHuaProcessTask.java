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
 * 瞬时过程状态机：创建会话（方圆过程原名：创建会话；宿主对象：agent服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "U5LBQc1EkEarJ9G0Ax1",
        zhName = "创建会话",
        kind = "PROCESS_TASK"
)
public final class AgentServiceCreateHuiHuaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：agent服务）
     */
    private final AgentfwEntity self;

    /**
     * 非空输入形参：agent名称
     */
    private String agentName;

    /**
     * 输出形参：sessionId
     */
    private String sessionId;

    /**
     * 非空输入形参：工作路径
     */
    private String gongZuoPath;

    /**
     * 输出形参：状态
     */
    private String state;

    /**
     * 输出形参：时间戳
     */
    private String timeChuo;

    public AgentServiceCreateHuiHuaProcessTask(GromaWorldContext ctx, AgentfwEntity self,
            String agentName, String sessionId, String gongZuoPath, String state, String timeChuo) {
        super(ctx, self, "ent:U5LBQc1EkEarJ9G0Ax1", "创建会话", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 创建会话");
        this.self = self;
        this.agentName = agentName;
        this.sessionId = sessionId;
        this.gongZuoPath = gongZuoPath;
        this.state = state;
        this.timeChuo = timeChuo;
    }

    private void setAgentName(String value) {
        this.agentName = value;
    }

    /**
     * 非空输入形参：agent名称
     */
    public String getAgentName() {
        return this.agentName;
    }

    private void setSessionId(String value) {
        this.sessionId = value;
    }

    /**
     * 输出形参：sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    private void setGongZuoPath(String value) {
        this.gongZuoPath = value;
    }

    /**
     * 非空输入形参：工作路径
     */
    public String getGongZuoPath() {
        return this.gongZuoPath;
    }

    private void setState(String value) {
        this.state = value;
    }

    /**
     * 输出形参：状态
     */
    public String getState() {
        return this.state;
    }

    private void setTimeChuo(String value) {
        this.timeChuo = value;
    }

    /**
     * 输出形参：时间戳
     */
    public String getTimeChuo() {
        return this.timeChuo;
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
        slots.put("agentName", GromaValues.encode(this.agentName));
        slots.put("gongZuoPath", GromaValues.encode(this.gongZuoPath));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.agentName = GromaValues.toText(slots.get("agentName"));
        this.gongZuoPath = GromaValues.toText(slots.get("gongZuoPath"));
    }
}
