package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.AiXiuGaiBaoGaoMoBanPeiZhiRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：AI修改报告模板配置（方圆过程原名：AI修改报告模板配置；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "472936f4182b4a5cbde7380b7db292b9",
        zhName = "AI修改报告模板配置",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 输出形参：问答结果
     */
    private String wenDaResult;

    /**
     * 非空输入形参：专题ID
     */
    private String zhuanTiId;

    /**
     * 输出形参：思考过程
     */
    private String siKaoProcedure;

    /**
     * 非空输入形参：专题名称
     */
    private String zhuanTiName;

    /**
     * 非空输入形参：会话ID
     */
    private String huiHuaId;

    /**
     * 非空输入形参：修改报告模板描述
     */
    private String xiuGaiBaoGaoMoBanMiaoShu;

    /**
     * 非空输入形参：会话记录管理1
     */
    private SessionRecordManagerEntity sessionRecordManager1;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final AiXiuGaiBaoGaoMoBanPeiZhiRuntimeBO frame = new AiXiuGaiBaoGaoMoBanPeiZhiRuntimeBO();

    public ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, String wenDaResult, String zhuanTiId, String siKaoProcedure,
            String zhuanTiName, String huiHuaId, String xiuGaiBaoGaoMoBanMiaoShu,
            SessionRecordManagerEntity sessionRecordManager1) {
        super(ctx, self, "dv:designView_75545d7b554e4cca9ec5493c513f9d67", "AI修改报告模板配置", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: AI修改报告模板配置");
        this.self = self;
        this.wenDaResult = wenDaResult;
        this.zhuanTiId = zhuanTiId;
        this.siKaoProcedure = siKaoProcedure;
        this.zhuanTiName = zhuanTiName;
        this.huiHuaId = huiHuaId;
        this.xiuGaiBaoGaoMoBanMiaoShu = xiuGaiBaoGaoMoBanMiaoShu;
        this.sessionRecordManager1 = sessionRecordManager1;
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

    private void setZhuanTiId(String value) {
        this.zhuanTiId = value;
    }

    /**
     * 非空输入形参：专题ID
     */
    public String getZhuanTiId() {
        return this.zhuanTiId;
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

    private void setZhuanTiName(String value) {
        this.zhuanTiName = value;
    }

    /**
     * 非空输入形参：专题名称
     */
    public String getZhuanTiName() {
        return this.zhuanTiName;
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

    private void setXiuGaiBaoGaoMoBanMiaoShu(String value) {
        this.xiuGaiBaoGaoMoBanMiaoShu = value;
    }

    /**
     * 非空输入形参：修改报告模板描述
     */
    public String getXiuGaiBaoGaoMoBanMiaoShu() {
        return this.xiuGaiBaoGaoMoBanMiaoShu;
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
                fireLineProbe("ca52747130a34f3daae405e86e8071e2");
                // 等于（compare.eq） a = 会话ID; b = 定值6b7b80c199a847efa83ef9cc089ca9b3;
                String v0 = this.huiHuaId;
                String v1 = "";
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("6039720933fd413a881df7f0960ece7f");
                // 拼接文本（text.splicingText） 文本1 = 定值d858bf7b62ab4ec7b7944a0d49ffe5d9; 文本2 = 专题ID; 文本3 = 定值c8eafb7bb93a4de6a4b3266554deb0a1;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
            }
            case 2 -> {
                fireLineProbe("e03da689e8564cd2851abf38a391f82f");
                // 调用耗时子过程：问答过程 会话ID = 会话ID; 会话记录管理1 = 会话记录管理1; 用户问题 = 修改报告模板描述; 提示词 = 拼接文本.结果文本;
                frame.setChild2(new ZhiNengWenDaBaoGaoWenDaProcedureProcessTask(ctx, frame.getZhiNengWenDaBaoGao1(), this.sessionRecordManager1, this.huiHuaId, this.xiuGaiBaoGaoMoBanMiaoShu, frame.getOut8(), "", ""));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("364a639a5fc749709a0c9b2016215be1");
                // 拼接文本（text.splicingText） 文本1 = 定值697562ba8ca944d193bf87259548d7d1; 文本2 = 专题ID; 文本3 = 定值22d16060f08f44e6b52af01c8709945e;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("2a97540ddcd94ac48028e8625de0ee09");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值0506d9ff68fa4cb0a545ebef386f9cd5; 文本3 = 专题名称;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("78d75d546a3949a9b96a1a46fec62ce2");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值7feb565d5200449d9d09c65279a695de; 文本3 = 定值e2790a0c75d049bab68dd2f95ee48007;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("502a389efd44493eb9bb9285b951561a");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = <缺失>; 文本3 = 定值b3b200631a9644cb9b63294c043d6e48;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("753d78642eb1458abbe93ce04ddab593");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值2c1aa2949d8a41a191c9007ca1fe4672; 文本3 = 修改报告模板描述;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut7(r);
            }
            case 8 -> {
                fireLineProbe("90a0797954264b189e03f47fed119fa4");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值ba6781dcecd248058b84acb2be2a3266; 文本3 = 定值0cfb4ed06cb149ee933e961065cf7572;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut8(r);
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
            }
            case 2 -> {
                // 回写：问答结果 ← 问答过程.问答结果
                this.wenDaResult = frame.getChild2().getWenDaResult();
                // 回写：思考过程 ← 问答过程.思考过程
                this.siKaoProcedure = frame.getChild2().getSiKaoProcedure();
            }
            case 3 -> {
                activate(4);
            }
            case 4 -> {
                activate(5);
            }
            case 5 -> {
                activate(6);
            }
            case 6 -> {
                activate(7);
            }
            case 7 -> {
                activate(8);
            }
            case 8 -> {
                activate(2);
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
        slots.put("zhuanTiId", GromaValues.encode(this.zhuanTiId));
        slots.put("zhuanTiName", GromaValues.encode(this.zhuanTiName));
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("xiuGaiBaoGaoMoBanMiaoShu", GromaValues.encode(this.xiuGaiBaoGaoMoBanMiaoShu));
        slots.put("sessionRecordManager1", GromaValues.encode(this.sessionRecordManager1));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhuanTiId = GromaValues.toText(slots.get("zhuanTiId"));
        this.zhuanTiName = GromaValues.toText(slots.get("zhuanTiName"));
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        this.xiuGaiBaoGaoMoBanMiaoShu = GromaValues.toText(slots.get("xiuGaiBaoGaoMoBanMiaoShu"));
        this.sessionRecordManager1 = (SessionRecordManagerEntity) GromaValues.decode(slots.get("sessionRecordManager1"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((ZhiNengWenDaBaoGaoWenDaProcedureProcessTask) child);
        }
    }
}
