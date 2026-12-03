package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.XuanZeTargetStationRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：选择目标车站（方圆过程原名：选择目标车站；宿主对象：水泵调运安排）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "8ed96d2ac61e477dab9881b138d3deb4",
        zhName = "选择目标车站",
        kind = "PROCESS_TASK"
)
public final class ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：水泵调运安排）
     */
    private final ShuiBengDiaoYunAnPaiEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final XuanZeTargetStationRuntimeBO frame = new XuanZeTargetStationRuntimeBO();

    public ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        super(ctx, self, "dv:designView_20429edae09c4d11990ce491ad93bbe7", "选择目标车站", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 选择目标车站");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_20429edae09c4d11990ce491ad93bbe7", "8ed96d2ac61e477dab9881b138d3deb4", "选择目标车站", "ShuiBengDiaoYunAnPai", "水泵调运安排", "瞬时算子", false, "");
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
                fireLineProbe("60e48c279af849a0bb92c11f25558a33");
                // 取消指向（assignment.clearRef） 对象 = 本对象.水泵部署车站关联; 写出: 对象 → 本对象.水泵部署车站关联;
                self.setShuiBengBuShuStationRelation(null, ctx);
            }
            case 1 -> {
                fireLineProbe("5e186e117c7a42c080da7c2af19b1c32");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.车站标识;
                long v0 = self.getStationIdentifier();
                StationEntity r = (StationEntity) BuiltinTools.getByIndex(self.getAllStation(), v0);
            }
            case 2 -> {
                fireLineProbe("84dc194b2bff4c088f9b12e99e388dc0");
                // 指向（assignment.assignRef） a = 选中车站;
                StationEntity v0 = frame.getIntermediateStation();
                StationEntity r = v0;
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
                activate(2);
            }
            case 2 -> {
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
}
