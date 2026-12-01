package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.XiuGaiZhuanTiMoBanPeiZhiShuJuRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：修改专题模板配置数据（方圆过程原名：修改专题模板配置数据；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "4086ccc066e347348b2399843991f29f",
        zhName = "修改专题模板配置数据",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 非空输入形参：报告模板配置1
     */
    private BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1;

    /**
     * 非空输入形参：专题ID
     */
    private String zhuanTiId;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final XiuGaiZhuanTiMoBanPeiZhiShuJuRuntimeBO frame = new XiuGaiZhuanTiMoBanPeiZhiShuJuRuntimeBO();

    public ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1,
            String zhuanTiId) {
        super(ctx, self, "dv:designView_327a10734c424683bf9a81249881e3f0", "修改专题模板配置数据", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 修改专题模板配置数据");
        this.self = self;
        this.baoGaoMoBanPeiZhi1 = baoGaoMoBanPeiZhi1;
        this.zhuanTiId = zhuanTiId;
    }

    private void setBaoGaoMoBanPeiZhi1(BaoGaoMoBanPeiZhiReadOnly value) {
        this.baoGaoMoBanPeiZhi1 = value;
    }

    /**
     * 非空输入形参：报告模板配置1
     */
    public BaoGaoMoBanPeiZhiReadOnly getBaoGaoMoBanPeiZhi1() {
        return this.baoGaoMoBanPeiZhi1;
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
                fireLineProbe("210a33107b2f41ddad389eb5d9f654bd");
                // 对象转文本（text.objectToText） 对象 = 报告模板配置1; 是否展开下级对象 = 定值e319b82df7dd4784bc9cc10ffe881064; 展开级数 = 定值5fc7aa22e2bb479492d996921267c63c;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 1 -> {
                fireLineProbe("25a2063052db4a85aed715322d6d1c37");
                // 拼接文本（text.splicingText） 文本1 = 专题ID; 文本2 = 对象转文本.描述文本; 文本3 = 定值2de0b58c99984905b7b78a2b33413005;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("b43a3c606ecb4d45acabaa61619d9b54");
                // 调用瞬时子过程：创建会话
                frame.setChild2(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("bc8b70c776f14205abe0901632cf5e8b");
                // 调用耗时子过程：发送消息 会话id = 会话ID; 请求文字 = 拼接文本.结果文本;
                if (!spawnOrRun(3, new InfoHubAgentServiceFaSongXiaoXiProcessTask2(ctx, frame.getInfoHubAgentService1(), frame.getOut1(), frame.getHuiHuaId(), "", "", false, "", "", 0L, "", "", "", ""))) return false;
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
                // 回写：会话ID ← 创建会话.sessionId
                frame.setHuiHuaId(frame.getChild2().getSessionId());
                activate(3);
            }
            case 3 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.baoGaoMoBanPeiZhi1 == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("baoGaoMoBanPeiZhi1", GromaValues.encode(this.baoGaoMoBanPeiZhi1));
        slots.put("zhuanTiId", GromaValues.encode(this.zhuanTiId));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.baoGaoMoBanPeiZhi1 = (BaoGaoMoBanPeiZhiReadOnly) GromaValues.decode(slots.get("baoGaoMoBanPeiZhi1"), ctx);
        this.zhuanTiId = GromaValues.toText(slots.get("zhuanTiId"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
