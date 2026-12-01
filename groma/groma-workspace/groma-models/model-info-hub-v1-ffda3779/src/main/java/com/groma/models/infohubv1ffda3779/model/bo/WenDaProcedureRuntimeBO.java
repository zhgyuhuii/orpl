package com.groma.models.infohubv1ffda3779.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity;
import com.groma.models.infohubv1ffda3779.model.entity.XhagentfwEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：问答过程）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "53c80ba586574cf3a7e3f0a34a7d0d66#bo",
        zhName = "问答过程运行帧",
        kind = "RUNTIME_BO"
)
public final class WenDaProcedureRuntimeBO {
    /**
     * 局部量（方圆原名：讯汇agent服务1）
     */
    private XhagentfwEntity infoHubAgentService1 = null;

    /**
     * 局部量（方圆原名：当前会话记录）
     */
    private SessionRecordEntity currentSessionRecord = null;

    /**
     * 局部量（方圆原名：最后输入内容）
     */
    private String zuiHouShuRuContent = "";

    /**
     * 局部量（方圆原名：批次号）
     */
    private long batchNo = 0L;

    /**
     * 局部量（方圆原名：输出数据类型）
     */
    private String shuChuShuJuType = "";

    /**
     * 局部量（方圆原名：分析内容）
     */
    private String analyzeContent = "";

    /**
     * 节点输出：等于
     */
    private Boolean out0;

    /**
     * 子过程句柄：创建会话
     */
    private InfoHubAgentServiceCreateHuiHuaProcessTask child1;

    /**
     * 节点输出：拼接文本
     */
    private String out2;

    /**
     * 节点输出：赋值
     */
    private Object out3;

    /**
     * 子过程句柄：创建会话记录
     */
    private SessionRecordManagerCreateSessionRecordProcessTask child4;

    /**
     * 子过程句柄：进入会话生成状态
     */
    private SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask child5;

    /**
     * 节点输出：判空
     */
    private Boolean out6;

    /**
     * 节点输出：判空
     */
    private Boolean out7;

    /**
     * 子过程句柄：发送消息
     */
    private InfoHubAgentServiceFaSongXiaoXiProcessTask2 child8;

    /**
     * 子过程句柄：完成会话记录
     */
    private SessionRecordManagerWanChengSessionRecordProcessTask child11;

    /**
     * 子过程句柄：更新会话过程内容
     */
    private SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask child12;

    /**
     * 节点输出：拼接文本
     */
    private String out13;

    /**
     * 节点输出：等于
     */
    private Boolean out14;

    /**
     * 节点输出：拼接文本
     */
    private String out15;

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
     * 局部量：当前会话记录
     */
    public SessionRecordEntity getCurrentSessionRecord() {
        return this.currentSessionRecord;
    }

    public void setCurrentSessionRecord(SessionRecordEntity value) {
        this.currentSessionRecord = value;
    }

    /**
     * 局部量：最后输入内容
     */
    public String getZuiHouShuRuContent() {
        return this.zuiHouShuRuContent;
    }

