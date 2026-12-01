package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.ShiJianGuiZeRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：事件规则（方圆过程原名：事件规则；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "d95a29a5efc84ad2a09f4a8834b44c93",
        zhName = "事件规则",
        kind = "PROCESS_TASK"
)
public final class ShiJianGuiZeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：专题和对应的模板文本
     */
    private String zhuanTiHeDuiYingDeMoBanText;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ShiJianGuiZeRuntimeBO frame = new ShiJianGuiZeRuntimeBO();

    public ShiJianGuiZeProcessTask(GromaWorldContext ctx, String zhuanTiHeDuiYingDeMoBanText) {
        super(ctx, null, "dv:designView_3fc5d35f3eae41449ded033f5cf5fd1f", "事件规则", TIMING);
        this.zhuanTiHeDuiYingDeMoBanText = zhuanTiHeDuiYingDeMoBanText;
    }

    private void setZhuanTiHeDuiYingDeMoBanText(String value) {
        this.zhuanTiHeDuiYingDeMoBanText = value;
    }

    /**
     * 非空输入形参：专题和对应的模板文本
     */
    public String getZhuanTiHeDuiYingDeMoBanText() {
        return this.zhuanTiHeDuiYingDeMoBanText;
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
                fireLineProbe("800f40dc930341e98fa92e2acccf4f1d");
                // 调用瞬时子过程：查询事件推送规则
                frame.setChild0(new ChaXunShiJianTuiSongGuiZeProcessTask(ctx, new java.util.ArrayList<>(16)));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            case 1 -> {
                fireLineProbe("220f158b7eb345709eb3651ae5f3d8c1");
                // 大于等于（compare.ge） a = 循环标识; b = 事件推送规则1.长度; 写出: c → 循环结束判断;
                double v0 = frame.getXunHuanIdentifier();
                double v1 = BuiltinTools.length(frame.getShiJianTuiSongGuiZe1());
                boolean r = v0 >= v1;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("e75ca599d2e3452288416c094bce56e4");
                // 小于等于（compare.le） a = 循环标识; b = 事件推送规则1.长度;
                double v0 = frame.getXunHuanIdentifier();
                double v1 = BuiltinTools.length(frame.getShiJianTuiSongGuiZe1());
                boolean r = v0 <= v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("6c2177e61d084f3f807ea9bc136f5c7e");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 循环标识; 写出: 元素 → 事件推送规则2;
                long v0 = frame.getXunHuanIdentifier();
                ShiJianTuiSongGuiZeEntity r = (ShiJianTuiSongGuiZeEntity) BuiltinTools.getByIndex(frame.getShiJianTuiSongGuiZe1(), v0);
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("bdc54d4f2d0d490d90bcdae694cef4bc");
                // 拼接文本（text.splicingText） 文本1 = 定值a0b072d8c1914b86b9ec888a86899425; 文本2 = 事件推送规则2.事件推送规则ID; 文本3 = 定值88749a46aa8243898ceda20d9c15bf3e;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
            }
            case 5 -> {
                fireLineProbe("0956e212a2bc49e58a8e1f1628407c2b");
                // 递增（automatic.inc） a = 循环标识; 写出: a → 循环标识;
                long v0 = frame.getXunHuanIdentifier();
                frame.setXunHuanIdentifier(v0 + 1L);
            }
            case 6 -> {
                fireLineProbe("c4368fe34d2f490f977f9ef982f03c1a");
                // 调用瞬时子过程：创建会话
                frame.setChild6(new InfoHubAgentServiceCreateHuiHuaProcessTask2(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(6, frame.getChild6())) return false;
            }
            case 7 -> {
                fireLineProbe("26fb582e8a214afba87324cc077ea6ff");
                // 对象转文本（text.objectToText） 对象 = 事件推送规则2; 是否展开下级对象 = 定值82b7e8babea94b84be5665eab48f638f; 展开级数 = 定值c86d24d4674b434983bd607533635f1e;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 8 -> {
                fireLineProbe("f1e86a358d4f49329b7785d20345282f");
                // 调用耗时子过程：发送消息 请求文字 = 拼接文本.结果文本; 会话id = 会话ID;
                frame.setChild8(new InfoHubAgentServiceFaSongXiaoXiProcessTask(ctx, frame.getInfoHubAgentService1(), frame.getOut9(), frame.getHuiHuaId(), "", "", false, "", "", 0L, "", "", "", ""));
                if (!spawnOrRun(8, frame.getChild8())) return false;
            }
            case 9 -> {
                fireLineProbe("2ebc931213794939954d0f4699d92a94");
                // 拼接文本（text.splicingText） 文本1 = 对象转文本.描述文本; 文本2 = 专题和对应的模板文本; 文本3 = 定值6a7fe8865a2944e0978dfb936a565809;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut9(r);
            }
            case 10 -> {
                fireLineProbe("8acbdfdcea5d4d949d7855d545cbdb7a");
                // 拼接文本（text.splicingText） 文本1 = 定值e87c3e4ad6724c78910e73274d61fbe5; 文本2 = 事件推送规则2.事件推送规则ID; 文本3 = 定值88749a46aa8243898ceda20d9c15bf3e;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 回写：事件推送规则1 ← 查询事件推送规则.事件推送规则1
                frame.setShiJianTuiSongGuiZe1(frame.getChild0().getShiJianTuiSongGuiZe1());
                activate(1);
                activate(2);
                activateAfter(0, 1L);
            }
            case 1 -> {
                frame.setXunHuanEndJudge(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                if (frame.getOut2()) {
                    activate(3);
                }
            }
            case 3 -> {
                frame.setShiJianTuiSongGuiZe2(frame.getOut3());
                activate(4);
            }
            case 4 -> {
            }
            case 5 -> {
                activate(1);
            }
            case 6 -> {
                // 回写：会话ID ← 创建会话.sessionId
                frame.setHuiHuaId(frame.getChild6().getSessionId());
                activate(8);
            }
            case 7 -> {
                activate(9);
            }
            case 8 -> {
                activate(5);
                activate(10);
            }
            case 9 -> {
                activate(6);
            }
            case 10 -> {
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
        slots.put("zhuanTiHeDuiYingDeMoBanText", GromaValues.encode(this.zhuanTiHeDuiYingDeMoBanText));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhuanTiHeDuiYingDeMoBanText = GromaValues.toText(slots.get("zhuanTiHeDuiYingDeMoBanText"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((ChaXunShiJianTuiSongGuiZeProcessTask) child);
        }
        if (pc == 6) {
            frame.setChild6((InfoHubAgentServiceCreateHuiHuaProcessTask2) child);
        }
        if (pc == 8) {
            frame.setChild8((InfoHubAgentServiceFaSongXiaoXiProcessTask) child);
        }
    }
}
