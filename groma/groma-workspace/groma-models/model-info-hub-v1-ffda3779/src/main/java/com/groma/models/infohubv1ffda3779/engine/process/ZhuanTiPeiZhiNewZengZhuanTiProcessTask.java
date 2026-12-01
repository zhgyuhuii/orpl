package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.NewZengZhuanTiRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：新增专题（方圆过程原名：新增专题；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "c2378cdb6ddb4dff8c709ac244fb65ad",
        zhName = "新增专题",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiNewZengZhuanTiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 非空输入形参：专题名称
     */
    private String zhuanTiName;

    /**
     * 非空输入形参：专题要求
     */
    private String zhuanTiYaoQiu;

    /**
     * 非空输入形参：模板生成要求
     */
    private String moBanGenerateYaoQiu;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final NewZengZhuanTiRuntimeBO frame = new NewZengZhuanTiRuntimeBO();

    public ZhuanTiPeiZhiNewZengZhuanTiProcessTask(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiName, String zhuanTiYaoQiu, String moBanGenerateYaoQiu) {
        super(ctx, self, "dv:designView_a2b201160186449b8af73dfac81e2f04", "新增专题", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 新增专题");
        this.self = self;
        this.zhuanTiName = zhuanTiName;
        this.zhuanTiYaoQiu = zhuanTiYaoQiu;
        this.moBanGenerateYaoQiu = moBanGenerateYaoQiu;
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

    private void setZhuanTiYaoQiu(String value) {
        this.zhuanTiYaoQiu = value;
    }

    /**
     * 非空输入形参：专题要求
     */
    public String getZhuanTiYaoQiu() {
        return this.zhuanTiYaoQiu;
    }

    private void setMoBanGenerateYaoQiu(String value) {
        this.moBanGenerateYaoQiu = value;
    }

    /**
     * 非空输入形参：模板生成要求
     */
    public String getMoBanGenerateYaoQiu() {
        return this.moBanGenerateYaoQiu;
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
                fireLineProbe("c241b792d6fd4c65ae5094add7befa20");
                // 拼接文本（text.splicingText） 文本1 = 定值34adee291a3f427e9e10736f41ae5f0a; 文本2 = 专题名称; 文本3 = 定值9ccdf919e48c4b17a73b75c6581788c8;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("6852d3d7fe3d46079247685bc8892c50");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值e0da7e6d49ff476790067f6e5b64a80b; 文本3 = 专题要求;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("fe787d121d7b4286b0a242ac1698bc67");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值92a1bff96c5b448eb668da95615156ee; 文本3 = 定值122f18352fbe40fbb4cb508cdfcc5fea;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("0655399cf21940ddb6b4b9914e0a1b89");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 模板生成要求; 文本3 = 定值d7dc2acb73e4423b838d26be5422c58a;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("e06033c4ed6f441d87872e97b0b03fd2");
                // 调用瞬时子过程：创建会话
                frame.setChild4(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(4, frame.getChild4())) return false;
            }
            case 5 -> {
                fireLineProbe("c825fffffad64e738a63fa5ef74fce29");
                // 调用耗时子过程：发送消息 会话id = 会话ID; 请求文字 = 拼接文本.结果文本;
                if (!spawnOrRun(5, new InfoHubAgentServiceFaSongXiaoXiProcessTask2(ctx, frame.getInfoHubAgentService1(), frame.getOut3(), frame.getHuiHuaId(), "", "", false, "", "", 0L, "", "", "", ""))) return false;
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
                activate(3);
            }
            case 3 -> {
                activate(4);
            }
            case 4 -> {
                // 回写：会话ID ← 创建会话.sessionId
                frame.setHuiHuaId(frame.getChild4().getSessionId());
                activate(5);
            }
            case 5 -> {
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
        slots.put("zhuanTiName", GromaValues.encode(this.zhuanTiName));
        slots.put("zhuanTiYaoQiu", GromaValues.encode(this.zhuanTiYaoQiu));
        slots.put("moBanGenerateYaoQiu", GromaValues.encode(this.moBanGenerateYaoQiu));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhuanTiName = GromaValues.toText(slots.get("zhuanTiName"));
        this.zhuanTiYaoQiu = GromaValues.toText(slots.get("zhuanTiYaoQiu"));
        this.moBanGenerateYaoQiu = GromaValues.toText(slots.get("moBanGenerateYaoQiu"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 4) {
            frame.setChild4((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
