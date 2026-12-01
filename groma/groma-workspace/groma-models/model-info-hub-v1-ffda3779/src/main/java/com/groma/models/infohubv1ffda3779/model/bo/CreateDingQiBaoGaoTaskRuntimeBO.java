package com.groma.models.infohubv1ffda3779.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.XhagentfwEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：创建定期报告任务）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "e5e0d0ad2be44b2c898e8fdd06bd4c54#bo",
        zhName = "创建定期报告任务运行帧",
        kind = "RUNTIME_BO"
)
public final class CreateDingQiBaoGaoTaskRuntimeBO {
    /**
     * 局部量（方圆原名：讯汇agent服务1）
     */
    private XhagentfwEntity infoHubAgentService1 = null;

    /**
     * 局部量（方圆原名：会话ID）
     */
    private String huiHuaId = "";

    /**
     * 节点输出：对象转文本
     */
    private String out0;

    /**
     * 节点输出：判空
     */
    private Boolean out1;

    /**
     * 节点输出：拼接文本
     */
    private String out2;

    /**
     * 子过程句柄：创建会话
     */
    private InfoHubAgentServiceCreateHuiHuaProcessTask child3;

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
     * 节点输出：对象转文本
     */
    public String getOut0() {
        return this.out0;
    }

    public void setOut0(String value) {
        this.out0 = value;
    }

    /**
     * 节点输出：判空
     */
    public Boolean getOut1() {
        return this.out1;
    }

    public void setOut1(Boolean value) {
        this.out1 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut2() {
        return this.out2;
    }

    public void setOut2(String value) {
        this.out2 = value;
    }

    /**
     * 子过程句柄：创建会话
     */
    public InfoHubAgentServiceCreateHuiHuaProcessTask getChild3() {
        return this.child3;
    }

    public void setChild3(InfoHubAgentServiceCreateHuiHuaProcessTask value) {
        this.child3 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("infoHubAgentService1", GromaValues.encode(this.infoHubAgentService1));
        state.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("child3", this.child3 == null ? "" : this.child3.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.infoHubAgentService1 = (XhagentfwEntity) GromaValues.decode(state.get("infoHubAgentService1"), ctx);
        this.huiHuaId = state.get("huiHuaId") == null ? null : GromaValues.toText(state.get("huiHuaId"));
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
        this.out1 = (Boolean) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
    }
}
