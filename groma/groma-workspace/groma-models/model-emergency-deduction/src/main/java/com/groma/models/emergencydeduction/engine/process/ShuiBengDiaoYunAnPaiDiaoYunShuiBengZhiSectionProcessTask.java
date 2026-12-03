package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DiaoYunShuiBengZhiSectionRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.enums.ShuiBengDiaoYunStateEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：调运水泵至区间（方圆过程原名：调运水泵至区间；宿主对象：水泵调运安排）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "d46371c80e74483281015518d991c1ec",
        zhName = "调运水泵至区间",
        kind = "PROCESS_TASK"
)
public final class ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：水泵调运安排）
     */
    private final ShuiBengDiaoYunAnPaiEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DiaoYunShuiBengZhiSectionRuntimeBO frame = new DiaoYunShuiBengZhiSectionRuntimeBO();

    public ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        super(ctx, self, "dv:designView_23f5c944d1b14bc8b5dc0ecf9a64842d", "调运水泵至区间", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 调运水泵至区间");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_23f5c944d1b14bc8b5dc0ecf9a64842d", "d46371c80e74483281015518d991c1ec", "调运水泵至区间", "ShuiBengDiaoYunAnPai", "水泵调运安排", "耗时过程", true, "");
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
                fireLineProbe("e2ba06cdb21c487795a6d7a0572c4d3e");
                // 等于（compare.eq） a = 本对象.调运水泵.调运状态; b = 待命;
                ShuiBengDiaoYunStateEnum v0 = self.getDiaoYunShuiBeng().getSuspensionState();
                ShuiBengDiaoYunStateEnum v1 = frame.getDaiMing();
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("b46f4871abee4a37817bd38beb1d1714");
                // 赋值（assignment.assign） a = 调运中; 写出: b → 本对象.调运水泵.调运状态;
                ShuiBengDiaoYunStateEnum v0 = frame.getSuspension();
                ShuiBengDiaoYunStateEnum r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("15e63f45a67a41b78c68a98dbf3a8a5a");
                // 调用瞬时子过程：经历调运耗时
                if (!spawnOrRun(2, new ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask(ctx, self))) return false;
            }
            case 3 -> {
                fireLineProbe("5a1457a9ddb1401584134c6dc3fcf581");
                // 指向（assignment.assignRef） a = 本对象.目标区间; 写出: b → 临时部署关联.地铁区间;
                MetroSectionEntity v0 = self.getTargetSection();
                MetroSectionEntity r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("ef7a1a7ecbc047d78d9cfcee90f53d97");
                // 指向（assignment.assignRef） a = 本对象.调运水泵; 写出: b → 临时部署关联.移动水泵;
                YiDongShuiBengEntity v0 = self.getDiaoYunShuiBeng();
                YiDongShuiBengEntity r = v0;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("f397bc6a59544373b7e7d6d3a7441275");
                // 赋值（assignment.assign） a = 已到位; 写出: b → 本对象.调运水泵.调运状态;
                ShuiBengDiaoYunStateEnum v0 = frame.getFound();
                ShuiBengDiaoYunStateEnum r = v0;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("61d782191fe447799e1fe6bb579237cf");
                // 指向（assignment.assignRef） a = 临时部署关联; 写出: b → 本对象.水泵部署区间关联;
                SectionYuYiDongShuiBengEntity v0 = frame.getTempBuShuRelation();
                SectionYuYiDongShuiBengEntity r = v0;
                frame.setOut6(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                if (frame.getOut0()) {
                    activate(1);
                }
            }
            case 1 -> {
                self.getDiaoYunShuiBeng().setSuspensionState(frame.getOut1(), ctx);
                activateAfter(2, 300L);
            }
            case 2 -> {
                // 生成：临时部署关联
                frame.setTempBuShuRelation(ctx.spawn(new SectionYuYiDongShuiBengEntity(ctx.nextInstanceId("SectionYuYiDongShuiBeng"))));
                activate(3);
            }
            case 3 -> {
                frame.getTempBuShuRelation().setMetroSection(frame.getOut3(), ctx);
                activate(4);
            }
            case 4 -> {
                frame.getTempBuShuRelation().setYiDongShuiBeng(frame.getOut4(), ctx);
                activate(5);
            }
            case 5 -> {
                self.getDiaoYunShuiBeng().setSuspensionState(frame.getOut5(), ctx);
                activate(6);
            }
            case 6 -> {
                self.setShuiBengBuShuSectionRelation(frame.getOut6(), ctx);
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
