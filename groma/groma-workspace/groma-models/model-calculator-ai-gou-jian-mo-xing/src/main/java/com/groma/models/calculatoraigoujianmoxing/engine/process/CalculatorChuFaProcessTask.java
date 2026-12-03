package com.groma.models.calculatoraigoujianmoxing.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.bo.ChuFaRuntimeBO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：除法（方圆过程原名：除法；宿主对象：计算器）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "54758b0729ed4c77a54775993a005175",
        zhName = "除法",
        kind = "PROCESS_TASK"
)
public final class CalculatorChuFaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：计算器）
     */
    private final CalculatorEntity self;

    /**
     * 非空输入形参：数a
     */
    private double shuA;

    /**
     * 非空输入形参：数b
     */
    private double shuB;

    /**
     * 输出形参：结果
     */
    private double result;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ChuFaRuntimeBO frame = new ChuFaRuntimeBO();

    public CalculatorChuFaProcessTask(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result) {
        super(ctx, self, "dv:designView_53369738b3f749809bc8a43f3db69b1a", "除法", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 除法");
        this.self = self;
        this.shuA = shuA;
        this.shuB = shuB;
        this.result = result;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_53369738b3f749809bc8a43f3db69b1a", "54758b0729ed4c77a54775993a005175", "除法", "Calculator", "计算器", "瞬时算子", false, "计算两个数的商");
    }

    private void setShuA(double value) {
        this.shuA = value;
    }

    /**
     * 非空输入形参：数a
     */
    public double getShuA() {
        return this.shuA;
    }

    private void setShuB(double value) {
        this.shuB = value;
    }

    /**
     * 非空输入形参：数b
     */
    public double getShuB() {
        return this.shuB;
    }

    private void setResult(double value) {
        this.result = value;
    }

    /**
     * 输出形参：结果
     */
    public double getResult() {
        return this.result;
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
                fireLineProbe("2ec5539a3885469eb16ff596d60f7958");
                // 除（arithmetic.divide） a = 数a; b = 数b; 写出: c → 结果;
                double v0 = this.shuA;
                double v1 = this.shuB;
                double r = BuiltinTools.divide(v0, v1);
                frame.setOut0(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                this.result = frame.getOut0();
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
        slots.put("shuA", GromaValues.encode(this.shuA));
        slots.put("shuB", GromaValues.encode(this.shuB));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("shuA") != null) this.shuA = GromaValues.toDouble(slots.get("shuA"));
        if (slots.get("shuB") != null) this.shuB = GromaValues.toDouble(slots.get("shuB"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
