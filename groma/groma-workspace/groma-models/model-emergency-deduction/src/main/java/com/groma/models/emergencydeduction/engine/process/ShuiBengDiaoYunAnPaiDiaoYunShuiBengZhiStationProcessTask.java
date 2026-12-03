package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DiaoYunShuiBengZhiStationRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.enums.ShuiBengDiaoYunStateEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：调运水泵至车站（方圆过程原名：调运水泵至车站；宿主对象：水泵调运安排）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "ad78404b0c1c449596865751579cec32",
        zhName = "调运水泵至车站",
        kind = "PROCESS_TASK"
)
public final class ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：水泵调运安排）
     */
    private final ShuiBengDiaoYunAnPaiEntity self;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DiaoYunShuiBengZhiStationRuntimeBO frame = new DiaoYunShuiBengZhiStationRuntimeBO();

    public ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        super(ctx, self, "dv:designView_f80cad42c0de442da0bb896bf78b7f81", "调运水泵至车站", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 调运水泵至车站");
        this.self = self;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_f80cad42c0de442da0bb896bf78b7f81", "ad78404b0c1c449596865751579cec32", "调运水泵至车站", "ShuiBengDiaoYunAnPai", "水泵调运安排", "耗时过程", true, "");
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
                fireLineProbe("3092b599ba1b48e08d752a488b74d277");
                // 等于（compare.eq） a = 本对象.调运水泵.调运状态; b = 待命;
                ShuiBengDiaoYunStateEnum v0 = self.getDiaoYunShuiBeng().getSuspensionState();
                ShuiBengDiaoYunStateEnum v1 = frame.getDaiMing();
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("e9795ac307b44aef898e86bfee2fb05e");
                // 赋值（assignment.assign） a = 调运中; 写出: b → 本对象.调运水泵.调运状态;
                ShuiBengDiaoYunStateEnum v0 = frame.getSuspension();
                ShuiBengDiaoYunStateEnum r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("e57e1f58211c4e0fb4503eb1e7e0bcae");
                // 调用瞬时子过程：经历调运耗时
                if (!spawnOrRun(2, new ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask2(ctx, self))) return false;
            }
            case 3 -> {
                fireLineProbe("845fe9bc63244b04945b0a7eaa11ec53");
                // 指向（assignment.assignRef） a = 本对象.目标车站; 写出: b → 临时部署关联.车站;
                StationEntity v0 = self.getTargetStation();
                StationEntity r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("b9373561a47845cabf6c11aa37857e4b");
                // 指向（assignment.assignRef） a = 本对象.调运水泵; 写出: b → 临时部署关联.移动水泵;
                YiDongShuiBengEntity v0 = self.getDiaoYunShuiBeng();
                YiDongShuiBengEntity r = v0;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("20cf81aa49244e6fae561678ccbe01a5");
                // 赋值（assignment.assign） a = 已到位; 写出: b → 本对象.调运水泵.调运状态;
                ShuiBengDiaoYunStateEnum v0 = frame.getFound();
                ShuiBengDiaoYunStateEnum r = v0;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("0fdf971fd2f7452cb804f4fb187955b1");
                // 指向（assignment.assignRef） a = 临时部署关联; 写出: b → 本对象.水泵部署车站关联;
                StationYuYiDongShuiBengEntity v0 = frame.getTempBuShuRelation();
                StationYuYiDongShuiBengEntity r = v0;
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
                frame.setTempBuShuRelation(ctx.spawn(new StationYuYiDongShuiBengEntity(ctx.nextInstanceId("StationYuYiDongShuiBeng"))));
                activate(3);
            }
            case 3 -> {
                frame.getTempBuShuRelation().setStation(frame.getOut3(), ctx);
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
                self.setShuiBengBuShuStationRelation(frame.getOut6(), ctx);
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
