package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.CreateShiJianTuiSongGuiZeRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.ShiJianTuiSongGuiZeReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：创建事件推送规则（方圆过程原名：创建事件推送规则；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "f9a9aca81cef486b86bd8e8fb9e80302",
        zhName = "创建事件推送规则",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：事件推送规则1
     */
    private ShiJianTuiSongGuiZeReadOnly shiJianTuiSongGuiZe1;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final CreateShiJianTuiSongGuiZeRuntimeBO frame = new CreateShiJianTuiSongGuiZeRuntimeBO();

    public BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, ShiJianTuiSongGuiZeReadOnly shiJianTuiSongGuiZe1) {
        super(ctx, self, "dv:designView_e3969442e5c14ba49d0c7f8443422580", "创建事件推送规则", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 创建事件推送规则");
        this.self = self;
        this.shiJianTuiSongGuiZe1 = shiJianTuiSongGuiZe1;
    }

    private void setShiJianTuiSongGuiZe1(ShiJianTuiSongGuiZeReadOnly value) {
        this.shiJianTuiSongGuiZe1 = value;
    }

    /**
     * 非空输入形参：事件推送规则1
     */
    public ShiJianTuiSongGuiZeReadOnly getShiJianTuiSongGuiZe1() {
        return this.shiJianTuiSongGuiZe1;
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
                fireLineProbe("f28e4b5b51c146029ea8a9ec5472e288");
                // 对象转文本（text.objectToText） 对象 = 事件推送规则1; 是否展开下级对象 = 定值abb3e8e6f823400095f9a8a8a5983a23; 展开级数 = 定值1cef0ae6b21e42f5b9c35d0d7187b3b1;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 1 -> {
                fireLineProbe("a822adff18df43b6a9691b6638d59753");
                // 判空（isNull.isNull） a = 对象转文本.描述文本;
                String v0 = frame.getOut0();
                boolean r = v0 == null;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("311dbbbcfc2e4decb0e47ab466289cc7");
                // 拼接文本（text.splicingText） 文本1 = 对象转文本.描述文本; 文本2 = 定值88545955695642e6928fbcacd00c5bca;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("6c5ac736fc5c44f49d2cc25bd55b9bc6");
                // 调用瞬时子过程：创建会话
                frame.setChild3(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(3, frame.getChild3())) return false;
            }
            case 4 -> {
                fireLineProbe("a8b610cb59234ecdb868cc16489febb7");
                // 调用耗时子过程：发送消息 会话id = 会话ID; 请求文字 = 拼接文本.结果文本;
                if (!spawnOrRun(4, new InfoHubAgentServiceFaSongXiaoXiProcessTask2(ctx, frame.getInfoHubAgentService1(), frame.getOut2(), frame.getHuiHuaId(), "", "", false, "", "", 0L, "", "", "", ""))) return false;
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
                if (!(frame.getOut1())) {
                    activate(2);
                }
            }
            case 2 -> {
                activate(3);
            }
            case 3 -> {
                // 回写：会话ID ← 创建会话.sessionId
                frame.setHuiHuaId(frame.getChild3().getSessionId());
                activate(4);
            }
            case 4 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.shiJianTuiSongGuiZe1 == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("shiJianTuiSongGuiZe1", GromaValues.encode(this.shiJianTuiSongGuiZe1));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiJianTuiSongGuiZe1 = (ShiJianTuiSongGuiZeReadOnly) GromaValues.decode(slots.get("shiJianTuiSongGuiZe1"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 3) {
            frame.setChild3((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
