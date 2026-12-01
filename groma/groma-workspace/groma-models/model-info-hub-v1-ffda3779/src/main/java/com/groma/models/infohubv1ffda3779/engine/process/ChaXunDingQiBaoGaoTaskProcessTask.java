package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：查询定期报告任务（方圆过程原名：查询定期报告任务；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "624047be96ef465990b67a25b2a70fbe",
        zhName = "查询定期报告任务",
        kind = "PROCESS_TASK"
)
public final class ChaXunDingQiBaoGaoTaskProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 输出形参：定时报告任务1
     */
    private List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1;

    public ChaXunDingQiBaoGaoTaskProcessTask(GromaWorldContext ctx,
            List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1) {
        super(ctx, null, "dv:designView_36456c26d565409aa5ba942c8643c95c", "查询定期报告任务", TIMING);
        this.dingShiBaoGaoTask1 = dingShiBaoGaoTask1;
    }

    private void setDingShiBaoGaoTask1(List<DingShiBaoGaoTaskEntity> value) {
        this.dingShiBaoGaoTask1 = value;
    }

    /**
     * 输出形参：定时报告任务1
     */
    public List<DingShiBaoGaoTaskEntity> getDingShiBaoGaoTask1() {
        return this.dingShiBaoGaoTask1;
    }

    @Override
    protected boolean hasFlow() {
        return false;
    }

    @Override
    protected int[] entryNodes() {
        return new int[0];
    }

    @Override
    protected void execLeafBody() {
    }

    @Override
    protected boolean execNode(int pc) {
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        if (pc == -1) return;
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
    }
}
