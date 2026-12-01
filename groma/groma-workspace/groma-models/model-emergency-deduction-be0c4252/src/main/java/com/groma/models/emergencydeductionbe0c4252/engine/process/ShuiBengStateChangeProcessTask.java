package com.groma.models.emergencydeductionbe0c4252.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.bo.ShuiBengStateChangeRuntimeBO;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：水泵状态变化（方圆过程原名：水泵状态变化；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "6bb70738689f40b4a136eedebd43be4d",
        zhName = "水泵状态变化",
        kind = "PROCESS_TASK"
)
public final class ShuiBengStateChangeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：名称
     */
    private String name;

    /**
     * 非空输入形参：水泵运行状态
     */
    private ShuiBengRunningStateEnum shuiBengRunningState;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ShuiBengStateChangeRuntimeBO frame = new ShuiBengStateChangeRuntimeBO();

    public ShuiBengStateChangeProcessTask(GromaWorldContext ctx, String name,
            ShuiBengRunningStateEnum shuiBengRunningState) {
        super(ctx, null, "dv:designView_f028f98f67424123b2d6c9451de6ff68", "水泵状态变化", TIMING);
        this.name = name;
        this.shuiBengRunningState = shuiBengRunningState;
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

    private void setShuiBengRunningState(ShuiBengRunningStateEnum value) {
        this.shuiBengRunningState = value;
    }

    /**
     * 非空输入形参：水泵运行状态
     */
    public ShuiBengRunningStateEnum getShuiBengRunningState() {
        return this.shuiBengRunningState;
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
                fireLineProbe("af865963a99b43ba84707a8f6bbd9419");
                // 拼接文本（text.splicingText） 文本1 = 名称; 文本2 = 定值0181aa7ad0e5498885999c99f08423fa; 文本3 = 水泵运行状态;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("99b7906c595840f386a356318406ac13");
                // 调用瞬时子过程：打印 输入内容 = 拼接文本.结果文本;
                if (!spawnOrRun(1, new DaYinDaYinProcessTask(ctx, (DaYinEntity) ctx.namedInstance("06f1e7a9bf2c49caa7c83196fd3024b3"), frame.getOut0()))) return false;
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
        if (this.shuiBengRunningState == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("name", GromaValues.encode(this.name));
        slots.put("shuiBengRunningState", GromaValues.encode(this.shuiBengRunningState));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.name = GromaValues.toText(slots.get("name"));
        this.shuiBengRunningState = slots.get("shuiBengRunningState") == null ? null : GromaValues.toEnum(ShuiBengRunningStateEnum.class, slots.get("shuiBengRunningState"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
