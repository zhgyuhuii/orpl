package com.groma.models.xunhuiv1bc37b778.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.xunhuiv1bc37b778.engine.process.XunHuiAgentServiceCreateHuiHuaProcessTask;
import com.groma.models.xunhuiv1bc37b778.model.entity.XhagentfwEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：修改专题模板配置数据）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "4086ccc066e347348b2399843991f29f#bo",
        zhName = "修改专题模板配置数据运行帧",
        kind = "RUNTIME_BO"
)
public final class XiuGaiZhuanTiMoBanPeiZhiShuJuRuntimeBO {
    /**
     * 局部量（方圆原名：讯汇agent服务1）
     */
    private XhagentfwEntity xunHuiAgentService1 = null;

    /**
     * 局部量（方圆原名：会话ID）
     */
    private String huiHuaId = "";

    /**
     * 节点输出：对象转文本
     */
    private String out0;

    /**
     * 节点输出：拼接文本
     */
    private String out1;

    /**
     * 子过程句柄：创建会话
     */
    private XunHuiAgentServiceCreateHuiHuaProcessTask child2;

    /**
     * 局部量：讯汇agent服务1
     */
    public XhagentfwEntity getXunHuiAgentService1() {
        return this.xunHuiAgentService1;
    }

    public void setXunHuiAgentService1(XhagentfwEntity value) {
        this.xunHuiAgentService1 = value;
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
     * 节点输出：拼接文本
     */
    public String getOut1() {
        return this.out1;
    }

    public void setOut1(String value) {
        this.out1 = value;
    }

    /**
     * 子过程句柄：创建会话
     */
    public XunHuiAgentServiceCreateHuiHuaProcessTask getChild2() {
        return this.child2;
    }

    public void setChild2(XunHuiAgentServiceCreateHuiHuaProcessTask value) {
        this.child2 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("xunHuiAgentService1", GromaValues.encode(this.xunHuiAgentService1));
        state.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("child2", this.child2 == null ? "" : this.child2.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.xunHuiAgentService1 = (XhagentfwEntity) GromaValues.decode(state.get("xunHuiAgentService1"), ctx);
        this.huiHuaId = state.get("huiHuaId") == null ? null : GromaValues.toText(state.get("huiHuaId"));
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
        this.out1 = state.get("out1") == null ? null : GromaValues.toText(state.get("out1"));
    }
}
