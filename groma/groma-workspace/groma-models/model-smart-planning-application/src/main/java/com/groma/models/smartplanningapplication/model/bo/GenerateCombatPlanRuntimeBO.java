package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatPlanGenerateAgentNonKongJudgeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import java.lang.Boolean;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：生成作战计划）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "GFrbZ5S88IaxcXiB7iw#bo",
        zhName = "生成作战计划运行帧",
        kind = "RUNTIME_BO"
)
public final class GenerateCombatPlanRuntimeBO {
    /**
     * 局部量（方圆原名：数据获取流程）
     */
    private String shuJuFetchLiuCheng = "###### 第一步 获取对应库的语义\n"
            + "   1.通过funhub,使用获取筹划语义，获取筹划补充语义数据.\n"
            + "   \n"
            + " ###### 第二步 获取所需单元数据\n"
            + "   1.通过funhub,使用获取筹划资源数据工具，来查询所需单元数据，根据筹划补充语义，来查询态势信息表中的数据，需要名称、经度、纬度、类型字段，相同名称的可以合并为一条. 编写对应的SQL查询语句作为工具 获取态势数据 中查询语句参数的数值. 查询出来的数据作为基地坐标信息.\n"
            + "   2.案例SQL\n"
            + "    SELECT DISTINCT \n"
            + "    `名称` AS 基地, \n"
            + "    `经度`, \n"
            + "    `纬度`\n"
            + "FROM tablename\n"
            + "WHERE `类型` = '机场';\n"
            + "\n"
            + " ###### 第三步 获取飞机实例信息\n"
            + "   1.通过funhub,使用获取筹划资源数据工具，来查询所需单元数据，根据筹划补充语义，来查询态势信息表中的数据，需要名称、经度、纬度、类型字段，相同名称的可以合并为一条. 编写对应的SQL查询语句作为工具 获取态势数据.\n"
            + "   2.案例SQL\n"
            + "    SELECT DISTINCT \n"
            + "    `名称`,\n"
            + "    `实例名称`,\n"
            + "    `阵营`,\n"
            + "    `经度`,\n"
            + "    `纬度`,\n"
            + "    `所属单元信息`\n"
            + "FROM tablename;";

    /**
     * 局部量（方圆原名：输入内容）
     */
    private String shuRuContent = "";

    /**
     * 局部量（方圆原名：当前会话记录）
     */
    private SessionRecordEntity currentSessionRecord = null;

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
     * 局部量（方圆原名：作战计划内容）
     */
    private String combatPlanContent = "";

    /**
     * 局部量（方圆原名：作战计划补充提示）
     */
    private String combatPlanBuChongTiShi = "##### 提示词\n"
            + "   1.最后输出的应该是修改指定的内容之后，最新的整个作战计划结果.";

    /**
     * 子过程句柄：非空判断
     */
    private CombatPlanGenerateAgentNonKongJudgeProcessTask child2;

    /**
     * 节点输出：拼接文本
     */
    private String out3;

    /**
     * 节点输出：拼接文本
     */
    private String out4;

    /**
     * 子过程句柄：创建会话记录
     */
    private SessionRecordManagerCreateSessionRecordProcessTask child5;

    /**
     * 子过程句柄：进入会话生成状态
     */
    private SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask child6;

    /**
     * 子过程句柄：发送消息
     */
    private AgentServiceFaSongXiaoXiProcessTask child7;

    /**
     * 子过程句柄：更新会话过程内容
     */
    private SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask child9;

    /**
     * 子过程句柄：过滤数据类型
     */
    private CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask child10;

    /**
     * 节点输出：拼接文本
     */
    private String out11;

    /**
     * 节点输出：赋值
     */
    private Long out12;

    /**
     * 节点输出：等于
     */
    private Boolean out13;

    /**
     * 节点输出：赋值
     */
    private String out14;

    /**
     * 子过程句柄：完成会话记录
     */
    private SessionRecordManagerWanChengSessionRecordProcessTask child15;

    /**
     * 局部量：数据获取流程
     */
    public String getShuJuFetchLiuCheng() {
        return this.shuJuFetchLiuCheng;
    }

    public void setShuJuFetchLiuCheng(String value) {
        this.shuJuFetchLiuCheng = value;
    }

    /**
     * 局部量：输入内容
     */
    public String getShuRuContent() {
        return this.shuRuContent;
    }