    public void setZuiHouShuRuContent(String value) {
        this.zuiHouShuRuContent = value;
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
     * 局部量：输出数据类型
     */
    public String getShuChuShuJuType() {
        return this.shuChuShuJuType;
    }

    public void setShuChuShuJuType(String value) {
        this.shuChuShuJuType = value;
    }

    /**
     * 局部量：分析内容
     */
    public String getAnalyzeContent() {
        return this.analyzeContent;
    }

    public void setAnalyzeContent(String value) {
        this.analyzeContent = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut0() {
        return this.out0;
    }

    public void setOut0(Boolean value) {
        this.out0 = value;
    }

    /**
     * 子过程句柄：创建会话
     */
    public InfoHubAgentServiceCreateHuiHuaProcessTask getChild1() {
        return this.child1;
    }

    public void setChild1(InfoHubAgentServiceCreateHuiHuaProcessTask value) {
        this.child1 = value;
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
     * 节点输出：赋值
     */
    public Object getOut3() {
        return this.out3;
    }

    public void setOut3(Object value) {
        this.out3 = value;
    }

    /**
     * 子过程句柄：创建会话记录
     */
    public SessionRecordManagerCreateSessionRecordProcessTask getChild4() {
        return this.child4;
    }

    public void setChild4(SessionRecordManagerCreateSessionRecordProcessTask value) {
        this.child4 = value;
    }

    /**
     * 子过程句柄：进入会话生成状态
     */
    public SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask getChild5() {
        return this.child5;
    }

    public void setChild5(SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask value) {
        this.child5 = value;
    }

    /**
     * 节点输出：判空
     */
    public Boolean getOut6() {
        return this.out6;
    }

    public void setOut6(Boolean value) {
        this.out6 = value;
    }

    /**
     * 节点输出：判空
     */
    public Boolean getOut7() {
        return this.out7;
    }

    public void setOut7(Boolean value) {
        this.out7 = value;
    }

    /**
     * 子过程句柄：发送消息
     */
    public InfoHubAgentServiceFaSongXiaoXiProcessTask2 getChild8() {
        return this.child8;
    }

    public void setChild8(InfoHubAgentServiceFaSongXiaoXiProcessTask2 value) {
        this.child8 = value;
    }

    /**
     * 子过程句柄：完成会话记录
     */
    public SessionRecordManagerWanChengSessionRecordProcessTask getChild11() {
        return this.child11;
    }

    public void setChild11(SessionRecordManagerWanChengSessionRecordProcessTask value) {
        this.child11 = value;
    }

    /**
     * 子过程句柄：更新会话过程内容
     */
    public SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask getChild12() {
        return this.child12;
    }

    public void setChild12(SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask value) {
        this.child12 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut13() {
        return this.out13;
    }

    public void setOut13(String value) {
        this.out13 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut14() {
        return this.out14;
    }

    public void setOut14(Boolean value) {
        this.out14 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut15() {
        return this.out15;
    }

    public void setOut15(String value) {
        this.out15 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("infoHubAgentService1", GromaValues.encode(this.infoHubAgentService1));
        state.put("currentSessionRecord", GromaValues.encode(this.currentSessionRecord));
        state.put("zuiHouShuRuContent", GromaValues.encode(this.zuiHouShuRuContent));
        state.put("batchNo", GromaValues.encode(this.batchNo));
        state.put("shuChuShuJuType", GromaValues.encode(this.shuChuShuJuType));
        state.put("analyzeContent", GromaValues.encode(this.analyzeContent));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("child1", this.child1 == null ? "" : this.child1.getProcessInstanceId());
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("child4", this.child4 == null ? "" : this.child4.getProcessInstanceId());
        state.put("child5", this.child5 == null ? "" : this.child5.getProcessInstanceId());
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        state.put("child8", this.child8 == null ? "" : this.child8.getProcessInstanceId());
        state.put("child11", this.child11 == null ? "" : this.child11.getProcessInstanceId());
        state.put("child12", this.child12 == null ? "" : this.child12.getProcessInstanceId());
        state.put("out13", GromaValues.encode(this.out13));
        state.put("out14", GromaValues.encode(this.out14));
        state.put("out15", GromaValues.encode(this.out15));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.infoHubAgentService1 = (XhagentfwEntity) GromaValues.decode(state.get("infoHubAgentService1"), ctx);
        this.currentSessionRecord = (SessionRecordEntity) GromaValues.decode(state.get("currentSessionRecord"), ctx);
        this.zuiHouShuRuContent = state.get("zuiHouShuRuContent") == null ? null : GromaValues.toText(state.get("zuiHouShuRuContent"));
        this.batchNo = (long) GromaValues.decode(state.get("batchNo"), ctx);
        this.shuChuShuJuType = state.get("shuChuShuJuType") == null ? null : GromaValues.toText(state.get("shuChuShuJuType"));
        this.analyzeContent = state.get("analyzeContent") == null ? null : GromaValues.toText(state.get("analyzeContent"));
        this.out0 = (Boolean) GromaValues.decode(state.get("out0"), ctx);
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
        this.out3 = (Object) GromaValues.decode(state.get("out3"), ctx);
        this.out6 = (Boolean) GromaValues.decode(state.get("out6"), ctx);
        this.out7 = (Boolean) GromaValues.decode(state.get("out7"), ctx);
        this.out13 = state.get("out13") == null ? null : GromaValues.toText(state.get("out13"));
        this.out14 = (Boolean) GromaValues.decode(state.get("out14"), ctx);
        this.out15 = state.get("out15") == null ? null : GromaValues.toText(state.get("out15"));
    }
}
