package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：车站事件墙播报（方圆过程原名：车站事件墙播报；宿主对象：车站）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "2dfb54b219e34284af0ac134a6b2bbce",
        zhName = "车站事件墙播报",
        kind = "PROCESS_TASK"
)
public final class StationStationShiJianQiangBoBaoProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站）
     */
    private final StationEntity self;

    public StationStationShiJianQiangBoBaoProcessTask(GromaWorldContext ctx, StationEntity self) {
        super(ctx, self, "dv:designView_2700be1b87c247fb889fcbc5864acb29", "车站事件墙播报", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 车站事件墙播报");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_2700be1b87c247fb889fcbc5864acb29", "2dfb54b219e34284af0ac134a6b2bbce", "车站事件墙播报", "Station", "车站", "瞬时算子", false, "");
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
                fireLineProbe("473bf9bb504c46cf8d9424e4276361d0");
                // 调用瞬时子过程：积水状态播报 名称 = 本对象.名称; 积水状态 = 本对象.积水状态;
                if (!spawnOrRun(0, new WaterloggingStateBoBaoProcessTask(ctx, self.getName(), self.getWaterloggingState()))) return false;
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
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
    }
}
