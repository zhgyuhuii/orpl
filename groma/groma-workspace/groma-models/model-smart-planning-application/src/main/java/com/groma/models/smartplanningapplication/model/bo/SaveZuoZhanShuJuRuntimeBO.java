package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：保存作战数据）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "890d8497b7514b23ac97960308f72d79#bo",
        zhName = "保存作战数据运行帧",
        kind = "RUNTIME_BO"
)
public final class SaveZuoZhanShuJuRuntimeBO {
    /**
     * 局部量（方圆原名：agent服务）
     */
    private AgentfwEntity agentService = null;

    /**
     * 局部量（方圆原名：数据类型）
     */
    private String shuJuType = "";

    /**
     * 局部量（方圆原名：批次号）
     */
    private long batchNo = 0L;

    /**
     * 局部量（方圆原名：内容）
     */
    private String content = "";

    /**
     * 子过程句柄：发送消息
     */
    private AgentServiceFaSongXiaoXiProcessTask child0;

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
     * 局部量：数据类型
     */
    public String getShuJuType() {
        return this.shuJuType;
    }

    public void setShuJuType(String value) {
        this.shuJuType = value;
    }

    /**
     * 局部量：批次号
     */
    public long getBatchNo() {
        return this.batchNo;
    }

    public void setBatchNo(long value) {
        this.batchNo = value;
    }

    /**
     * 局部量：内容
     */
    public String getContent() {
        return this.content;
    }

    public void setContent(String value) {
        this.content = value;
    }

    /**
     * 子过程句柄：发送消息
     */
    public AgentServiceFaSongXiaoXiProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(AgentServiceFaSongXiaoXiProcessTask value) {
        this.child0 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("agentService", GromaValues.encode(this.agentService));
        state.put("shuJuType", GromaValues.encode(this.shuJuType));
        state.put("batchNo", GromaValues.encode(this.batchNo));
        state.put("content", GromaValues.encode(this.content));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.agentService = (AgentfwEntity) GromaValues.decode(state.get("agentService"), ctx);
        this.shuJuType = state.get("shuJuType") == null ? null : GromaValues.toText(state.get("shuJuType"));
        this.batchNo = (long) GromaValues.decode(state.get("batchNo"), ctx);
        this.content = state.get("content") == null ? null : GromaValues.toText(state.get("content"));
    }
}
