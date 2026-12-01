package com.groma.models.emergencydeductionbe0c4252.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.bo.WaterloggingChangeRuntimeBO;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum;
import java.lang.Math;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：积水变化（方圆过程原名：积水变化；宿主对象：车站）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "a3ae31f2fca0416db515dbbd5359819f",
        zhName = "积水变化",
        kind = "PROCESS_TASK"
)
public final class StationWaterloggingChangeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站）
     */
    private final StationEntity self;

    /**
     * 非空输入形参：水量变化值
     */
    private double waterVolumeDelta;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final WaterloggingChangeRuntimeBO frame = new WaterloggingChangeRuntimeBO();

    public StationWaterloggingChangeProcessTask(GromaWorldContext ctx, StationEntity self,
            double waterVolumeDelta) {
        super(ctx, self, "dv:designView_01bf4908738a4597bfd802be4ea3af89", "积水变化", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 积水变化");
        this.self = self;
        this.waterVolumeDelta = waterVolumeDelta;
    }

    private void setWaterVolumeDelta(double value) {
        this.waterVolumeDelta = value;
    }

    /**
     * 非空输入形参：水量变化值
     */
    public double getWaterVolumeDelta() {
        return this.waterVolumeDelta;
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
                fireLineProbe("a7b8ad020e554a0a83472abb9805b594");
                // 加（arithmetic.add） a = 本对象.站内积水量; b = 水量变化值;
                double v0 = self.getStationWaterVolume();
                double v1 = this.waterVolumeDelta;
                double r = v0 + v1;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("fae5a14c1c6f479abc2664bed512febb");
                // 取大（arithmetic.max） a = 加.c; b = 定值69ffe6aafc6a4abfbf16fbbcff3a0c57; 写出: c → 本对象.站内积水量;
                double v0 = frame.getOut0();
                double v1 = 0.0D;
                double r = Math.max(v0, v1);
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("8463373d347e46709ded1a79e141bc2b");
                // 除（arithmetic.divide） a = 本对象.站内积水量; b = 本对象.等效蓄水面积; 写出: c → 本对象.站内水深;
                double v0 = self.getStationWaterVolume();
                double v1 = self.getEquivalentStorageArea();
                double r = BuiltinTools.divide(v0, v1);
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("35bbb9e5fbe145a5ab33d67a33923041");
                // 大于（compare.gt） a = 本对象.站内水深; b = 定值69ffe6aafc6a4abfbf16fbbcff3a0c57;
                double v0 = self.getStationWaterDepth();
                double v1 = 0.0D;
                boolean r = v0 > v1;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("49ad9471584d48148ca42ac0cf45b36e");
                // 调用瞬时子过程：车站有积水
                if (!spawnOrRun(4, new StationStationHasWaterloggingProcessTask(ctx, self))) return false;
            }
            case 5 -> {
                fireLineProbe("d319ab785af241e294ca8568fd053477");
                // 调用瞬时子过程：车站无积水
                if (!spawnOrRun(5, new StationStationNoWaterloggingProcessTask(ctx, self))) return false;
            }
            case 6 -> {
                fireLineProbe("b9ce3a1a0b6442799eacd128c945e0ac");
                // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值b71542c19a3c4449b1bb15fefa5219c9; 文本3 = 本对象.积水状态;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("88f850be3f264ed687287623dd43e26b");
                // 调用瞬时子过程：关键事件记录 事件级别 = 事件级别; 事件内容 = 拼接文本.结果文本;
                if (!spawnOrRun(7, new GuanKeyShiJianRecordProcessTask(ctx, frame.getOut6(), frame.getShiJianJiBie()))) return false;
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
                self.setStationWaterVolume(frame.getOut1(), ctx);
                activate(2);
            }
            case 2 -> {
                self.setStationWaterDepth(frame.getOut2(), ctx);
                activate(3);
            }
            case 3 -> {
                if (frame.getOut3()) {
                    activate(4);
                }
                if (!(frame.getOut3())) {
                    activate(5);
                }
            }
            case 4 -> {
                // 输出转换：本对象.积水状态 → 积水
                self.setWaterloggingState(WaterloggingStateEnum.WATERLOGGING, ctx);
                activate(6);
            }
            case 5 -> {
                // 输出转换：本对象.积水状态 → 无积水
                self.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING, ctx);
                activate(6);
            }
            case 6 -> {
                activate(7);
            }
            case 7 -> {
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
        slots.put("waterVolumeDelta", GromaValues.encode(this.waterVolumeDelta));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("waterVolumeDelta") != null) this.waterVolumeDelta = GromaValues.toDouble(slots.get("waterVolumeDelta"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
