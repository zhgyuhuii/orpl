package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.ZhiNengGenerateScenarioConfigRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：智能生成想定配置（方圆过程原名：智能生成想定配置；宿主对象：想定配置生成智能体）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "YzjlbNNR3MJuuOext8I",
        zhName = "智能生成想定配置",
        kind = "PROCESS_TASK"
)
public final class ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：想定配置生成智能体）
     */
    private final ScenarioConfigGenerateAgentEntity self;

    /**
     * 非空输入形参：会话记录管理
     */
    private SessionRecordManagerEntity sessionRecordManager;

    /**
     * 非空输入形参：作战计划
     */
    private String combatPlan;

    /**
     * 输出形参：输出内容
     */
    private String shuChuContent;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 输出形参：想定配置结果
     */
    private String scenarioConfigResult;

    /**
     * 非空输入形参：补充内容
     */
    private String buChongContent;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ZhiNengGenerateScenarioConfigRuntimeBO frame = new ZhiNengGenerateScenarioConfigRuntimeBO();

    public ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask(
            GromaWorldContext ctx, ScenarioConfigGenerateAgentEntity self,
            SessionRecordManagerEntity sessionRecordManager, String combatPlan,
            String shuChuContent, String huiHuaId, String scenarioConfigResult,
            String buChongContent) {
        super(ctx, self, "dv:designView_l3jOsN5UyZboKvv4CEn", "智能生成想定配置", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 智能生成想定配置");
        this.self = self;
        this.sessionRecordManager = sessionRecordManager;
        this.combatPlan = combatPlan;
        this.shuChuContent = shuChuContent;
        this.huiHuaId = huiHuaId;
        this.scenarioConfigResult = scenarioConfigResult;
        this.buChongContent = buChongContent;
    }

    private void setSessionRecordManager(SessionRecordManagerEntity value) {
        this.sessionRecordManager = value;
    }

    /**
     * 非空输入形参：会话记录管理
     */
    public SessionRecordManagerEntity getSessionRecordManager() {
        return this.sessionRecordManager;
    }

    private void setCombatPlan(String value) {
        this.combatPlan = value;
    }

    /**
     * 非空输入形参：作战计划
     */
    public String getCombatPlan() {
        return this.combatPlan;
    }

    private void setShuChuContent(String value) {
        this.shuChuContent = value;
    }

    /**
     * 输出形参：输出内容
     */
    public String getShuChuContent() {
        return this.shuChuContent;
    }

    private void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    /**
     * 非空输入形参：会话id
     */
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    private void setScenarioConfigResult(String value) {
        this.scenarioConfigResult = value;
    }

    /**
     * 输出形参：想定配置结果
     */
    public String getScenarioConfigResult() {
        return this.scenarioConfigResult;
    }

    private void setBuChongContent(String value) {
        this.buChongContent = value;
    }

    /**
     * 非空输入形参：补充内容
     */
    public String getBuChongContent() {
        return this.buChongContent;
    }

    @Override
    protected boolean hasFlow() {
        return true;
    }

    @Override
    protected int[] entryNodes() {
        return new int[] {0};
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("5d2c6a5003994844b613506058946306");
                // 清空（assignment.clear） a = 想定配置结果; 写出: a → 想定配置结果;
                this.scenarioConfigResult = "";
            }
            case 1 -> {
                fireLineProbe("71cd12c609bc48e29f8e2aa51c47933b");
                // 调用瞬时子过程：非空判断 文本值 = 补充内容;
                frame.setChild1(new ScenarioConfigGenerateAgentNonKongJudgeProcessTask(ctx, self, this.buChongContent, false));
                if (!spawnOrRun(1, frame.getChild1())) return false;
            }
            case 2 -> {
                fireLineProbe("HjCRpw5QE7uEkMbwnCV");
                // 拼接文本（text.splicingText） 文本1 = 作战计划; 文本2 = 数据获取流程; 文本3 = 想定生成提示; 写出: 结果文本 → 输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("5e0fd754a3e84540a0458ecc7c830247");
                // 拼接文本（text.splicingText） 文本1 = 补充内容; 文本2 = 想定生成补充提示; 写出: 结果文本 → 输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("4d5dcb79974949a7b503a7be22a58f26");
                // 调用瞬时子过程：创建会话记录 问题 = 输入内容;
                frame.setChild4(new SessionRecordManagerCreateSessionRecordProcessTask(ctx, this.sessionRecordManager, frame.getShuRuContent(), null));
                if (!spawnOrRun(4, frame.getChild4())) return false;
            }
            case 5 -> {
                fireLineProbe("ff0f34251703410c99ade55bff53bf88");
                // 调用瞬时子过程：进入会话生成状态
                frame.setChild5(new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, this.sessionRecordManager, null));
                if (!spawnOrRun(5, frame.getChild5())) return false;
            }
            case 6 -> {
                fireLineProbe("lkiacUhJLFy2PkllBlq");
                // 调用耗时子过程：发送消息 会话id = 会话id; 请求文字 = 输入内容;
                frame.setChild6(new AgentServiceFaSongXiaoXiProcessTask(ctx, frame.getAgentService(), frame.getShuRuContent(), "", "", this.huiHuaId, "", "", "", 0L, "", "", "", false));
                if (!spawnOrRun(6, frame.getChild6())) return false;
            }
            case 7 -> {
                fireLineProbe("73462b2b56fe4e709f9b8aa3ab4ae55e");
                // 调用瞬时子过程：过滤数据类型 数据类型 = 数据类型;
                frame.setChild7(new ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask(ctx, self, frame.getShuJuType(), false));
                if (!spawnOrRun(7, frame.getChild7())) return false;
            }
            case 8 -> {
                fireLineProbe("1dd5428fbbaa4878987eb24a1349d4b5");
                // 拼接文本（text.splicingText） 文本1 = 输出内容; 文本2 = 生成配置内容; 写出: 结果文本 → 输出内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut8(r);
            }
            case 9 -> {
                fireLineProbe("cq9YWQUSHefIlIqRcc3");
                // 等于（compare.eq） a = 数据类型; b = 结束文本;
                String v0 = frame.getShuJuType();
                String v1 = "done";
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut9(r);
            }
            case 10 -> {
                fireLineProbe("NeCxKqfeWj9dnxfTDBC");
                // 赋值（assignment.assign） a = 生成配置内容; 写出: b → 想定配置结果;
                String v0 = frame.getGeneratePeiZhiContent();
                String r = v0;
                frame.setOut10(r);
            }
            case 11 -> {
                fireLineProbe("5bcd0e853fd14686a286a2892e320073");
                // 调用瞬时子过程：更新会话过程内容 生成过程内容 = 输出内容;
                frame.setChild11(new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, this.sessionRecordManager, null, this.shuChuContent));
                if (!spawnOrRun(11, frame.getChild11())) return false;
            }
            case 12 -> {
                fireLineProbe("ee8c7ef809594dc1b24996b7258ca19a");
                // 调用瞬时子过程：完成会话记录 生成结果内容 = 想定配置结果;
                frame.setChild12(new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, this.sessionRecordManager, null, this.scenarioConfigResult));
                if (!spawnOrRun(12, frame.getChild12())) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                activate(1);
            }
            case 1 -> {
                if (frame.getChild1().getJudgeResult()) {
                    activate(2);
                }
                if (!(frame.getChild1().getJudgeResult())) {
                    activate(3);
                }
            }
            case 2 -> {
                frame.setShuRuContent(frame.getOut2());
                activate(4);
            }
            case 3 -> {
                frame.setShuRuContent(frame.getOut3());
                activate(4);
            }
            case 4 -> {
                // 回写：当前会话记录 ← 创建会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild4().getCurrentSessionRecord());
                activate(5);
            }
            case 5 -> {
                // 回写：当前会话记录 ← 进入会话生成状态.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild5().getCurrentSessionRecord());
                activate(6);
            }
            case 6 -> {
                // 回写：数据类型 ← 发送消息.数据类型
                frame.setShuJuType(frame.getChild6().getShuJuType());
                // 回写：批次号 ← 发送消息.批次号
                frame.setBatchNo(frame.getChild6().getBatchNo());
                // 回写：生成配置内容 ← 发送消息.内容
                frame.setGeneratePeiZhiContent(frame.getChild6().getContent());
            }
            case 7 -> {
                if (!(frame.getChild7().getGuoLv())) {
                    activate(8);
                }
            }
            case 8 -> {
                this.shuChuContent = frame.getOut8();
                activate(11);
            }
            case 9 -> {
                if (frame.getOut9()) {
                    activate(10);
                }
            }
            case 10 -> {
                this.scenarioConfigResult = frame.getOut10();
                activate(12);
            }
            case 11 -> {
                // 回写：当前会话记录 ← 更新会话过程内容.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild11().getCurrentSessionRecord());
            }
            case 12 -> {
                // 回写：当前会话记录 ← 完成会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild12().getCurrentSessionRecord());
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("sessionRecordManager", GromaValues.encode(this.sessionRecordManager));
        slots.put("combatPlan", GromaValues.encode(this.combatPlan));
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("buChongContent", GromaValues.encode(this.buChongContent));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.sessionRecordManager = (SessionRecordManagerEntity) GromaValues.decode(slots.get("sessionRecordManager"), ctx);
        this.combatPlan = GromaValues.toText(slots.get("combatPlan"));
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        this.buChongContent = GromaValues.toText(slots.get("buChongContent"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 1) {
            frame.setChild1((ScenarioConfigGenerateAgentNonKongJudgeProcessTask) child);
        }
        if (pc == 4) {
            frame.setChild4((SessionRecordManagerCreateSessionRecordProcessTask) child);
        }
        if (pc == 5) {
            frame.setChild5((SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask) child);
        }
        if (pc == 6) {
            frame.setChild6((AgentServiceFaSongXiaoXiProcessTask) child);
        }
        if (pc == 7) {
            frame.setChild7((ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask) child);
        }
        if (pc == 11) {
            frame.setChild11((SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask) child);
        }
        if (pc == 12) {
            frame.setChild12((SessionRecordManagerWanChengSessionRecordProcessTask) child);
        }
    }
}
