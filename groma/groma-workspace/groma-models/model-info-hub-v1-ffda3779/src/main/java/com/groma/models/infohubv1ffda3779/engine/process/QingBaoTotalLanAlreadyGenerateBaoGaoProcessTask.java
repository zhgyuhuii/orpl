package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.AlreadyGenerateBaoGaoRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoTotalLanEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：已生成报告（方圆过程原名：已生成报告；宿主对象：情报总览）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "908acb92bf5c4bc48429ef2705543934",
        zhName = "已生成报告",
        kind = "PROCESS_TASK"
)
public final class QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：情报总览）
     */
    private final QingBaoTotalLanEntity self;

    /**
     * 输出形参：本月报告数量
     */
    private String benYueBaoGaoCount;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final AlreadyGenerateBaoGaoRuntimeBO frame = new AlreadyGenerateBaoGaoRuntimeBO();

    public QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask(GromaWorldContext ctx,
            QingBaoTotalLanEntity self, String benYueBaoGaoCount) {
        super(ctx, self, "dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5", "已生成报告", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 已生成报告");
        this.self = self;
        this.benYueBaoGaoCount = benYueBaoGaoCount;
    }

    private void setBenYueBaoGaoCount(String value) {
        this.benYueBaoGaoCount = value;
    }

    /**
     * 输出形参：本月报告数量
     */
    public String getBenYueBaoGaoCount() {
        return this.benYueBaoGaoCount;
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
                fireLineProbe("a8cee3dff5b74baeb6ecf2739ebe922c");
                // 调用瞬时子过程：解析结果获取数量 查询结果 = <缺失>;
                frame.setChild0(new JieXiResultFetchCountProcessTask(ctx, String.valueOf("null"), ""));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 回写：本月报告数量 ← 解析结果获取数量.数量
                this.benYueBaoGaoCount = frame.getChild0().getCount();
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
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((JieXiResultFetchCountProcessTask) child);
        }
    }
}
