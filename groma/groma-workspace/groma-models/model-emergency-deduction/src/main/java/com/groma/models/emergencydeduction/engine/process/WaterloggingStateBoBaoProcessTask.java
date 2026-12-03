package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.WaterloggingStateBoBaoRuntimeBO;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：积水状态播报（方圆过程原名：积水状态播报；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "980ed12d959847118a7e83b1eb5370b5",
        zhName = "积水状态播报",
        kind = "PROCESS_TASK"
)
public final class WaterloggingStateBoBaoProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：名称
     */
    private String name;

    /**
     * 非空输入形参：积水状态
     */
    private WaterloggingStateEnum waterloggingState;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final WaterloggingStateBoBaoRuntimeBO frame = new WaterloggingStateBoBaoRuntimeBO();

    public WaterloggingStateBoBaoProcessTask(GromaWorldContext ctx, String name,
            WaterloggingStateEnum waterloggingState) {
        super(ctx, null, "dv:designView_3499083156bf4ca19ecdd6825eacd1d6", "积水状态播报", TIMING);
        this.name = name;
        this.waterloggingState = waterloggingState;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_3499083156bf4ca19ecdd6825eacd1d6", "980ed12d959847118a7e83b1eb5370b5", "积水状态播报", "", "独立过程", "瞬时算子", false, "");
    }

    private void setName(String value) {
        this.name = value;
    }

    /**
     * 非空输入形参：名称
     */
    public String getName() {
        return this.name;
    }

    private void setWaterloggingState(WaterloggingStateEnum value) {
        this.waterloggingState = value;
    }

    /**
     * 非空输入形参：积水状态
     */
    public WaterloggingStateEnum getWaterloggingState() {
        return this.waterloggingState;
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
                fireLineProbe("f012d3bae5e04478bb4a0c6769e9b778");
                // 拼接文本（text.splicingText） 文本1 = 名称; 文本2 = 定值2edbde97052946868ecdb19586c93741; 文本3 = 积水状态;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("1d3c47b677df42a1a4bc86aa49f41279");
                // 调用瞬时子过程：关键事件记录 事件级别 = 事件级别; 事件内容 = 拼接文本.结果文本;
                if (!spawnOrRun(1, new GuanKeyShiJianRecordProcessTask(ctx, frame.getOut0(), frame.getShiJianJiBie()))) return false;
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
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.waterloggingState == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("name", GromaValues.encode(this.name));
        slots.put("waterloggingState", GromaValues.encode(this.waterloggingState));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.name = GromaValues.toText(slots.get("name"));
        this.waterloggingState = slots.get("waterloggingState") == null ? null : GromaValues.toEnum(WaterloggingStateEnum.class, slots.get("waterloggingState"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
