package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.GenerateCombatPlanRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：生成作战计划（方圆过程原名：生成作战计划；宿主对象：作战计划生成智能体）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "GFrbZ5S88IaxcXiB7iw",
        zhName = "生成作战计划",
        kind = "PROCESS_TASK"
)
public final class CombatPlanGenerateAgentGenerateCombatPlanProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：作战计划生成智能体）
     */
    private final CombatPlanGenerateAgentEntity self;

    /**
     * 非空输入形参：会话记录管理
     */
    private SessionRecordManagerEntity sessionRecordManager;

    /**
     * 非空输入形参：作战命令结果
     */
    private String zuoZhanMingLingResult;

    /**
     * 输出形参：作战计划生成过程
     */
    private String combatPlanGenerateProcedure;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 输出形参：作战计划
     */
    private String combatPlan;

    /**
     * 非空输入形参：补充内容
     */
    private String buChongContent;

    /**
     * 输出形参：智能筹划态势地图
     */
    private SmartPlanningSituationMapEntity smartPlanningSituationMap;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final GenerateCombatPlanRuntimeBO frame = new GenerateCombatPlanRuntimeBO();

    public CombatPlanGenerateAgentGenerateCombatPlanProcessTask(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, SessionRecordManagerEntity sessionRecordManager,
            String zuoZhanMingLingResult, String combatPlanGenerateProcedure, String huiHuaId,
            String combatPlan, String buChongContent,
            SmartPlanningSituationMapEntity smartPlanningSituationMap) {
        super(ctx, self, "dv:designView_SQ1zjnPyPr9sSJUi3Jo", "生成作战计划", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 生成作战计划");
        this.self = self;
        this.sessionRecordManager = sessionRecordManager;
        this.zuoZhanMingLingResult = zuoZhanMingLingResult;
        this.combatPlanGenerateProcedure = combatPlanGenerateProcedure;
        this.huiHuaId = huiHuaId;
        this.combatPlan = combatPlan;
        this.buChongContent = buChongContent;
        this.smartPlanningSituationMap = smartPlanningSituationMap;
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

    private void setZuoZhanMingLingResult(String value) {
        this.zuoZhanMingLingResult = value;
    }

    /**
     * 非空输入形参：作战命令结果
     */
    public String getZuoZhanMingLingResult() {
        return this.zuoZhanMingLingResult;
    }

    private void setCombatPlanGenerateProcedure(String value) {
        this.combatPlanGenerateProcedure = value;
    }

    /**
     * 输出形参：作战计划生成过程
     */
    public String getCombatPlanGenerateProcedure() {
        return this.combatPlanGenerateProcedure;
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

    private void setCombatPlan(String value) {
        this.combatPlan = value;
    }

    /**
     * 输出形参：作战计划
     */
    public String getCombatPlan() {
        return this.combatPlan;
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

    private void setSmartPlanningSituationMap(SmartPlanningSituationMapEntity value) {
        this.smartPlanningSituationMap = value;
    }

    /**
     * 输出形参：智能筹划态势地图
     */
    public SmartPlanningSituationMapEntity getSmartPlanningSituationMap() {
        return this.smartPlanningSituationMap;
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
                fireLineProbe("gcJHF00BsF7TpahVYxM");
                // 清空（assignment.clear） a = 作战计划生成过程; 写出: a → 作战计划生成过程;
                this.combatPlanGenerateProcedure = "";
            }
            case 1 -> {
                fireLineProbe("VKKjd6o5Ai246gXqFdI");
                // 清空（assignment.clear） a = 作战计划; 写出: a → 作战计划;
                this.combatPlan = "";
            }
            case 2 -> {
                fireLineProbe("7ebd07ef6d0140c896d6f36005c20195");
                // 调用瞬时子过程：非空判断 文本值 = 补充内容;
                frame.setChild2(new CombatPlanGenerateAgentNonKongJudgeProcessTask(ctx, self, this.buChongContent, false));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("tY3ekvE7STZteHDKXDc");
                // 拼接文本（text.splicingText） 文本1 = 作战命令结果; 文本2 = 数据获取流程; 文本3 = 作战计划提示; 写出: 结果文本 → 输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("9052661489bf4ab39b0b6aaf02c26f29");
                // 拼接文本（text.splicingText） 文本1 = 补充内容; 文本2 = 作战计划补充提示; 写出: 结果文本 → 输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("5947a22e2ea44c8a9d0d1b9eb2fa8d23");
                // 调用瞬时子过程：创建会话记录 问题 = 输入内容;
                frame.setChild5(new SessionRecordManagerCreateSessionRecordProcessTask(ctx, this.sessionRecordManager, frame.getShuRuContent(), null));
                if (!spawnOrRun(5, frame.getChild5())) return false;
            }
            case 6 -> {
                fireLineProbe("c3d1b97ee16a4f2892d1ec61bad2c400");
                // 调用瞬时子过程：进入会话生成状态
                frame.setChild6(new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, this.sessionRecordManager, null));
                if (!spawnOrRun(6, frame.getChild6())) return false;
            }
            case 7 -> {
                fireLineProbe("vFZHBjYETSMXge50AIH");
                // 调用耗时子过程：发送消息 会话id = 会话id; 请求文字 = 输入内容;
                frame.setChild7(new AgentServiceFaSongXiaoXiProcessTask(ctx, frame.getAgentService(), frame.getShuRuContent(), "", "", this.huiHuaId, "", "", "", 0L, "", "", "", false));
                if (!spawnOrRun(7, frame.getChild7())) return false;
            }
            case 8 -> {
                fireLineProbe("7e551bfdb8eb4829b3f51369d7d02f46");
                // 调用耗时子过程：保存作战计划数据 会话id = 会话id;
                if (!spawnOrRun(8, new SaveCombatPlanShuJuProcessTask(ctx, this.huiHuaId))) return false;
            }
            case 9 -> {
                fireLineProbe("8b336dd9c16641b3818ff2f34e2eaf46");
                // 调用瞬时子过程：更新会话过程内容 生成过程内容 = 作战计划生成过程;
                frame.setChild9(new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, this.sessionRecordManager, null, this.combatPlanGenerateProcedure));
                if (!spawnOrRun(9, frame.getChild9())) return false;
            }
            case 10 -> {
                fireLineProbe("CfkuRTJOtP4gJZ36w7T");
                // 调用瞬时子过程：过滤数据类型 数据类型 = 数据类型;
                frame.setChild10(new CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask(ctx, self, frame.getShuJuType(), false));
                if (!spawnOrRun(10, frame.getChild10())) return false;
            }
            case 11 -> {
                fireLineProbe("e1ea3700a48945dfab9e93d59e494d1f");
                // 拼接文本（text.splicingText） 文本1 = 作战计划生成过程; 文本2 = 作战计划内容; 写出: 结果文本 → 作战计划生成过程;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut11(r);
            }
            case 12 -> {
                fireLineProbe("074ad1ed2b9141aead4888aae4608a24");
                // 赋值（assignment.assign） a = 当前作战计划标识; 写出: b → 智能筹划态势地图.指定作战计划标识;
                long v0 = 1L;
                long r = v0;
                frame.setOut12(r);
            }
            case 13 -> {
                fireLineProbe("ibMM0EZ9v0Q0YM5NueM");
                // 等于（compare.eq） a = 数据类型; b = 结果文本;
                String v0 = frame.getShuJuType();
                String v1 = "done";
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut13(r);
            }
            case 14 -> {
                fireLineProbe("w3JXpsSuxz0quN036YQ");
                // 赋值（assignment.assign） a = 作战计划内容; 写出: b → 作战计划;
                String v0 = frame.getCombatPlanContent();
                String r = v0;
                frame.setOut14(r);
            }
            case 15 -> {
                fireLineProbe("d8c96d6435464ae7a8ab44f41335c42b");
                // 调用瞬时子过程：完成会话记录 生成结果内容 = 作战计划;
                frame.setChild15(new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, this.sessionRecordManager, null, this.combatPlan));
                if (!spawnOrRun(15, frame.getChild15())) return false;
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
                frame.setShuRuContent(frame.getOut3());
                activate(5);
            }
            case 4 -> {
                frame.setShuRuContent(frame.getOut4());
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
                // 回写：作战计划内容 ← 发送消息.内容
                frame.setCombatPlanContent(frame.getChild7().getContent());
            }
            case 8 -> {
            }
            case 9 -> {
                // 回写：当前会话记录 ← 更新会话过程内容.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild9().getCurrentSessionRecord());
                activate(12);
            }
            case 10 -> {
                if (!(frame.getChild10().getGuoLv())) {
                    activate(11);
                }
            }
            case 11 -> {
                this.combatPlanGenerateProcedure = frame.getOut11();
                activate(9);
            }
            case 12 -> {
                this.smartPlanningSituationMap.setZhiDingCombatPlanIdentifier(frame.getOut12(), ctx);
            }
            case 13 -> {
                if (frame.getOut13()) {
                    activate(14);
                }
            }
            case 14 -> {
                this.combatPlan = frame.getOut14();
                activate(8);
                activate(15);
            }
            case 15 -> {
                // 回写：当前会话记录 ← 完成会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild15().getCurrentSessionRecord());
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
        slots.put("zuoZhanMingLingResult", GromaValues.encode(this.zuoZhanMingLingResult));
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("buChongContent", GromaValues.encode(this.buChongContent));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.sessionRecordManager = (SessionRecordManagerEntity) GromaValues.decode(slots.get("sessionRecordManager"), ctx);
        this.zuoZhanMingLingResult = GromaValues.toText(slots.get("zuoZhanMingLingResult"));
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        this.buChongContent = GromaValues.toText(slots.get("buChongContent"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((CombatPlanGenerateAgentNonKongJudgeProcessTask) child);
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
        if (pc == 9) {
            frame.setChild9((SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask) child);
        }
        if (pc == 10) {
            frame.setChild10((CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask) child);
        }
        if (pc == 15) {
            frame.setChild15((SessionRecordManagerWanChengSessionRecordProcessTask) child);
        }
    }
}
