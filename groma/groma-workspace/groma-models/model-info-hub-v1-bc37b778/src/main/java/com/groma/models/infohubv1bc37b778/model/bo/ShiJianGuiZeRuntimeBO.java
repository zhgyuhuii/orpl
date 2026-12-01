package com.groma.models.infohubv1bc37b778.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.engine.process.ChaXunShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask2;
import com.groma.models.infohubv1bc37b778.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1bc37b778.model.entity.Xhagentfw2Entity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：事件规则）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "d95a29a5efc84ad2a09f4a8834b44c93#bo",
        zhName = "事件规则运行帧",
        kind = "RUNTIME_BO"
)
public final class ShiJianGuiZeRuntimeBO {
    /**
     * 局部量（方圆原名：循环标识）
     */
    private long xunHuanIdentifier = 1L;

    /**
     * 局部量（方圆原名：事件推送规则1）
     */
    private List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1 = new java.util.ArrayList<>(16);

    /**
     * 局部量（方圆原名：循环结束判断）
     */
    private boolean xunHuanEndJudge = false;

    /**
     * 局部量（方圆原名：事件推送规则2）
     */
    private ShiJianTuiSongGuiZeEntity shiJianTuiSongGuiZe2 = null;

    /**
     * 局部量（方圆原名：讯汇agent服务1）
     */
    private Xhagentfw2Entity infoHubAgentService1 = null;

    /**
     * 局部量（方圆原名：会话ID）
     */
    private String huiHuaId = "";

    /**
     * 子过程句柄：查询事件推送规则
     */
    private ChaXunShiJianTuiSongGuiZeProcessTask child0;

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
    private ShiJianTuiSongGuiZeEntity out3;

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
     * 局部量：事件推送规则1
     */
    public List<ShiJianTuiSongGuiZeEntity> getShiJianTuiSongGuiZe1() {
        return this.shiJianTuiSongGuiZe1;
    }

    public void setShiJianTuiSongGuiZe1(List<ShiJianTuiSongGuiZeEntity> value) {
        this.shiJianTuiSongGuiZe1 = value;
    }

    /**
     * 局部量：循环结束判断
     */
    public boolean getXunHuanEndJudge() {
        return this.xunHuanEndJudge;
    }

    public void setXunHuanEndJudge(boolean value) {
        this.xunHuanEndJudge = value;
    }

    /**
     * 局部量：事件推送规则2
     */
    public ShiJianTuiSongGuiZeEntity getShiJianTuiSongGuiZe2() {
        return this.shiJianTuiSongGuiZe2;
    }

    public void setShiJianTuiSongGuiZe2(ShiJianTuiSongGuiZeEntity value) {
        this.shiJianTuiSongGuiZe2 = value;
    }

    /**
     * 局部量：讯汇agent服务1
     */
    public Xhagentfw2Entity getInfoHubAgentService1() {
        return this.infoHubAgentService1;
    }

    public void setInfoHubAgentService1(Xhagentfw2Entity value) {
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
     * 子过程句柄：查询事件推送规则
     */
    public ChaXunShiJianTuiSongGuiZeProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(ChaXunShiJianTuiSongGuiZeProcessTask value) {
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
    public ShiJianTuiSongGuiZeEntity getOut3() {
        return this.out3;
    }

    public void setOut3(ShiJianTuiSongGuiZeEntity value) {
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
        state.put("shiJianTuiSongGuiZe1", GromaValues.encode(this.shiJianTuiSongGuiZe1));
        state.put("xunHuanEndJudge", GromaValues.encode(this.xunHuanEndJudge));
        state.put("shiJianTuiSongGuiZe2", GromaValues.encode(this.shiJianTuiSongGuiZe2));
        state.put("infoHubAgentService1", GromaValues.encode(this.infoHubAgentService1));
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
        this.shiJianTuiSongGuiZe1 = (List<ShiJianTuiSongGuiZeEntity>) GromaValues.decode(state.get("shiJianTuiSongGuiZe1"), ctx);
        this.xunHuanEndJudge = (boolean) GromaValues.decode(state.get("xunHuanEndJudge"), ctx);
        this.shiJianTuiSongGuiZe2 = (ShiJianTuiSongGuiZeEntity) GromaValues.decode(state.get("shiJianTuiSongGuiZe2"), ctx);
        this.infoHubAgentService1 = (Xhagentfw2Entity) GromaValues.decode(state.get("infoHubAgentService1"), ctx);
        this.huiHuaId = state.get("huiHuaId") == null ? null : GromaValues.toText(state.get("huiHuaId"));
        this.out1 = (Boolean) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (Boolean) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (ShiJianTuiSongGuiZeEntity) GromaValues.decode(state.get("out3"), ctx);
        this.out7 = state.get("out7") == null ? null : GromaValues.toText(state.get("out7"));
        this.out9 = state.get("out9") == null ? null : GromaValues.toText(state.get("out9"));
    }
}
