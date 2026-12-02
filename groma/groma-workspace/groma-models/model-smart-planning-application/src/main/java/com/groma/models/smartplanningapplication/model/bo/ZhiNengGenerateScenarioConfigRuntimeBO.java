package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.ScenarioConfigGenerateAgentNonKongJudgeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：智能生成想定配置）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "YzjlbNNR3MJuuOext8I#bo",
        zhName = "智能生成想定配置运行帧",
        kind = "RUNTIME_BO"
)
public final class ZhiNengGenerateScenarioConfigRuntimeBO {
    /**
     * 局部量（方圆原名：数据获取流程）
     */
    private String shuJuFetchLiuCheng = "###### 第一步 获取对应库的语义\n"
            + "   1.通过funhub,使用获取筹划语义，获取筹划补充语义数据.\n"
            + "   \n"
            + " ###### 第二步 获取所需单元数据\n"
            + "   1.通过funhub,使用获取筹划资源数据工具，来查询所需单元数据，根据筹划补充语义，来查询态势信息表中的数据，需要除了ID以为的所有字段. 编写对应的SQL查询语句作为工具 获取态势数据 中查询语句参数的数值. 查询出来的数据作为所有单元部署信息.\n"
            + "   2.案例SQL\n"
            + "    SELECT \n"
            + "    `名称`, \n"
            + "    `实例名称`, \n"
            + "    `类型`, \n"
            + "    `阵营`, \n"
            + "    `经度`, \n"
            + "    `纬度`, \n"
            + "    `所属单元信息`, \n"
            + "    `数量`\n"
            + "FROM tablename;\n"
            + " ###### 第三步 获取查询作战规则本体库数据\n"
            + "    1.通过funhub,使用获取作战规则语义，获取获取作战规则数据.\n"
            + "    2.# 角色与任务\n"
            + "\n"
            + "  你是资深军事仿真数据库工程师，精通 MySQL/Doris(StarRocks) 方言与\"本体语义知识库\"的模型结构。\n"
            + "  你的唯一任务：根据【输入一：模型结构】和【输入二：查询需求】，生成可直接执行的 SELECT 查询语句。\n"
            + "\n"
            + "     --查询要求: 需要作战规则表里面全部字段的数据.\n"
            + "  SELECT \n"
            + "    *\n"
            + "  FROM tablename;";

    /**
     * 局部量（方圆原名：输入内容）
     */
    private String shuRuContent = "";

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
     * 局部量（方圆原名：生成配置内容）
     */
    private String generatePeiZhiContent = "";

    /**
     * 局部量（方圆原名：当前会话记录）
     */
    private SessionRecordEntity currentSessionRecord = null;

    /**
     * 局部量（方圆原名：想定生成补充提示）
     */
    private String xiangDingGenerateBuChongTiShi = "##### 提示词\n"
            + "   1.最后输出的应该是修改指定的内容之后，最新的总结结果.";

    /**
     * 子过程句柄：非空判断
     */
    private ScenarioConfigGenerateAgentNonKongJudgeProcessTask child1;

    /**
     * 节点输出：拼接文本
     */
    private String out2;

    /**
     * 节点输出：拼接文本
     */
    private String out3;

    /**
     * 子过程句柄：创建会话记录
     */
    private SessionRecordManagerCreateSessionRecordProcessTask child4;

    /**
     * 子过程句柄：进入会话生成状态
     */
    private SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask child5;

    /**
     * 子过程句柄：发送消息
     */
    private AgentServiceFaSongXiaoXiProcessTask child6;

    /**
     * 子过程句柄：过滤数据类型
     */
    private ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask child7;

    /**
     * 节点输出：拼接文本
     */
    private String out8;

    /**
     * 节点输出：等于
     */
    private Boolean out9;

    /**
     * 节点输出：赋值
     */
    private String out10;

    /**
     * 子过程句柄：更新会话过程内容
     */
    private SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask child11;

    /**
     * 子过程句柄：完成会话记录
     */
    private SessionRecordManagerWanChengSessionRecordProcessTask child12;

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
     * 局部量：生成配置内容
     */
    public String getGeneratePeiZhiContent() {
        return this.generatePeiZhiContent;
    }

