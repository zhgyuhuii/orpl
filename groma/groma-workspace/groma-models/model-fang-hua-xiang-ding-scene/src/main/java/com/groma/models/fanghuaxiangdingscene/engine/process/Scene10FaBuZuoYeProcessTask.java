package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：0-发布作业（方圆过程原名：0-发布作业；宿主对象：场景1）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "1c50e8f7b5f84ec69425dba97135c393",
        zhName = "0-发布作业",
        kind = "PROCESS_TASK"
)
public final class Scene10FaBuZuoYeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：场景1）
     */
    private final Scene1Entity self;

    /**
     * 输出形参：作业任务
     */
    private ZuoYeTaskEntity zuoYeTask;

    public Scene10FaBuZuoYeProcessTask(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeTaskEntity zuoYeTask) {
        super(ctx, self, "ent:1c50e8f7b5f84ec69425dba97135c393", "0-发布作业", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 0-发布作业");
        this.self = self;
        this.zuoYeTask = zuoYeTask;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:1c50e8f7b5f84ec69425dba97135c393", "1c50e8f7b5f84ec69425dba97135c393", "0-发布作业", "Scene1", "场景1", "瞬时算子", false, "");
    }

    private void setZuoYeTask(ZuoYeTaskEntity value) {
        this.zuoYeTask = value;
    }

    /**
     * 输出形参：作业任务
     */
    public ZuoYeTaskEntity getZuoYeTask() {
        return this.zuoYeTask;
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
