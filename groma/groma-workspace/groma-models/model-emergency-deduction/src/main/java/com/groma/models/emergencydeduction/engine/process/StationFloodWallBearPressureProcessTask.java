package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.FloodWallBearPressureRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.enums.FloodWallStateEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：挡水墙承受水压（方圆过程原名：挡水墙承受水压；宿主对象：车站）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "9543a258c6704e0db6587002aecbca33",
        zhName = "挡水墙承受水压",
        kind = "PROCESS_TASK"
)
public final class StationFloodWallBearPressureProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：车站）
     */
    private final StationEntity self;

    /**
     * 非空输入形参：本步秒数
     */
    private long stepSeconds;

    /**
     * 非空输入形参：区域水面高程
     */
    private double areaWaterLevel;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final FloodWallBearPressureRuntimeBO frame = new FloodWallBearPressureRuntimeBO();

    public StationFloodWallBearPressureProcessTask(GromaWorldContext ctx, StationEntity self,
            long stepSeconds, double areaWaterLevel) {
        super(ctx, self, "dv:designView_6d7581281748440a9fd44432d4eb41c5", "挡水墙承受水压", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 挡水墙承受水压");
        this.self = self;
        this.stepSeconds = stepSeconds;
        this.areaWaterLevel = areaWaterLevel;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_6d7581281748440a9fd44432d4eb41c5", "9543a258c6704e0db6587002aecbca33", "挡水墙承受水压", "Station", "车站", "瞬时算子", false, "");
    }

    private void setStepSeconds(long value) {
        this.stepSeconds = value;
    }

    /**
     * 非空输入形参：本步秒数
     */
    public long getStepSeconds() {
        return this.stepSeconds;
    }

    private void setAreaWaterLevel(double value) {
        this.areaWaterLevel = value;
    }

    /**
     * 非空输入形参：区域水面高程
     */
    public double getAreaWaterLevel() {
        return this.areaWaterLevel;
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
    protected boolean isSlowToolNode(int pc) {
        return pc == 3;
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("ccb19e015f8447ecb482ffc160bb7066");
                // 等于（compare.eq） a = 本对象.挡水墙状态; b = 挡水墙完好;
                FloodWallStateEnum v0 = self.getFloodWallState();
                FloodWallStateEnum v1 = frame.getFloodWallIntact();
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("7b76e2a68a764cb39b10d01bdf9cf60c");
                // 加（arithmetic.add） a = 本对象.挡水墙顶高程; b = 本对象.失效超高阈值; 写出: c → 失效判定高程;
                double v0 = self.getFloodWallTopElevation();
                double v1 = self.getFailureThreshold();
                double r = v0 + v1;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("bc4d4c5de88449abacb6ed3b8c51fa17");
                // 大于等于（compare.ge） a = 区域水面高程; b = 失效判定高程;
                double v0 = this.areaWaterLevel;
                double v1 = frame.getFailureJudgeElevation();
                boolean r = v0 >= v1;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("f23e95b743fe4de18aff68f98ef0e31f");
                // 按值递增（automatic.incByVal） a = 本对象.超限累计时间; b = 本步秒数; 写出: a → 本对象.超限累计时间;
                double v0 = self.getOverlimitDuration();
                double v1 = this.stepSeconds;
                self.setOverlimitDuration(v0 + v1, ctx);
            }
            case 4 -> {
                fireLineProbe("e1c9362bba404ee8ad4bd67b8ff84a46");
                // 清空（assignment.clear） a = 本对象.超限累计时间; 写出: a → 本对象.超限累计时间;
                self.setOverlimitDuration(0.0D, ctx);
            }
            case 5 -> {
                fireLineProbe("e31c725fcf0b48b197f6c557b1d6f71a");
                // 大于等于（compare.ge） a = 本对象.超限累计时间; b = 本对象.失效持续时间;
                double v0 = self.getOverlimitDuration();
                double v1 = self.getFailureDuration();
                boolean r = v0 >= v1;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("02295be377fa48c698a5f5b9d24d96db");
                // 调用瞬时子过程：挡水墙失效
                if (!spawnOrRun(6, new StationFloodWallFailureProcessTask(ctx, self))) return false;
            }
            case 7 -> {
                fireLineProbe("324c29cbecd644d987be95a7d8e1fd38");
                // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值dbf7e54f93e441a28c30e8efb86a8462;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut7(r);
            }
            case 8 -> {
                fireLineProbe("d0490e36cba8469095c970678f965a77");
                // 调用瞬时子过程：关键事件记录 事件级别 = 事件级别; 事件内容 = 拼接文本.结果文本;
                if (!spawnOrRun(8, new GuanKeyShiJianRecordProcessTask(ctx, frame.getOut7(), frame.getShiJianJiBie()))) return false;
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
                frame.setFailureJudgeElevation(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                if (frame.getOut2()) {
                    activate(3);
                }
                if (!(frame.getOut2())) {
                    activate(4);
                }
            }
            case 3 -> {
                activate(5);
            }
            case 4 -> {
            }
            case 5 -> {
                if (frame.getOut5()) {
                    activate(6);
                }
            }
            case 6 -> {
                // 输出转换：挡水墙完好 → 失效
                frame.setFloodWallIntact(FloodWallStateEnum.FAILED);
                activate(7);
            }
            case 7 -> {
                activate(8);
            }
            case 8 -> {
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
        slots.put("stepSeconds", GromaValues.encode(this.stepSeconds));
        slots.put("areaWaterLevel", GromaValues.encode(this.areaWaterLevel));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("stepSeconds") != null) this.stepSeconds = GromaValues.toLong(slots.get("stepSeconds"));
        if (slots.get("areaWaterLevel") != null) this.areaWaterLevel = GromaValues.toDouble(slots.get("areaWaterLevel"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