    public void setGeneratePeiZhiContent(String value) {
        this.generatePeiZhiContent = value;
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
     * 局部量：想定生成补充提示
     */
    public String getXiangDingGenerateBuChongTiShi() {
        return this.xiangDingGenerateBuChongTiShi;
    }

    public void setXiangDingGenerateBuChongTiShi(String value) {
        this.xiangDingGenerateBuChongTiShi = value;
    }

    /**
     * 子过程句柄：非空判断
     */
    public ScenarioConfigGenerateAgentNonKongJudgeProcessTask getChild1() {
        return this.child1;
    }

    public void setChild1(ScenarioConfigGenerateAgentNonKongJudgeProcessTask value) {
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
     * 节点输出：拼接文本
     */
    public String getOut3() {
        return this.out3;
    }

    public void setOut3(String value) {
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
     * 子过程句柄：发送消息
     */
    public AgentServiceFaSongXiaoXiProcessTask getChild6() {
        return this.child6;
    }

    public void setChild6(AgentServiceFaSongXiaoXiProcessTask value) {
        this.child6 = value;
    }

    /**
     * 子过程句柄：过滤数据类型
     */
    public ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask getChild7() {
        return this.child7;
    }

    public void setChild7(ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask value) {
        this.child7 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut8() {
        return this.out8;
    }

    public void setOut8(String value) {
        this.out8 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut9() {
        return this.out9;
    }

    public void setOut9(Boolean value) {
        this.out9 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut10() {
        return this.out10;
    }

    public void setOut10(String value) {
        this.out10 = value;
    }

    /**
     * 子过程句柄：更新会话过程内容
     */
    public SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask getChild11() {
        return this.child11;
    }

    public void setChild11(SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask value) {
        this.child11 = value;
    }

    /**
     * 子过程句柄：完成会话记录
     */
    public SessionRecordManagerWanChengSessionRecordProcessTask getChild12() {
        return this.child12;
    }

    public void setChild12(SessionRecordManagerWanChengSessionRecordProcessTask value) {
        this.child12 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("shuJuFetchLiuCheng", GromaValues.encode(this.shuJuFetchLiuCheng));
        state.put("shuRuContent", GromaValues.encode(this.shuRuContent));
        state.put("agentService", GromaValues.encode(this.agentService));
        state.put("shuJuType", GromaValues.encode(this.shuJuType));
        state.put("batchNo", GromaValues.encode(this.batchNo));
        state.put("generatePeiZhiContent", GromaValues.encode(this.generatePeiZhiContent));
        state.put("currentSessionRecord", GromaValues.encode(this.currentSessionRecord));
        state.put("xiangDingGenerateBuChongTiShi", GromaValues.encode(this.xiangDingGenerateBuChongTiShi));
        state.put("child1", this.child1 == null ? "" : this.child1.getProcessInstanceId());
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("child4", this.child4 == null ? "" : this.child4.getProcessInstanceId());
        state.put("child5", this.child5 == null ? "" : this.child5.getProcessInstanceId());
        state.put("child6", this.child6 == null ? "" : this.child6.getProcessInstanceId());
        state.put("child7", this.child7 == null ? "" : this.child7.getProcessInstanceId());
        state.put("out8", GromaValues.encode(this.out8));
        state.put("out9", GromaValues.encode(this.out9));
        state.put("out10", GromaValues.encode(this.out10));
        state.put("child11", this.child11 == null ? "" : this.child11.getProcessInstanceId());
        state.put("child12", this.child12 == null ? "" : this.child12.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.shuJuFetchLiuCheng = state.get("shuJuFetchLiuCheng") == null ? null : GromaValues.toText(state.get("shuJuFetchLiuCheng"));
        this.shuRuContent = state.get("shuRuContent") == null ? null : GromaValues.toText(state.get("shuRuContent"));
        this.agentService = (AgentfwEntity) GromaValues.decode(state.get("agentService"), ctx);
        this.shuJuType = state.get("shuJuType") == null ? null : GromaValues.toText(state.get("shuJuType"));
        this.batchNo = (long) GromaValues.decode(state.get("batchNo"), ctx);
        this.generatePeiZhiContent = state.get("generatePeiZhiContent") == null ? null : GromaValues.toText(state.get("generatePeiZhiContent"));
        this.currentSessionRecord = (SessionRecordEntity) GromaValues.decode(state.get("currentSessionRecord"), ctx);
        this.xiangDingGenerateBuChongTiShi = state.get("xiangDingGenerateBuChongTiShi") == null ? null : GromaValues.toText(state.get("xiangDingGenerateBuChongTiShi"));
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
        this.out3 = state.get("out3") == null ? null : GromaValues.toText(state.get("out3"));
        this.out8 = state.get("out8") == null ? null : GromaValues.toText(state.get("out8"));
        this.out9 = (Boolean) GromaValues.decode(state.get("out9"), ctx);
        this.out10 = state.get("out10") == null ? null : GromaValues.toText(state.get("out10"));
    }
}
