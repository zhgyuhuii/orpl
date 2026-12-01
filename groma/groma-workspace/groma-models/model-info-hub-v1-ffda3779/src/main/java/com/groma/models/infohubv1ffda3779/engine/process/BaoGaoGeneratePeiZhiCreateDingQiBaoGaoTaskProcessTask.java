package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.CreateDingQiBaoGaoTaskRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：创建定期报告任务（方圆过程原名：创建定期报告任务；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "e5e0d0ad2be44b2c898e8fdd06bd4c54",
        zhName = "创建定期报告任务",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：定时报告任务1
     */
    private DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final CreateDingQiBaoGaoTaskRuntimeBO frame = new CreateDingQiBaoGaoTaskRuntimeBO();

    public BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1) {
        super(ctx, self, "dv:designView_fbf668d0c1244dc693e429083dcb7876", "创建定期报告任务", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 创建定期报告任务");
        this.self = self;
        this.dingShiBaoGaoTask1 = dingShiBaoGaoTask1;
    }

    private void setDingShiBaoGaoTask1(DingShiBaoGaoTaskReadOnly value) {
        this.dingShiBaoGaoTask1 = value;
    }

    /**
     * 非空输入形参：定时报告任务1
     */
    public DingShiBaoGaoTaskReadOnly getDingShiBaoGaoTask1() {
        return this.dingShiBaoGaoTask1;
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
                fireLineProbe("ae6e7e6b2f5847ef975d24d88dfd4420");
                // 对象转文本（text.objectToText） 对象 = 定时报告任务1; 是否展开下级对象 = 定值8c4149b0904f4fa7a4ef0da38e03a255; 展开级数 = 定值5dd86bb9af584b878f43a5497b16da32;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 1 -> {
                fireLineProbe("5895de78edf84d028cb23d01ee7b7aac");
                // 判空（isNull.isNull） a = 对象转文本.描述文本;
                String v0 = frame.getOut0();
                boolean r = v0 == null;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("3a19a10795cf4ffca000eeab63aca1a8");
                // 拼接文本（text.splicingText） 文本1 = 对象转文本.描述文本; 文本2 = 定值729752c1a3f64e9a97716319dea7fe70;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("e61b6843f08e42dbadc6adce41f96784");
                // 调用瞬时子过程：创建会话
                frame.setChild3(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(3, frame.getChild3())) return false;
            }
            case 4 -> {
                fireLineProbe("169c3c2e48a248339ace5147836feb81");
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
        if (this.dingShiBaoGaoTask1 == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("dingShiBaoGaoTask1", GromaValues.encode(this.dingShiBaoGaoTask1));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.dingShiBaoGaoTask1 = (DingShiBaoGaoTaskReadOnly) GromaValues.decode(slots.get("dingShiBaoGaoTask1"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 3) {
            frame.setChild3((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
