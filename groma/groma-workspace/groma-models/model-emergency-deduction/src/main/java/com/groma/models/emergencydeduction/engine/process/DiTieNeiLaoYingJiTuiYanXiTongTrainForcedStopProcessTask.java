package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：列车迫停（方圆过程原名：列车迫停；宿主对象：地铁内涝应急推演系统）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "d913a06eb7e04c14ba9c41839eafe57d",
        zhName = "列车迫停",
        kind = "PROCESS_TASK"
)
public final class DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：地铁内涝应急推演系统）
     */
    private final DiTieNeiLaoYingJiTuiYanXiTongEntity self;

    public DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self) {
        super(ctx, self, "ent:d913a06eb7e04c14ba9c41839eafe57d", "列车迫停", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 列车迫停");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:d913a06eb7e04c14ba9c41839eafe57d", "d913a06eb7e04c14ba9c41839eafe57d", "列车迫停", "DiTieNeiLaoYingJiTuiYanXiTong", "地铁内涝应急推演系统", "瞬时算子", false, "");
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
