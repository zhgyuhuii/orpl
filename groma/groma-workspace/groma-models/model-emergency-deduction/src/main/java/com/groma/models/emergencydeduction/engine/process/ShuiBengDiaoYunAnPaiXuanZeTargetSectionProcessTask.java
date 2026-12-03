package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.XuanZeTargetSectionRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：选择目标区间（方圆过程原名：选择目标区间；宿主对象：水泵调运安排）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "82ff79e0d8d24c82b25936a5ed9a64fd",
        zhName = "选择目标区间",
        kind = "PROCESS_TASK"
)
public final class ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：水泵调运安排）
     */
    private final ShuiBengDiaoYunAnPaiEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final XuanZeTargetSectionRuntimeBO frame = new XuanZeTargetSectionRuntimeBO();

    public ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        super(ctx, self, "dv:designView_c4ac997e396a44ab9f5fc1b1e9fd3dad", "选择目标区间", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 选择目标区间");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_c4ac997e396a44ab9f5fc1b1e9fd3dad", "82ff79e0d8d24c82b25936a5ed9a64fd", "选择目标区间", "ShuiBengDiaoYunAnPai", "水泵调运安排", "瞬时算子", false, "");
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
                fireLineProbe("f7d7ce35b9af4e01b9fccc73c7245d23");
                // 取消指向（assignment.clearRef） 对象 = 本对象.水泵部署区间关联; 写出: 对象 → 本对象.水泵部署区间关联;
                self.setShuiBengBuShuSectionRelation(null, ctx);
            }
            case 1 -> {
                fireLineProbe("9ea3bdb45b5a46f1968634e23de2498a");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.区间标识; 写出: 元素 → 本对象.目标区间;
                long v0 = self.getSectionIdentifier();
                MetroSectionEntity r = (MetroSectionEntity) BuiltinTools.getByIndex((List<MetroSectionEntity>) ctx.namedCollection("a89efdf32b1a408896efe98f40c61e45"), v0);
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
                self.setTargetSection(frame.getOut1(), ctx);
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
