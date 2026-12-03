package com.groma.models.sectionwithendstation.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.sectionwithendstation.model.entity.DefaultSceneEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：算子过程（方圆过程原名：算子过程；宿主对象：默认场景）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "84b91ffcbdcf4cbc982b2e384d52872e",
        zhName = "算子过程",
        kind = "PROCESS_TASK"
)
public final class DefaultSceneSuanZiProcedureProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：默认场景）
     */
    private final DefaultSceneEntity self;

    public DefaultSceneSuanZiProcedureProcessTask(GromaWorldContext ctx, DefaultSceneEntity self) {
        super(ctx, self, "ent:84b91ffcbdcf4cbc982b2e384d52872e", "算子过程", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 算子过程");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:84b91ffcbdcf4cbc982b2e384d52872e", "84b91ffcbdcf4cbc982b2e384d52872e", "算子过程", "DefaultScene", "默认场景", "瞬时算子", false, "");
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
