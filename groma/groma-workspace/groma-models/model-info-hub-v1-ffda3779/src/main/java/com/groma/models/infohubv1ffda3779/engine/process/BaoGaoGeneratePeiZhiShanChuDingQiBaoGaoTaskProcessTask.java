package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：删除定期报告任务（方圆过程原名：删除定期报告任务；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "7cdfbd174b2b48d5830e0522ac5ee554",
        zhName = "删除定期报告任务",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：任务ID
     */
    private String taskId;

    public BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String taskId) {
        super(ctx, self, "dv:designView_205c575e6ae04ba1928fdaf1b1b29215", "删除定期报告任务", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 删除定期报告任务");
        this.self = self;
        this.taskId = taskId;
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
                fireLineProbe("0144d266b1324d90bfd36522647896d3");
                // 拼接文本（text.splicingText） 文本1 = 定值68e57461777a4844be46e7fd23a8125a; 文本2 = 任务ID; 文本3 = 定值460a4ee64af1401288f1cea1fefed5e3;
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
