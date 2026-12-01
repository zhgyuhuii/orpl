package com.groma.models.emergencydeductionbe0c4252.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.bo.XuanZeTargetStationRuntimeBO;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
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
                fireLineProbe("d30ae08cfc0f47f1b9037ff4c3b15649");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.车站标识; 写出: 元素 → 本对象.目标车站;
                long v0 = self.getStationIdentifier();
                StationEntity r = (StationEntity) BuiltinTools.getByIndex((List<StationEntity>) ctx.namedCollection("b58991f6b07d4a36af5d26a8233338b1"), v0);
                frame.setOut1(r);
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
                self.setTargetStation(frame.getOut1(), ctx);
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
