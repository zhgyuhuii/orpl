package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.Xhagentfw2Entity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：获取会话详情（方圆过程原名：获取会话详情；宿主对象：讯汇agent服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "gBPVZldR074eRLxD61W",
        zhName = "获取会话详情",
        kind = "PROCESS_TASK"
)
public final class InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2 extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：讯汇agent服务）
     */
    private final Xhagentfw2Entity self;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 输出形参：创建时间
     */
    private String createTime;

    /**
     * 输出形参：工作路径
     */
    private String gongZuoPath;

    /**
     * 输出形参：agent名称
     */
    private String agentName;

    /**
     * 输出形参：上次活跃时间
     */
    private String shangCiHuoYueTime;

    public InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2(GromaWorldContext ctx,
            Xhagentfw2Entity self, String huiHuaId, String createTime, String gongZuoPath,
            String agentName, String shangCiHuoYueTime) {
        super(ctx, self, "ent:gBPVZldR074eRLxD61W", "获取会话详情", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 获取会话详情");
        this.self = self;
        this.huiHuaId = huiHuaId;
        this.createTime = createTime;
        this.gongZuoPath = gongZuoPath;
        this.agentName = agentName;
        this.shangCiHuoYueTime = shangCiHuoYueTime;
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

    private void setCreateTime(String value) {
        this.createTime = value;
    }

    /**
     * 输出形参：创建时间
     */
    public String getCreateTime() {
        return this.createTime;
    }

    private void setGongZuoPath(String value) {
        this.gongZuoPath = value;
    }

    /**
     * 输出形参：工作路径
     */
    public String getGongZuoPath() {
        return this.gongZuoPath;
    }

    private void setAgentName(String value) {
        this.agentName = value;
    }

    /**
     * 输出形参：agent名称
     */
    public String getAgentName() {
        return this.agentName;
    }

    private void setShangCiHuoYueTime(String value) {
        this.shangCiHuoYueTime = value;
    }

    /**
     * 输出形参：上次活跃时间
     */
    public String getShangCiHuoYueTime() {
        return this.shangCiHuoYueTime;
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
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
    }
}
