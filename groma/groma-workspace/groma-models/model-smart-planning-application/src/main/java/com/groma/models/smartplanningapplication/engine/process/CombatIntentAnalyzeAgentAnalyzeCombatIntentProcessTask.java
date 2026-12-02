package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.AnalyzeCombatIntentRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：分析作战意图（方圆过程原名：分析作战意图；宿主对象：作战意图分析智能体）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "CtlGDPMSyLoYo7ljKpc",
        zhName = "分析作战意图",
        kind = "PROCESS_TASK"
)
public final class CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：作战意图分析智能体）
     */
    private final CombatIntentAnalyzeAgentEntity self;

    /**
     * 非空输入形参：会话记录管理
     */
    private SessionRecordManagerEntity sessionRecordManager;

    /**
     * 非空输入形参：问题内容
     */
    private String wenTiContent;

    /**
     * 非空输入形参：补充内容
     */
    private String buChongContent;

    /**
     * 输出形参：作战意图分析过程
     */
    private String combatIntentAnalyzeProcedure;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 输出形参：作战意图结果
     */
    private String combatIntentResult;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final AnalyzeCombatIntentRuntimeBO frame = new AnalyzeCombatIntentRuntimeBO();

    public CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask(GromaWorldContext ctx,
            CombatIntentAnalyzeAgentEntity self, SessionRecordManagerEntity sessionRecordManager,
            String wenTiContent, String buChongContent, String combatIntentAnalyzeProcedure,
            String huiHuaId, String combatIntentResult) {
        super(ctx, self, "dv:designView_sStKqPkGbf4cJ21HM2Y", "分析作战意图", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 分析作战意图");
        this.self = self;
        this.sessionRecordManager = sessionRecordManager;
        this.wenTiContent = wenTiContent;
        this.buChongContent = buChongContent;
        this.combatIntentAnalyzeProcedure = combatIntentAnalyzeProcedure;
        this.huiHuaId = huiHuaId;
        this.combatIntentResult = combatIntentResult;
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

    private void setWenTiContent(String value) {
        this.wenTiContent = value;
    }

    /**
     * 非空输入形参：问题内容
     */
    public String getWenTiContent() {
        return this.wenTiContent;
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

    private void setCombatIntentAnalyzeProcedure(String value) {
        this.combatIntentAnalyzeProcedure = value;
    }

    /**
     * 输出形参：作战意图分析过程
     */
    public String getCombatIntentAnalyzeProcedure() {
        return this.combatIntentAnalyzeProcedure;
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

    private void setCombatIntentResult(String value) {
        this.combatIntentResult = value;
    }

    /**
     * 输出形参：作战意图结果
     */
    public String getCombatIntentResult() {
        return this.combatIntentResult;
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
                fireLineProbe("yCTbwRJpeCVlvsUJfyb");
                // 清空（assignment.clear） a = 作战意图分析过程; 写出: a → 作战意图分析过程;
                this.combatIntentAnalyzeProcedure = "";
            }
            case 1 -> {
                fireLineProbe("Tqyub7Esx8l2RJYN7tC");
                // 清空（assignment.clear） a = 作战意图结果; 写出: a → 作战意图结果;
                this.combatIntentResult = "";
            }
            case 2 -> {
                fireLineProbe("79d671c3a5554b0fab82ef675c5a5a2f");
                // 调用瞬时子过程：非空判断 文本值 = 补充内容;
                frame.setChild2(new CombatIntentAnalyzeAgentNonKongJudgeProcessTask(ctx, self, this.buChongContent, false));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("VljKeIV3jY8XqzstDLh");
                // 拼接文本（text.splicingText） 文本1 = 问题内容; 文本2 = 数据获取流程; 文本3 = 作战命令提示; 写出: 结果文本 → 最后输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("aac47ed2b1434b05ad6f0ce121f6feda");
                // 拼接文本（text.splicingText） 文本1 = 补充内容; 文本2 = 补充提示; 写出: 结果文本 → 最后输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("4ea72cda73f94eedb2a7b47234569cb5");
                // 调用瞬时子过程：创建会话记录 问题 = 最后输入内容;
                frame.setChild5(new SessionRecordManagerCreateSessionRecordProcessTask(ctx, this.sessionRecordManager, frame.getZuiHouShuRuContent(), null));
                if (!spawnOrRun(5, frame.getChild5())) return false;
            }
            case 6 -> {
                fireLineProbe("52278aa6cec34f188e4f21e272652c4b");
                // 调用瞬时子过程：进入会话生成状态
                frame.setChild6(new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, this.sessionRecordManager, null));
                if (!spawnOrRun(6, frame.getChild6())) return false;
            }
            case 7 -> {
                fireLineProbe("UzDnQkMEe8kVwqZTssQ");
                // 调用耗时子过程：发送消息 会话id = 会话id; 请求文字 = 最后输入内容;
                frame.setChild7(new AgentServiceFaSongXiaoXiProcessTask(ctx, frame.getAgentService(), frame.getZuiHouShuRuContent(), "", "", this.huiHuaId, "", "", "", 0L, "", "", "", false));
                if (!spawnOrRun(7, frame.getChild7())) return false;
            }
            case 8 -> {
                fireLineProbe("bef616931b5342eab3c995cd78119487");
                // 调用瞬时子过程：更新会话过程内容 生成过程内容 = 作战意图分析过程;
                frame.setChild8(new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, this.sessionRecordManager, null, this.combatIntentAnalyzeProcedure));
                if (!spawnOrRun(8, frame.getChild8())) return false;
            }
            case 9 -> {
                fireLineProbe("2beQmTY07MA9oT4ey70");
                // 调用瞬时子过程：过滤数据类型 数据类型 = 数据类型;
                frame.setChild9(new CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask(ctx, self, frame.getShuJuType(), false));
                if (!spawnOrRun(9, frame.getChild9())) return false;
            }
            case 10 -> {
                fireLineProbe("d19a2787f3ba44b081b31a153e34274d");
                // 拼接文本（text.splicingText） 文本1 = 作战意图分析过程; 文本2 = 作战命令内容; 写出: 结果文本 → 作战意图分析过程;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut10(r);
            }
            case 11 -> {
                fireLineProbe("fduL32WkRryTE6mgoD9");
                // 等于（compare.eq） a = 数据类型; b = 输出文本类型;
                String v0 = frame.getShuJuType();
                String v1 = "done";
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut11(r);
            }
            case 12 -> {
                fireLineProbe("BA2xaZHnlT7O9O4rvCn");
                // 赋值（assignment.assign） a = 作战命令内容; 写出: b → 作战意图结果;
                String v0 = frame.getZuoZhanMingLingContent();
                String r = v0;
                frame.setOut12(r);
            }
            case 13 -> {
                fireLineProbe("e8a809a9dd614674bd249fffc14c79f7");
                // 调用瞬时子过程：完成会话记录 生成结果内容 = 作战意图结果;
                frame.setChild13(new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, this.sessionRecordManager, null, this.combatIntentResult));
                if (!spawnOrRun(13, frame.getChild13())) return false;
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
                activate(2);
            }
            case 2 -> {
                if (frame.getChild2().getJudgeResult()) {
                    activate(3);
                }
                if (!(frame.getChild2().getJudgeResult())) {
                    activate(4);
                }
            }
            case 3 -> {
                frame.setZuiHouShuRuContent(frame.getOut3());
                activate(5);
            }
            case 4 -> {
                frame.setZuiHouShuRuContent(frame.getOut4());
                activate(5);
            }
            case 5 -> {
                // 回写：当前会话记录 ← 创建会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild5().getCurrentSessionRecord());
                activate(6);
            }
            case 6 -> {
                // 回写：当前会话记录 ← 进入会话生成状态.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild6().getCurrentSessionRecord());
                activate(7);
            }
            case 7 -> {
                // 回写：数据类型 ← 发送消息.数据类型
                frame.setShuJuType(frame.getChild7().getShuJuType());
                // 回写：批次号 ← 发送消息.批次号
                frame.setBatchNo(frame.getChild7().getBatchNo());
                // 回写：作战命令内容 ← 发送消息.内容
                frame.setZuoZhanMingLingContent(frame.getChild7().getContent());
            }
            case 8 -> {
                // 回写：当前会话记录 ← 更新会话过程内容.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild8().getCurrentSessionRecord());
            }
            case 9 -> {
                if (!(frame.getChild9().getGuoLv())) {
                    activate(10);
                }
            }
            case 10 -> {
                this.combatIntentAnalyzeProcedure = frame.getOut10();
                activate(8);
            }
            case 11 -> {
                if (frame.getOut11()) {
                    activate(12);
                }
            }
            case 12 -> {
                this.combatIntentResult = frame.getOut12();
                activate(13);
            }
            case 13 -> {
                // 回写：当前会话记录 ← 完成会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild13().getCurrentSessionRecord());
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
        slots.put("wenTiContent", GromaValues.encode(this.wenTiContent));
        slots.put("buChongContent", GromaValues.encode(this.buChongContent));
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.sessionRecordManager = (SessionRecordManagerEntity) GromaValues.decode(slots.get("sessionRecordManager"), ctx);
        this.wenTiContent = GromaValues.toText(slots.get("wenTiContent"));
        this.buChongContent = GromaValues.toText(slots.get("buChongContent"));
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((CombatIntentAnalyzeAgentNonKongJudgeProcessTask) child);
        }
        if (pc == 5) {
            frame.setChild5((SessionRecordManagerCreateSessionRecordProcessTask) child);
        }
        if (pc == 6) {
            frame.setChild6((SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask) child);
        }
        if (pc == 7) {
            frame.setChild7((AgentServiceFaSongXiaoXiProcessTask) child);
        }
        if (pc == 8) {
            frame.setChild8((SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask) child);
        }
        if (pc == 9) {
            frame.setChild9((CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask) child);
        }
        if (pc == 13) {
            frame.setChild13((SessionRecordManagerWanChengSessionRecordProcessTask) child);
        }
    }
}
