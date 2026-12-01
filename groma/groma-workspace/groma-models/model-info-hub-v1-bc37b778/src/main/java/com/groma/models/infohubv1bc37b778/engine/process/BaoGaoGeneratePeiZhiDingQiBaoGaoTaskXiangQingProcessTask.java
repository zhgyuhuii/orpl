package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：定期报告任务详情（方圆过程原名：定期报告任务详情；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "653504ddded84becba7b54191b775f06",
        zhName = "定期报告任务详情",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：任务ID
     */
    private String taskId;

    /**
     * 输出形参：定时报告任务1
     */
    private DingShiBaoGaoTaskEntity dingShiBaoGaoTask1;

    public BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String taskId,
            DingShiBaoGaoTaskEntity dingShiBaoGaoTask1) {
        super(ctx, self, "dv:designView_27e799615c734ed3ac5eb00d777929e1", "定期报告任务详情", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 定期报告任务详情");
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

    private void setDingShiBaoGaoTask1(DingShiBaoGaoTaskEntity value) {
        this.dingShiBaoGaoTask1 = value;
    }

    /**
     * 输出形参：定时报告任务1
     */
    public DingShiBaoGaoTaskEntity getDingShiBaoGaoTask1() {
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
                fireLineProbe("707dd17b9bc94511b42f80f03c9eb712");
                // 拼接文本（text.splicingText） 文本1 = 定值62095fb4834e4614914a19b1c5ae3e66; 文本2 = 任务ID; 文本3 = 定值d8de139c20c84e8584d7451db7045ee6;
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
        slots.put("taskId", GromaValues.encode(this.taskId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.taskId = GromaValues.toText(slots.get("taskId"));
    }
}
