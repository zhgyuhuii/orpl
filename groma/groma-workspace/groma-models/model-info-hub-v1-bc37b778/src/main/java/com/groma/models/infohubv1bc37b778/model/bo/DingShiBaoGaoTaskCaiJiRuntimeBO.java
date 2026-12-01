package com.groma.models.infohubv1bc37b778.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.engine.process.ChaXunDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask2;
import com.groma.models.infohubv1bc37b778.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1bc37b778.model.entity.Xhagentfw2Entity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：定时报告任务采集）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "89239b5ad30343b6b852aaf17b670f03#bo",
        zhName = "定时报告任务采集运行帧",
        kind = "RUNTIME_BO"
)
public final class DingShiBaoGaoTaskCaiJiRuntimeBO {
    /**
     * 局部量（方圆原名：循环标识）
     */
    private long xunHuanIdentifier = 1L;

    /**
     * 局部量（方圆原名：定时报告任务1）
     */
    private List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1 = new java.util.ArrayList<>(16);

    /**
     * 局部量（方圆原名：循环是否结束）
     */
    private boolean xunHuanShiFouEnd = false;

    /**
     * 局部量（方圆原名：定时报告任务2）
     */
    private DingShiBaoGaoTaskEntity dingShiBaoGaoTask2 = null;

    /**
     * 局部量（方圆原名：讯汇agent服务2）
     */
    private Xhagentfw2Entity infoHubAgentService2 = null;

    /**
     * 局部量（方圆原名：会话ID）
     */
    private String huiHuaId = "";

    /**
     * 子过程句柄：查询定期报告任务
     */
    private ChaXunDingQiBaoGaoTaskProcessTask child0;

    /**
     * 节点输出：大于等于
     */
    private Boolean out1;

    /**
     * 节点输出：小于等于
     */
    private Boolean out2;

    /**
     * 节点输出：按标识取元素
     */
    private DingShiBaoGaoTaskEntity out3;

    /**
     * 子过程句柄：创建会话
     */
    private InfoHubAgentServiceCreateHuiHuaProcessTask2 child6;

    /**
     * 节点输出：对象转文本
     */
    private String out7;

    /**
     * 子过程句柄：发送消息
     */
    private InfoHubAgentServiceFaSongXiaoXiProcessTask child8;

    /**
     * 节点输出：拼接文本
     */
    private String out9;

    /**
     * 局部量：循环标识
     */
    public long getXunHuanIdentifier() {
        return this.xunHuanIdentifier;
    }

    public void setXunHuanIdentifier(long value) {
        this.xunHuanIdentifier = value;
    }

    /**
     * 局部量：定时报告任务1
     */
    public List<DingShiBaoGaoTaskEntity> getDingShiBaoGaoTask1() {
        return this.dingShiBaoGaoTask1;
    }

    public void setDingShiBaoGaoTask1(List<DingShiBaoGaoTaskEntity> value) {
        this.dingShiBaoGaoTask1 = value;
    }

    /**
     * 局部量：循环是否结束
     */
    public boolean getXunHuanShiFouEnd() {
        return this.xunHuanShiFouEnd;
    }

    public void setXunHuanShiFouEnd(boolean value) {
        this.xunHuanShiFouEnd = value;
    }

    /**
     * 局部量：定时报告任务2
     */
    public DingShiBaoGaoTaskEntity getDingShiBaoGaoTask2() {
        return this.dingShiBaoGaoTask2;
    }

    public void setDingShiBaoGaoTask2(DingShiBaoGaoTaskEntity value) {
        this.dingShiBaoGaoTask2 = value;
    }

    /**
     * 局部量：讯汇agent服务2
     */
    public Xhagentfw2Entity getInfoHubAgentService2() {
        return this.infoHubAgentService2;
    }

    public void setInfoHubAgentService2(Xhagentfw2Entity value) {
        this.infoHubAgentService2 = value;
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
     * 子过程句柄：查询定期报告任务
     */
    public ChaXunDingQiBaoGaoTaskProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(ChaXunDingQiBaoGaoTaskProcessTask value) {
        this.child0 = value;
    }

    /**
     * 节点输出：大于等于
     */
    public Boolean getOut1() {
        return this.out1;
    }

    public void setOut1(Boolean value) {
        this.out1 = value;
    }

    /**
     * 节点输出：小于等于
     */
    public Boolean getOut2() {
        return this.out2;
    }

    public void setOut2(Boolean value) {
        this.out2 = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public DingShiBaoGaoTaskEntity getOut3() {
        return this.out3;
    }

    public void setOut3(DingShiBaoGaoTaskEntity value) {
        this.out3 = value;
    }

    /**
     * 子过程句柄：创建会话
     */
    public InfoHubAgentServiceCreateHuiHuaProcessTask2 getChild6() {
        return this.child6;
    }

    public void setChild6(InfoHubAgentServiceCreateHuiHuaProcessTask2 value) {
        this.child6 = value;
    }

    /**
     * 节点输出：对象转文本
     */
    public String getOut7() {
        return this.out7;
    }

    public void setOut7(String value) {
        this.out7 = value;
    }

    /**
     * 子过程句柄：发送消息
     */
    public InfoHubAgentServiceFaSongXiaoXiProcessTask getChild8() {
        return this.child8;
    }

    public void setChild8(InfoHubAgentServiceFaSongXiaoXiProcessTask value) {
        this.child8 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut9() {
        return this.out9;
    }

    public void setOut9(String value) {
        this.out9 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("xunHuanIdentifier", GromaValues.encode(this.xunHuanIdentifier));
        state.put("dingShiBaoGaoTask1", GromaValues.encode(this.dingShiBaoGaoTask1));
        state.put("xunHuanShiFouEnd", GromaValues.encode(this.xunHuanShiFouEnd));
        state.put("dingShiBaoGaoTask2", GromaValues.encode(this.dingShiBaoGaoTask2));
        state.put("infoHubAgentService2", GromaValues.encode(this.infoHubAgentService2));
        state.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("child6", this.child6 == null ? "" : this.child6.getProcessInstanceId());
        state.put("out7", GromaValues.encode(this.out7));
        state.put("child8", this.child8 == null ? "" : this.child8.getProcessInstanceId());
        state.put("out9", GromaValues.encode(this.out9));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.xunHuanIdentifier = (long) GromaValues.decode(state.get("xunHuanIdentifier"), ctx);
        this.dingShiBaoGaoTask1 = (List<DingShiBaoGaoTaskEntity>) GromaValues.decode(state.get("dingShiBaoGaoTask1"), ctx);
        this.xunHuanShiFouEnd = (boolean) GromaValues.decode(state.get("xunHuanShiFouEnd"), ctx);
        this.dingShiBaoGaoTask2 = (DingShiBaoGaoTaskEntity) GromaValues.decode(state.get("dingShiBaoGaoTask2"), ctx);
        this.infoHubAgentService2 = (Xhagentfw2Entity) GromaValues.decode(state.get("infoHubAgentService2"), ctx);
        this.huiHuaId = state.get("huiHuaId") == null ? null : GromaValues.toText(state.get("huiHuaId"));
        this.out1 = (Boolean) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (Boolean) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (DingShiBaoGaoTaskEntity) GromaValues.decode(state.get("out3"), ctx);
        this.out7 = state.get("out7") == null ? null : GromaValues.toText(state.get("out7"));
        this.out9 = state.get("out9") == null ? null : GromaValues.toText(state.get("out9"));
    }
}
