package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.QiYongHuoZheTingYongDingQiBaoGaoTaskRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：启用或者停用定期报告任务（方圆过程原名：启用或者停用定期报告任务；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "518193d3440f4e7dad2d79ea20e4ac8f",
        zhName = "启用或者停用定期报告任务",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask extends GromaProcessTask {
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
     * 非空输入形参：状态
     */
    private String state;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final QiYongHuoZheTingYongDingQiBaoGaoTaskRuntimeBO frame = new QiYongHuoZheTingYongDingQiBaoGaoTaskRuntimeBO();

    public BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask(
            GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self, String taskId, String state) {
        super(ctx, self, "dv:designView_36f42e74e9394838a10c59764f8c639f", "启用或者停用定期报告任务", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 启用或者停用定期报告任务");
        this.self = self;
        this.taskId = taskId;
        this.state = state;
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

    private void setState(String value) {
        this.state = value;
    }

    /**
     * 非空输入形参：状态
     */
    public String getState() {
        return this.state;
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
                fireLineProbe("854294890ce749c3aa9f6e453d74aa15");
                // 拼接文本（text.splicingText） 文本1 = 定值7daf3a6a52e54f47b2610b5dc60a25fa; 文本2 = 状态; 文本3 = 定值b87990e6f1af4f6bbfa9b783ec3b502f;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("1912bc1b6c4e4791afe5d36a0c59dcc0");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 任务ID; 文本3 = 定值59c949ff163e4e7a9c501cde5b3f3ed0;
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
                activate(1);
            }
            case 1 -> {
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
        slots.put("state", GromaValues.encode(this.state));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.taskId = GromaValues.toText(slots.get("taskId"));
        this.state = GromaValues.toText(slots.get("state"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
