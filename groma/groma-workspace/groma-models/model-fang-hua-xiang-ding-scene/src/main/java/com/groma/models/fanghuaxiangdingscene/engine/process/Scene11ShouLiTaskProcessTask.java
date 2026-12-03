package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeTaskReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：1-受理任务（方圆过程原名：1-受理任务；宿主对象：场景1）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "7721b25cc12e4977aae4d5249bfeb6b5",
        zhName = "1-受理任务",
        kind = "PROCESS_TASK"
)
public final class Scene11ShouLiTaskProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：场景1）
     */
    private final Scene1Entity self;

    /**
     * 非空输入形参：作业任务
     */
    private ZuoYeTaskReadOnly zuoYeTask;

    public Scene11ShouLiTaskProcessTask(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeTaskReadOnly zuoYeTask) {
        super(ctx, self, "ent:7721b25cc12e4977aae4d5249bfeb6b5", "1-受理任务", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 1-受理任务");
        this.self = self;
        this.zuoYeTask = zuoYeTask;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:7721b25cc12e4977aae4d5249bfeb6b5", "7721b25cc12e4977aae4d5249bfeb6b5", "1-受理任务", "Scene1", "场景1", "瞬时算子", false, "");
    }

    private void setZuoYeTask(ZuoYeTaskReadOnly value) {
        this.zuoYeTask = value;
    }

    /**
     * 非空输入形参：作业任务
     */
    public ZuoYeTaskReadOnly getZuoYeTask() {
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
        if (this.zuoYeTask == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("zuoYeTask", GromaValues.encode(this.zuoYeTask));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zuoYeTask = (ZuoYeTaskReadOnly) GromaValues.decode(slots.get("zuoYeTask"), ctx);
    }
}
