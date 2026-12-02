package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceCreateHuiHuaProcessTask;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：发起智能筹划会话）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "3KzRbQVjm5pJADHZbue#bo",
        zhName = "发起智能筹划会话运行帧",
        kind = "RUNTIME_BO"
)
public final class FaQiSmartPlanningHuiHuaRuntimeBO {
    /**
     * 局部量（方圆原名：agent服务）
     */
    private AgentfwEntity agentService = null;

    /**
     * 局部量（方圆原名：工作路径）
     */
    private String gongZuoPath = "D:\\\\frq\\\\afsim";

    /**
     * 子过程句柄：创建会话
     */
    private AgentServiceCreateHuiHuaProcessTask child0;

    /**
     * 局部量：agent服务
     */
    public AgentfwEntity getAgentService() {
        return this.agentService;
    }

    public void setAgentService(AgentfwEntity value) {
        this.agentService = value;
    }

    /**
     * 局部量：工作路径
     */
    public String getGongZuoPath() {
        return this.gongZuoPath;
    }

    public void setGongZuoPath(String value) {
        this.gongZuoPath = value;
    }

    /**
     * 子过程句柄：创建会话
     */
    public AgentServiceCreateHuiHuaProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(AgentServiceCreateHuiHuaProcessTask value) {
        this.child0 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("agentService", GromaValues.encode(this.agentService));
        state.put("gongZuoPath", GromaValues.encode(this.gongZuoPath));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.agentService = (AgentfwEntity) GromaValues.decode(state.get("agentService"), ctx);
        this.gongZuoPath = state.get("gongZuoPath") == null ? null : GromaValues.toText(state.get("gongZuoPath"));
    }
}
