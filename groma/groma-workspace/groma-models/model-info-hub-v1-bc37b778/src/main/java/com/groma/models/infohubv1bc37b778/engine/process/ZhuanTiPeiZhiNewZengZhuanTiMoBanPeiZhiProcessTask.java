package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.NewZengZhuanTiMoBanPeiZhiRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：新增专题模板配置（方圆过程原名：新增专题模板配置；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "765f060525c54229a3c06216171b8d00",
        zhName = "新增专题模板配置",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask extends GromaProcessTask {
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
     * 非空输入形参：模板ID
     */
    private String moBanId;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final NewZengZhuanTiMoBanPeiZhiRuntimeBO frame = new NewZengZhuanTiMoBanPeiZhiRuntimeBO();

    public ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1,
            String moBanId) {
        super(ctx, self, "dv:designView_d4abe54560d844519f08b050873baf69", "新增专题模板配置", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 新增专题模板配置");
        this.self = self;
        this.baoGaoMoBanPeiZhi1 = baoGaoMoBanPeiZhi1;
        this.moBanId = moBanId;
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

    private void setMoBanId(String value) {
        this.moBanId = value;
    }

    /**
     * 非空输入形参：模板ID
     */
    public String getMoBanId() {
        return this.moBanId;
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
                fireLineProbe("f161bc58120d418d8aa6fa38aeea8b85");
                // 对象转文本（text.objectToText） 对象 = 报告模板配置1; 是否展开下级对象 = 定值2104a517ba2f4e478dcebc1c4e52d8d4; 展开级数 = 定值1ab6d2feca4c474aa6a656ca7102e95c;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 1 -> {
                fireLineProbe("5c919ea537be45e090df03f70fa14f3b");
                // 拼接文本（text.splicingText） 文本1 = 模板ID; 文本2 = 对象转文本.描述文本; 文本3 = 定值9e92d71145fc431eb497b8f1617a1c80;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("0d53ef84b1cc46d99809e72d2cbdb55a");
                // 调用瞬时子过程：创建会话
                frame.setChild2(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("2b1238fb9e304e6093f3edac6d1fbae0");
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
        slots.put("moBanId", GromaValues.encode(this.moBanId));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.baoGaoMoBanPeiZhi1 = (BaoGaoMoBanPeiZhiReadOnly) GromaValues.decode(slots.get("baoGaoMoBanPeiZhi1"), ctx);
        this.moBanId = GromaValues.toText(slots.get("moBanId"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
