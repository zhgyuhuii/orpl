package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.XiuGaiDingQiBaoGaoTaskRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.api.DingShiBaoGaoTaskReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：修改定期报告任务（方圆过程原名：修改定期报告任务；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "802ea047e5934d8b847bd8ef039e8cd0",
        zhName = "修改定期报告任务",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：任务ID
     */
    private String taskId;

    /**
     * 非空输入形参：定时报告任务1
     */
    private DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final XiuGaiDingQiBaoGaoTaskRuntimeBO frame = new XiuGaiDingQiBaoGaoTaskRuntimeBO();

    public BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String taskId,
            DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1) {
        super(ctx, self, "dv:designView_b0090d566ece417d87c01b55fe6e747b", "修改定期报告任务", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 修改定期报告任务");
        this.self = self;
        this.taskId = taskId;
        this.dingShiBaoGaoTask1 = dingShiBaoGaoTask1;
    }

    private void setTaskId(String value) {
        this.taskId = value;
    }

    /**
     * 非空输入形参：任务ID
     */
    public String getTaskId() {
        return this.taskId;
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
                fireLineProbe("787d3f92e4c946a1a7d0dbd9cf68db0d");
                // 对象转文本（text.objectToText） 对象 = 定时报告任务1; 是否展开下级对象 = 定值a15336dbf0fe432785ce800b88779b2a; 展开级数 = 定值e047a829fc7a4e1e8d1484ce74943d5e;
                fail(BuiltinTools.unsupported("text.objectToText"));
            }
            case 1 -> {
                fireLineProbe("ad6786c76214404688fe2e0aff0fa76d");
                // 拼接文本（text.splicingText） 文本1 = 任务ID; 文本2 = 对象转文本.描述文本; 文本3 = 定值b70de7bf46094fe1b2f4b1b88f42332e;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("93fe0dc4983642a0990fe23b12cbd8f8");
                // 调用瞬时子过程：创建会话
                frame.setChild2(new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, frame.getInfoHubAgentService1(), "", "", "", "", ""));
                if (!spawnOrRun(2, frame.getChild2())) return false;
            }
            case 3 -> {
                fireLineProbe("11f946a6fe6246edbc51e2707fb615dc");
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
        if (this.dingShiBaoGaoTask1 == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("taskId", GromaValues.encode(this.taskId));
        slots.put("dingShiBaoGaoTask1", GromaValues.encode(this.dingShiBaoGaoTask1));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.taskId = GromaValues.toText(slots.get("taskId"));
        this.dingShiBaoGaoTask1 = (DingShiBaoGaoTaskReadOnly) GromaValues.decode(slots.get("dingShiBaoGaoTask1"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 2) {
            frame.setChild2((InfoHubAgentServiceCreateHuiHuaProcessTask) child);
        }
    }
}