    public void setShuRuContent(String value) {
        this.shuRuContent = value;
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
     * 局部量：作战计划内容
     */
    public String getCombatPlanContent() {
        return this.combatPlanContent;
    }

    public void setCombatPlanContent(String value) {
        this.combatPlanContent = value;
    }

    /**
     * 局部量：作战计划补充提示
     */
    public String getCombatPlanBuChongTiShi() {
        return this.combatPlanBuChongTiShi;
    }

    public void setCombatPlanBuChongTiShi(String value) {
        this.combatPlanBuChongTiShi = value;
    }

    /**
     * 子过程句柄：非空判断
     */
    public CombatPlanGenerateAgentNonKongJudgeProcessTask getChild2() {
        return this.child2;
    }

    public void setChild2(CombatPlanGenerateAgentNonKongJudgeProcessTask value) {
        this.child2 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut3() {
        return this.out3;
    }

    public void setOut3(String value) {
        this.out3 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut4() {
        return this.out4;
    }

    public void setOut4(String value) {
        this.out4 = value;
    }

    /**
     * 子过程句柄：创建会话记录
     */
    public SessionRecordManagerCreateSessionRecordProcessTask getChild5() {
        return this.child5;
    }

    public void setChild5(SessionRecordManagerCreateSessionRecordProcessTask value) {
        this.child5 = value;
    }

    /**
     * 子过程句柄：进入会话生成状态
     */
    public SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask getChild6() {
        return this.child6;
    }

    public void setChild6(SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask value) {
        this.child6 = value;
    }

    /**
     * 子过程句柄：发送消息
     */
    public AgentServiceFaSongXiaoXiProcessTask getChild7() {
        return this.child7;
    }

    public void setChild7(AgentServiceFaSongXiaoXiProcessTask value) {
        this.child7 = value;
    }

    /**
     * 子过程句柄：更新会话过程内容
     */
    public SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask getChild9() {
        return this.child9;
    }

    public void setChild9(SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask value) {
        this.child9 = value;
    }

    /**
     * 子过程句柄：过滤数据类型
     */
    public CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask getChild10() {
        return this.child10;
    }

    public void setChild10(CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask value) {
        this.child10 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut11() {
        return this.out11;
    }

    public void setOut11(String value) {
        this.out11 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Long getOut12() {
        return this.out12;
    }

    public void setOut12(Long value) {
        this.out12 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut13() {
        return this.out13;
    }

    public void setOut13(Boolean value) {
        this.out13 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut14() {
        return this.out14;
    }

    public void setOut14(String value) {
        this.out14 = value;
    }

    /**
     * 子过程句柄：完成会话记录
     */
    public SessionRecordManagerWanChengSessionRecordProcessTask getChild15() {
        return this.child15;
    }

    public void setChild15(SessionRecordManagerWanChengSessionRecordProcessTask value) {
        this.child15 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("shuJuFetchLiuCheng", GromaValues.encode(this.shuJuFetchLiuCheng));
        state.put("shuRuContent", GromaValues.encode(this.shuRuContent));
        state.put("currentSessionRecord", GromaValues.encode(this.currentSessionRecord));
        state.put("agentService", GromaValues.encode(this.agentService));
        state.put("shuJuType", GromaValues.encode(this.shuJuType));
        state.put("batchNo", GromaValues.encode(this.batchNo));
        state.put("combatPlanContent", GromaValues.encode(this.combatPlanContent));
        state.put("combatPlanBuChongTiShi", GromaValues.encode(this.combatPlanBuChongTiShi));
        state.put("child2", this.child2 == null ? "" : this.child2.getProcessInstanceId());
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("child5", this.child5 == null ? "" : this.child5.getProcessInstanceId());
        state.put("child6", this.child6 == null ? "" : this.child6.getProcessInstanceId());
        state.put("child7", this.child7 == null ? "" : this.child7.getProcessInstanceId());
        state.put("child9", this.child9 == null ? "" : this.child9.getProcessInstanceId());
        state.put("child10", this.child10 == null ? "" : this.child10.getProcessInstanceId());
        state.put("out11", GromaValues.encode(this.out11));
        state.put("out12", GromaValues.encode(this.out12));
        state.put("out13", GromaValues.encode(this.out13));
        state.put("out14", GromaValues.encode(this.out14));
        state.put("child15", this.child15 == null ? "" : this.child15.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.shuJuFetchLiuCheng = state.get("shuJuFetchLiuCheng") == null ? null : GromaValues.toText(state.get("shuJuFetchLiuCheng"));
        this.shuRuContent = state.get("shuRuContent") == null ? null : GromaValues.toText(state.get("shuRuContent"));
        this.currentSessionRecord = (SessionRecordEntity) GromaValues.decode(state.get("currentSessionRecord"), ctx);
        this.agentService = (AgentfwEntity) GromaValues.decode(state.get("agentService"), ctx);
        this.shuJuType = state.get("shuJuType") == null ? null : GromaValues.toText(state.get("shuJuType"));
        this.batchNo = (long) GromaValues.decode(state.get("batchNo"), ctx);
        this.combatPlanContent = state.get("combatPlanContent") == null ? null : GromaValues.toText(state.get("combatPlanContent"));
        this.combatPlanBuChongTiShi = state.get("combatPlanBuChongTiShi") == null ? null : GromaValues.toText(state.get("combatPlanBuChongTiShi"));
        this.out3 = state.get("out3") == null ? null : GromaValues.toText(state.get("out3"));
        this.out4 = state.get("out4") == null ? null : GromaValues.toText(state.get("out4"));
        this.out11 = state.get("out11") == null ? null : GromaValues.toText(state.get("out11"));
        this.out12 = (Long) GromaValues.decode(state.get("out12"), ctx);
        this.out13 = (Boolean) GromaValues.decode(state.get("out13"), ctx);
        this.out14 = state.get("out14") == null ? null : GromaValues.toText(state.get("out14"));
    }
}
