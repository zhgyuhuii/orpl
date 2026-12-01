package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.DingShiBaoGaoTaskCaiJiRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：定时报告任务采集（方圆过程原名：定时报告任务采集；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "89239b5ad30343b6b852aaf17b670f03",
        zhName = "定时报告任务采集",
        kind = "PROCESS_TASK"
)
public final class DingShiBaoGaoTaskCaiJiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：专题和对应的模板文本
     */
    private String zhuanTiHeDuiYingDeMoBanText;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DingShiBaoGaoTaskCaiJiRuntimeBO frame = new DingShiBaoGaoTaskCaiJiRuntimeBO();

    public DingShiBaoGaoTaskCaiJiProcessTask(GromaWorldContext ctx,
            String zhuanTiHeDuiYingDeMoBanText) {
        super(ctx, null, "dv:designView_6785b5ad226f4145b4ad1beda82c1d7a", "定时报告任务采集", TIMING);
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
                fireLineProbe("7121d248a16b462e8b2a0d84c127976e");
                // 调用瞬时子过程：查询定期报告任务
                frame.setChild0(new ChaXunDingQiBaoGaoTaskProcessTask(ctx, new java.util.ArrayList<>(16)));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            case 1 -> {
                fireLineProbe("32bcf3d3dcf14f03b9b45166640b9f10");
                // 大于等于（compare.ge） a = 循环标识; b = 定时报告任务1.长度; 写出: c → 循环是否结束;
                double v0 = frame.getXunHuanIdentifier();
                double v1 = BuiltinTools.length(frame.getDingShiBaoGaoTask1());
                boolean r = v0 >= v1;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("48525223dfa7454f8eeac8092cbf18eb");
                // 小于等于（compare.le） a = 循环标识; b = 定时报告任务1.长度;
                double v0 = frame.getXunHuanIdentifier();
                double v1 = BuiltinTools.length(frame.getDingShiBaoGaoTask1());
                boolean r = v0 <= v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("5236cb2ca34f4bf2b51488e34d9fa0ab");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 循环标识; 写出: 元素 → 定时报告任务2;
                long v0 = frame.getXunHuanIdentifier();
                DingShiBaoGaoTaskEntity r = (DingShiBaoGaoTaskEntity) BuiltinTools.getByIndex(frame.getDingShiBaoGaoTask1(), v0);
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("1e4292d90a9a4bccb48ab4c95ca09f59");
                // 拼接文本（text.splicingText） 文本1 = 定值f4750e31184f45839469f4d58a22ae96; 文本2 = 定时报告任务2.定时报告任务ID; 文本3 = 定值9688fefd18d34c43916fca6d69fc530f;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
            }
            case 5 -> {
                fireLineProbe("b550236a52be49868cc8d42219c7a331");
                // 递增（automatic.inc） a = 循环标识; 写出: a → 循环标识;
                long v0 = frame.getXunHuanIdentifier();
                frame.setXunHuanIdentifier(v0 + 1L);
            }
            case 6 -> {
                fireLineProbe("de92524ba7c647cda851f8bd1d942f17");
                // 调用瞬时子过程：创建会话
                frame.setChild6(new InfoHubAgentServiceCreateHuiHuaProcessTask2(ctx, frame.getInfoHubAgentService2(), "", "", "", "", ""));
                if (!spawnOrRun(6, frame.getChild6())) return false;
            }
            case 7 -> {
                fireLineProbe("351cd2b4a1254e61a3e2388bdb85aa7c");
                // 对象转文本（text.objectToText） 对象 = 定时报告任务2; 是否展开下级对象 = 定值12520cefd0de4d44a50704828f6c796c; 展开级数 = 定值2db052afa23e495bb7a3dfd015e88e07;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 8 -> {
                fireLineProbe("cb11bd926ad945f78236c119721b64bc");
                // 调用耗时子过程：发送消息 请求文字 = 拼接文本.结果文本; 会话id = 会话ID;
                frame.setChild8(new InfoHubAgentServiceFaSongXiaoXiProcessTask(ctx, frame.getInfoHubAgentService2(), frame.getOut9(), frame.getHuiHuaId(), "", "", false, "", "", 0L, "", "", "", ""));
                if (!spawnOrRun(8, frame.getChild8())) return false;
            }
            case 9 -> {
                fireLineProbe("990eb9b8c924447f9acaada14a7ace49");
                // 拼接文本（text.splicingText） 文本1 = 对象转文本.描述文本; 文本2 = 专题和对应的模板文本; 文本3 = 提示词;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut9(r);
            }
            case 10 -> {
                fireLineProbe("293089a42d604c24b8dcd76601817c92");
                // 拼接文本（text.splicingText） 文本1 = 定值0c7784117010418c887fd182d9f471b3; 文本2 = 定时报告任务2.定时报告任务ID; 文本3 = 定值9688fefd18d34c43916fca6d69fc530f;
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
                // 回写：定时报告任务1 ← 查询定期报告任务.定时报告任务1
                frame.setDingShiBaoGaoTask1(frame.getChild0().getDingShiBaoGaoTask1());
                activate(1);
                activate(2);
                activateAfter(0, 60L);
            }
            case 1 -> {
                frame.setXunHuanShiFouEnd(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                if (frame.getOut2()) {
                    activate(3);
                }
            }
            case 3 -> {
                frame.setDingShiBaoGaoTask2(frame.getOut3());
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
                if (frame.getChild8().getError()) {
                    activate(10);
                }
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
            frame.setChild0((ChaXunDingQiBaoGaoTaskProcessTask) child);
        }
        if (pc == 6) {
            frame.setChild6((InfoHubAgentServiceCreateHuiHuaProcessTask2) child);
        }
        if (pc == 8) {
            frame.setChild8((InfoHubAgentServiceFaSongXiaoXiProcessTask) child);
        }
    }
}
