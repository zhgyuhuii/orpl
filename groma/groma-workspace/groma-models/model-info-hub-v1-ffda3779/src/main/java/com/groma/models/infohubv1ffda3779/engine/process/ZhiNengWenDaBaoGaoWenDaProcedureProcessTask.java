package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.WenDaProcedureRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：问答过程（方圆过程原名：问答过程；宿主对象：智能问答报告）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "53c80ba586574cf3a7e3f0a34a7d0d66",
        zhName = "问答过程",
        kind = "PROCESS_TASK"
)
public final class ZhiNengWenDaBaoGaoWenDaProcedureProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能问答报告）
     */
    private final ZhiNengWenDaBaoGaoEntity self;

    /**
     * 非空输入形参：会话记录管理1
     */
    private SessionRecordManagerEntity sessionRecordManager1;

    /**
     * 非空输入形参：会话ID
     */
    private String huiHuaId;

    /**
     * 非空输入形参：用户问题
     */
    private String yongHuWenTi;

    /**
     * 非空输入形参：提示词
     */
    private String tiShiCi;

    /**
     * 输出形参：思考过程
     */
    private String siKaoProcedure;

    /**
     * 输出形参：问答结果
     */
    private String wenDaResult;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final WenDaProcedureRuntimeBO frame = new WenDaProcedureRuntimeBO();

    public ZhiNengWenDaBaoGaoWenDaProcedureProcessTask(GromaWorldContext ctx,
            ZhiNengWenDaBaoGaoEntity self, SessionRecordManagerEntity sessionRecordManager1,
            String huiHuaId, String yongHuWenTi, String tiShiCi, String siKaoProcedure,
            String wenDaResult) {
        super(ctx, self, "dv:designView_357bc5115e4a42d9b0ed2a294bb422ac", "问答过程", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 问答过程");
        this.self = self;
        this.sessionRecordManager1 = sessionRecordManager1;
        this.huiHuaId = huiHuaId;
        this.yongHuWenTi = yongHuWenTi;
        this.tiShiCi = tiShiCi;
        this.siKaoProcedure = siKaoProcedure;
        this.wenDaResult = wenDaResult;
    }

    private void setSessionRecordManager1(SessionRecordManagerEntity value) {
        this.sessionRecordManager1 = value;
    }

    /**
     * 非空输入形参：会话记录管理1
     */
    public SessionRecordManagerEntity getSessionRecordManager1() {
        return this.sessionRecordManager1;
    }

    private void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    /**
     * 非空输入形参：会话ID
     */
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    private void setYongHuWenTi(String value) {
        this.yongHuWenTi = value;
    }

    /**
     * 非空输入形参：用户问题
     */
    public String getYongHuWenTi() {
        return this.yongHuWenTi;
    }

    private void setTiShiCi(String value) {
        this.tiShiCi = value;
    }

    /**
     * 非空输入形参：提示词
     */
    public String getTiShiCi() {
        return this.tiShiCi;
    }

    private void setSiKaoProcedure(String value) {
        this.siKaoProcedure = value;
    }

    /**
     * 输出形参：思考过程
     */
    public String getSiKaoProcedure() {
        return this.siKaoProcedure;
    }

    private void setWenDaResult(String value) {
        this.wenDaResult = value;
    }

    /**
     * 输出形参：问答结果
     */
    public String getWenDaResult() {
        return this.wenDaResult;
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
                fireLineProbe("ceabdd59c1bb4998843dd2069072b570");
                // 等于（compare.eq） a = 会话ID; b = 定值1c79e61840d448239da5174a6f5f3c24;
                String v0 = this.huiHuaId;
                String v1 = "";
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("ea000bd6c5144134a63e89405ad3cd62");
                // 调用瞬时子过程：创建会话
                frame.setChild1(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(1, frame.getChild1())) return false;
            }
            case 2 -> {
                fireLineProbe("739aa5748e62447d8ff3abb8c3cdb191");
                // 拼接文本（text.splicingText） 文本1 = 用户问题; 文本2 = 提示词; 写出: 结果文本 → 最后输入内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("c9656b1e123840c08b171b8f4abc8f1d");
                // 赋值（assignment.assign） a = 创建会话.sessionId; 写出: b → 会话ID;
                String v0 = frame.getChild1().getSessionId();
                String r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("261bc1f9aa8c4ee99b6e20aeb0a3e792");
                // 调用瞬时子过程：创建会话记录 问题 = 用户问题;
                frame.setChild4(new SessionRecordManagerCreateSessionRecordProcessTask(ctx, this.sessionRecordManager1, this.yongHuWenTi, null));
                if (!spawnOrRun(4, frame.getChild4())) return false;
            }
            case 5 -> {
                fireLineProbe("7d34d3adff2b4725bd9c4500ab08ed95");
                // 调用瞬时子过程：进入会话生成状态
                frame.setChild5(new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, this.sessionRecordManager1, null));
                if (!spawnOrRun(5, frame.getChild5())) return false;
            }
            case 6 -> {
                fireLineProbe("8a3887998f9d4b2dbde74a84502be169");
                // 判空（isNull.isNull） a = 问答结果;
                String v0 = this.wenDaResult;
                boolean r = v0 == null;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("4c46974d3c614ba8b187624b32a4983b");
                // 判空（isNull.isNull） a = 思考过程;
                String v0 = this.siKaoProcedure;
                boolean r = v0 == null;
                frame.setOut7(r);
            }
            case 8 -> {
                fireLineProbe("79060cc681984a23b7d2e2cb152aad56");
                // 调用耗时子过程：发送消息 会话id = 会话ID; 请求文字 = 最后输入内容;
                frame.setChild8(new InfoHubAgentServiceFaSongXiaoXiProcessTask2(ctx, frame.getInfoHubAgentService1(), frame.getZuiHouShuRuContent(), this.huiHuaId, "", "", false, "", "", 0L, "", "", "", ""));
                if (!spawnOrRun(8, frame.getChild8())) return false;
            }
            case 9 -> {
                fireLineProbe("8bad4033619441e182880f5b8548f24f");
                // 清空（assignment.clear） a = 问答结果; 写出: a → 问答结果;
                this.wenDaResult = "";
            }
            case 10 -> {
                fireLineProbe("c3f502a898a64482aff806553954f5ef");
                // 清空（assignment.clear） a = 思考过程; 写出: a → 思考过程;
                this.siKaoProcedure = "";
            }
            case 11 -> {
                fireLineProbe("5a399cfea0dd4d3898eef0a80d39ed63");
                // 调用瞬时子过程：完成会话记录 生成结果内容 = 问答结果;
                frame.setChild11(new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, this.sessionRecordManager1, null, this.wenDaResult));
                if (!spawnOrRun(11, frame.getChild11())) return false;
            }
            case 12 -> {
                fireLineProbe("6cc119eb0ae04736b7fa8608ae7831ef");
                // 调用瞬时子过程：更新会话过程内容 生成过程内容 = 思考过程;
                frame.setChild12(new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, this.sessionRecordManager1, null, this.siKaoProcedure));
                if (!spawnOrRun(12, frame.getChild12())) return false;
            }
            case 13 -> {
                fireLineProbe("477a42828b9d4d39925c87ed9384d577");
                // 拼接文本（text.splicingText） 文本1 = 思考过程; 文本2 = 分析内容; 写出: 结果文本 → 思考过程;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut13(r);
            }
            case 14 -> {
                fireLineProbe("ad13399522024e4a92d2b5d30c184628");
                // 等于（compare.eq） a = 输出数据类型; b = 对比结果类型;
                String v0 = frame.getShuChuShuJuType();
                String v1 = "text";
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut14(r);
            }
            case 15 -> {
                fireLineProbe("9c393a788570453895071cf3d00ce82c");
                // 拼接文本（text.splicingText） 文本1 = 问答结果; 文本2 = 分析内容; 写出: 结果文本 → 问答结果;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut15(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                if (frame.getOut0()) {
                    activate(1);
                }
                if (!(frame.getOut0())) {
                    activate(2);
                }
            }
            case 1 -> {
                activate(3);
                activate(2);
            }
            case 2 -> {
                frame.setZuiHouShuRuContent(frame.getOut2());
                activate(4);
            }
            case 3 -> {
                this.huiHuaId = String.valueOf(frame.getOut3());
            }
            case 4 -> {
                // 回写：当前会话记录 ← 创建会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild4().getCurrentSessionRecord());
                activate(5);
                activate(6);
                activate(7);
            }
            case 5 -> {
                // 回写：当前会话记录 ← 进入会话生成状态.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild5().getCurrentSessionRecord());
                activate(8);
            }
            case 6 -> {
                if (!(frame.getOut6())) {
                    activate(9);
                }
            }
            case 7 -> {
                if (!(frame.getOut7())) {
                    activate(10);
                }
            }
            case 8 -> {
                // 回写：批次号 ← 发送消息.批次号
                frame.setBatchNo(frame.getChild8().getBatchNo());
                // 回写：输出数据类型 ← 发送消息.数据类型
                frame.setShuChuShuJuType(frame.getChild8().getShuJuType());
                // 回写：分析内容 ← 发送消息.内容
                frame.setAnalyzeContent(frame.getChild8().getContent());
                activate(11);
            }
            case 9 -> {
            }
            case 10 -> {
            }
            case 11 -> {
                // 回写：当前会话记录 ← 完成会话记录.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild11().getCurrentSessionRecord());
            }
            case 12 -> {
                // 回写：当前会话记录 ← 更新会话过程内容.当前会话记录
                frame.setCurrentSessionRecord(frame.getChild12().getCurrentSessionRecord());
            }
            case 13 -> {
                this.siKaoProcedure = frame.getOut13();
                activate(12);
            }
            case 14 -> {
                if (!(frame.getOut14())) {
                    activate(13);
                }
                if (frame.getOut14()) {
                    activate(15);
                }
            }
            case 15 -> {
                this.wenDaResult = frame.getOut15();
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.sessionRecordManager1 == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("sessionRecordManager1", GromaValues.encode(this.sessionRecordManager1));
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("yongHuWenTi", GromaValues.encode(this.yongHuWenTi));
        slots.put("tiShiCi", GromaValues.encode(this.tiShiCi));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.sessionRecordManager1 = (SessionRecordManagerEntity) GromaValues.decode(slots.get("sessionRecordManager1"), ctx);
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        this.yongHuWenTi = GromaValues.toText(slots.get("yongHuWenTi"));
        this.tiShiCi = GromaValues.toText(slots.get("tiShiCi"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 1) {
            frame.setChild1((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
        if (pc == 4) {
            frame.setChild4((SessionRecordManagerCreateSessionRecordProcessTask) child);
        }
        if (pc == 5) {
            frame.setChild5((SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask) child);
        }
        if (pc == 8) {
            frame.setChild8((InfoHubAgentServiceFaSongXiaoXiProcessTask2) child);
        }
        if (pc == 11) {
            frame.setChild11((SessionRecordManagerWanChengSessionRecordProcessTask) child);
        }
        if (pc == 12) {
            frame.setChild12((SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask) child);
        }
    }
}
