package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：整理到达终点站播报内容（方圆过程原名：整理到达终点站播报内容；宿主对象：地铁内涝应急推演系统）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "51a2b61944f348dfa72d9a6a42c2c196",
        zhName = "整理到达终点站播报内容",
        kind = "PROCESS_TASK"
)
public final class DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：地铁内涝应急推演系统）
     */
    private final DiTieNeiLaoYingJiTuiYanXiTongEntity self;

    /**
     * 非空输入形参：列车名
     */
    private String train;

    /**
     * 非空输入形参：线路名
     */
    private String lineWithStation;

    /**
     * 输出形参：内容
     */
    private String content;

    /**
     * 非空输入形参：车站名
     */
    private String stationEvacuation;

    public DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentProcessTask(
            GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self, String train,
            String lineWithStation, String content, String stationEvacuation) {
        super(ctx, self, "dv:designView_aa571591f300467d846484a4abf063d8", "整理到达终点站播报内容", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 整理到达终点站播报内容");
        this.self = self;
        this.train = train;
        this.lineWithStation = lineWithStation;
        this.content = content;
        this.stationEvacuation = stationEvacuation;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_aa571591f300467d846484a4abf063d8", "51a2b61944f348dfa72d9a6a42c2c196", "整理到达终点站播报内容", "DiTieNeiLaoYingJiTuiYanXiTong", "地铁内涝应急推演系统", "瞬时算子", false, "");
    }

    private void setTrain(String value) {
        this.train = value;
    }

    /**
     * 非空输入形参：列车名
     */
    public String getTrain() {
        return this.train;
    }

    private void setLineWithStation(String value) {
        this.lineWithStation = value;
    }

    /**
     * 非空输入形参：线路名
     */
    public String getLineWithStation() {
        return this.lineWithStation;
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

    private void setStationEvacuation(String value) {
        this.stationEvacuation = value;
    }

    /**
     * 非空输入形参：车站名
     */
    public String getStationEvacuation() {
        return this.stationEvacuation;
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
                fireLineProbe("a9f35068f89a407bb713a6e96f0565db");
                // 拼接文本（text.splicingText）
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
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
        slots.put("train", GromaValues.encode(this.train));
        slots.put("lineWithStation", GromaValues.encode(this.lineWithStation));
        slots.put("stationEvacuation", GromaValues.encode(this.stationEvacuation));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.train = GromaValues.toText(slots.get("train"));
        this.lineWithStation = GromaValues.toText(slots.get("lineWithStation"));
        this.stationEvacuation = GromaValues.toText(slots.get("stationEvacuation"));
    }
}
