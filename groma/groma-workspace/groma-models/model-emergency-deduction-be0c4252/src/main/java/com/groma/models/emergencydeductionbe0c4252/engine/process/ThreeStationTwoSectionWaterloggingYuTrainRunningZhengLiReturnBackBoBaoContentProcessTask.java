package com.groma.models.emergencydeductionbe0c4252.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.bo.ZhengLiReturnBackBoBaoContentRuntimeBO;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：整理折返播报内容（方圆过程原名：整理折返播报内容；宿主对象：三站两区间积水与列车运行）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "3ecd0c702c284dc5ab8541fba5a9d4cc",
        zhName = "整理折返播报内容",
        kind = "PROCESS_TASK"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：三站两区间积水与列车运行）
     */
    private final ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self;

    /**
     * 非空输入形参：列车名
     */
    private String trainMing;

    /**
     * 非空输入形参：线路名
     */
    private String lineMing;

    /**
     * 输出形参：内容
     */
    private String content;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ZhengLiReturnBackBoBaoContentRuntimeBO frame = new ZhengLiReturnBackBoBaoContentRuntimeBO();

    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainMing, String lineMing, String content) {
        super(ctx, self, "dv:designView_705591477a384af6a9f65d213654fbf0", "整理折返播报内容", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 整理折返播报内容");
        this.self = self;
        this.trainMing = trainMing;
        this.lineMing = lineMing;
        this.content = content;
    }

    private void setTrainMing(String value) {
        this.trainMing = value;
    }

    /**
     * 非空输入形参：列车名
     */
    public String getTrainMing() {
        return this.trainMing;
    }

    private void setLineMing(String value) {
        this.lineMing = value;
    }

    /**
     * 非空输入形参：线路名
     */
    public String getLineMing() {
        return this.lineMing;
    }

    private void setContent(String value) {
        this.content = value;
    }

    /**
     * 输出形参：内容
     */
    public String getContent() {
        return this.content;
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
                fireLineProbe("69ca55a829b64a6c9da82858d9f47c15");
                // 拼接文本（text.splicingText） 文本1 = 列车名; 文本2 = 定值7dcfba6c627048f4aa182d8bff4d8889; 文本3 = 线路名; 写出: 结果文本 → 内容;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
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
                this.content = frame.getOut0();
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
        slots.put("trainMing", GromaValues.encode(this.trainMing));
        slots.put("lineMing", GromaValues.encode(this.lineMing));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.trainMing = GromaValues.toText(slots.get("trainMing"));
        this.lineMing = GromaValues.toText(slots.get("lineMing"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
