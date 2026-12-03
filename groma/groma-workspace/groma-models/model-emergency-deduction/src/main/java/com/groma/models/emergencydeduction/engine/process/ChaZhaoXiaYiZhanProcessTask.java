package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ChaZhaoXiaYiZhanRuntimeBO;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：查找下一站（方圆过程原名：查找下一站；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "83e884099f1740a2b714d1cf935ea7b9",
        zhName = "查找下一站",
        kind = "PROCESS_TASK"
)
public final class ChaZhaoXiaYiZhanProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 输出形参：是否找到
     */
    private boolean found;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ChaZhaoXiaYiZhanRuntimeBO frame = new ChaZhaoXiaYiZhanRuntimeBO();

    public ChaZhaoXiaYiZhanProcessTask(GromaWorldContext ctx, boolean found) {
        super(ctx, null, "dv:designView_ea55ab213d4f4cc79adcab72d80e7bc8", "查找下一站", TIMING);
        this.found = found;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_ea55ab213d4f4cc79adcab72d80e7bc8", "83e884099f1740a2b714d1cf935ea7b9", "查找下一站", "", "独立过程", "瞬时算子", false, "");
    }

    private void setFound(boolean value) {
        this.found = value;
    }

    /**
     * 输出形参：是否找到
     */
    public boolean getFound() {
        return this.found;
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
                fireLineProbe("3e4b3d3410ce44a09719f136e8bc80d6");
                // 等于（compare.eq） b = 里程增大方向;
                Object v0 = null;
                Boolean v1 = true;
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("d9e35881ff3f4ea0af00df7b6758c37c");
                // 赋值（assignment.assign） a = 里程减小方向; 写出: b → 方向系数;
                long v0 = -1L;
                long r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("7a685966826948b09f3c55af13e7f2a9");
                // 赋值（assignment.assign） a = 里程增大方向; 写出: b → 方向系数;
                long v0 = 1L;
                long r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("299fa37f552f4a5bafe350b8d0e34316");
                // 大于等于（compare.ge） b = 车站标识;
                double v0 = BuiltinTools.toDoubleValue(null);
                double v1 = frame.getStationIdentifier();
                boolean r = v0 >= v1;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("44b270b811004ef8a4a086a1b29dd236");
                // 大于（compare.gt） a = 最近距离; b = 定值584ce308543241a398762b3685167615;
                double v0 = frame.getNearestDistance();
                double v1 = 0L;
                boolean r = v0 > v1;
                frame.setOut4(r);
            }
            case 5 -> {
                fireLineProbe("4aa8d6ae737f4be38dd4ff614683d02f");
                // 赋值（assignment.assign） a = 未找到; 写出: b → 是否找到;
                boolean v0 = false;
                boolean r = v0;
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("7e78e861038a453ea3da2e07f34825d7");
                // 赋值（assignment.assign） a = 找到; 写出: b → 是否找到;
                boolean v0 = true;
                boolean r = v0;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("b5e1f6a82fb842c78044f688f56bcf31");
                // 减（arithmetic.minus）
                double v0 = BuiltinTools.toDoubleValue(null);
                double v1 = BuiltinTools.toDoubleValue(null);
                double r = v0 - v1;
                frame.setOut7(r);
            }
            case 8 -> {
                fireLineProbe("9099264229cf4ce5ac23d156c8d7cad1");
                // 乘（arithmetic.multiply） a = 减.c; b = 方向系数; 写出: c → 候选距离;
                double v0 = BuiltinTools.toDoubleValue(frame.getOut7());
                double v1 = frame.getDirectionFactor();
                double r = v0 * v1;
                frame.setOut8(r);
            }
            case 9 -> {
                fireLineProbe("61b23176e42b4796b71d489080947c4d");
                // 赋值（assignment.assign）
                Object v0 = null;
                Object r = v0;
            }
            case 10 -> {
                fireLineProbe("646b87d004a54fcd98dbd9aeca7689fb");
                // 大于（compare.gt） a = 候选距离; b = 定值584ce308543241a398762b3685167615;
                double v0 = frame.getCandidateDistance();
                double v1 = 0L;
                boolean r = v0 > v1;
                frame.setOut10(r);
            }
            case 11 -> {
                fireLineProbe("2f8697ebc5634e1ebe62f8ca8e667bcf");
                // 赋值（assignment.assign） a = 候选距离; 写出: b → 最近距离;
                double v0 = frame.getCandidateDistance();
                double r = v0;
                frame.setOut11(r);
            }
            case 12 -> {
                fireLineProbe("aa2e0109ddca4106966ab44492027713");
                // 递增（automatic.inc） a = 车站标识; 写出: a → 车站标识;
                long v0 = frame.getStationIdentifier();
                frame.setStationIdentifier(v0 + 1L);
            }
            case 13 -> {
                fireLineProbe("d3fdffa434434a36b322ede8a1e9e9b0");
                // 等于（compare.eq） a = 最近距离; b = 定值584ce308543241a398762b3685167615;
                Double v0 = frame.getNearestDistance();
                Long v1 = 0L;
                boolean r = BuiltinTools.eq(v0, v1);
                frame.setOut13(r);
            }
            case 14 -> {
                fireLineProbe("8b09efd994ce45b08dc7a4461a3eaed0");
                // 小于（compare.lt） a = 候选距离; b = 最近距离;
                double v0 = frame.getCandidateDistance();
                double v1 = frame.getNearestDistance();
                boolean r = v0 < v1;
                frame.setOut14(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                if (!(frame.getOut0())) {
                    activate(1);
                }
                if (frame.getOut0()) {
                    activate(2);
                }
            }
            case 1 -> {
                frame.setDirectionFactor(frame.getOut1());
                activate(3);
            }
            case 2 -> {
                frame.setDirectionFactor(frame.getOut2());
                activate(3);
            }
            case 3 -> {
                if (!(frame.getOut3())) {
                    activate(4);
                }
            }
            case 4 -> {
                if (!(frame.getOut4())) {
                    activate(5);
                }
                if (frame.getOut4()) {
                    activate(6);
                }
            }
            case 5 -> {
                this.found = frame.getOut5();
            }
            case 6 -> {
                this.found = frame.getOut6();
            }
            case 7 -> {
                activate(8);
            }
            case 8 -> {
                frame.setCandidateDistance(BuiltinTools.toDoubleValue(frame.getOut8()));
                activate(10);
            }
            case 9 -> {
                activate(12);
            }
            case 10 -> {
                if (!(frame.getOut10())) {
                    activate(12);
                }
                if (frame.getOut10()) {
                    activate(13);
                }
            }
            case 11 -> {
                frame.setNearestDistance(frame.getOut11());
                activate(9);
            }
            case 12 -> {
                activate(3);
            }
            case 13 -> {
                if (frame.getOut13()) {
                    activate(11);
                }
                if (!(frame.getOut13())) {
                    activate(14);
                }
            }
            case 14 -> {
                if (frame.getOut14()) {
                    activate(11);
                }
                if (!(frame.getOut14())) {
                    activate(12);
                }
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
