package com.groma.models.infohubv1ffda3779.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.XhagentfwEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：生成每日报告）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "723bcc00a52e46558f9b90232eb3fcab#bo",
        zhName = "生成每日报告运行帧",
        kind = "RUNTIME_BO"
)
public final class GenerateMeiRiBaoGaoRuntimeBO {
    /**
     * 局部量（方圆原名：讯汇agent服务1）
     */
    private XhagentfwEntity infoHubAgentService1 = null;

    /**
     * 局部量（方圆原名：会话ID）
     */
    private String huiHuaId = "";

    /**
     * 子过程句柄：创建会话
     */
    private InfoHubAgentServiceCreateHuiHuaProcessTask child0;

    /**
     * 节点输出：拼接文本
     */
    private String out1;

    /**
     * 局部量：讯汇agent服务1
     */
    public XhagentfwEntity getInfoHubAgentService1() {
        return this.infoHubAgentService1;
    }

    public void setInfoHubAgentService1(XhagentfwEntity value) {
        this.infoHubAgentService1 = value;
    }

    /**
     * 局部量：会话ID
     */
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    public void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    /**
     * 子过程句柄：创建会话
     */
    public InfoHubAgentServiceCreateHuiHuaProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(InfoHubAgentServiceCreateHuiHuaProcessTask value) {
        this.child0 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut1() {
        return this.out1;
    }

    public void setOut1(String value) {
        this.out1 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("infoHubAgentService1", GromaValues.encode(this.infoHubAgentService1));
        state.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        state.put("out1", GromaValues.encode(this.out1));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.infoHubAgentService1 = (XhagentfwEntity) GromaValues.decode(state.get("infoHubAgentService1"), ctx);
        this.huiHuaId = state.get("huiHuaId") == null ? null : GromaValues.toText(state.get("huiHuaId"));
        this.out1 = state.get("out1") == null ? null : GromaValues.toText(state.get("out1"));
    }
}
