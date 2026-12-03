package com.groma.models.timeyouguannoguan.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.timeyouguannoguan.model.entity.DefaultSceneEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：时间有关过程（方圆过程原名：时间有关过程；宿主对象：默认场景）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "16ecb89b42db4243a0a4bf6e5b66bb01",
        zhName = "时间有关过程",
        kind = "PROCESS_TASK"
)
public final class DefaultSceneTimeYouGuanProcedureProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：默认场景）
     */
    private final DefaultSceneEntity self;

    public DefaultSceneTimeYouGuanProcedureProcessTask(GromaWorldContext ctx,
            DefaultSceneEntity self) {
        super(ctx, self, "ent:16ecb89b42db4243a0a4bf6e5b66bb01", "时间有关过程", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 时间有关过程");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:16ecb89b42db4243a0a4bf6e5b66bb01", "16ecb89b42db4243a0a4bf6e5b66bb01", "时间有关过程", "DefaultScene", "默认场景", "耗时过程", true, "");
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
