package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.BoBaoContentZhengLiRuntimeBO2;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：播报内容整理（方圆过程原名：播报内容整理；宿主对象：地铁内涝应急推演系统）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "bfca716e4f5a405c8374a7efe1bf6f0f",
        zhName = "播报内容整理",
        kind = "PROCESS_TASK"
)
public final class DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：地铁内涝应急推演系统）
     */
    private final DiTieNeiLaoYingJiTuiYanXiTongEntity self;

    /**
     * 非空输入形参：列车名称
     */
    private String trainName;

    /**
     * 非空输入形参：线路名称
     */
    private String lineName;

    /**
     * 输出形参：正文
     */
    private String zhengWen;

    /**
     * 非空输入形参：车站名称
     */
    private String stationName;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final BoBaoContentZhengLiRuntimeBO2 frame = new BoBaoContentZhengLiRuntimeBO2();

    public DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiProcessTask(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self, String trainName, String lineName,
            String zhengWen, String stationName) {
        super(ctx, self, "dv:designView_a6e4f4aad47740949ede64f4e67291d9", "播报内容整理", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 播报内容整理");
        this.self = self;
        this.trainName = trainName;
        this.lineName = lineName;
        this.zhengWen = zhengWen;
        this.stationName = stationName;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_a6e4f4aad47740949ede64f4e67291d9", "bfca716e4f5a405c8374a7efe1bf6f0f", "播报内容整理", "DiTieNeiLaoYingJiTuiYanXiTong", "地铁内涝应急推演系统", "瞬时算子", false, "");
    }

    private void setTrainName(String value) {
        this.trainName = value;
    }

    /**
     * 非空输入形参：列车名称
     */
    public String getTrainName() {
        return this.trainName;
    }

    private void setLineName(String value) {
        this.lineName = value;
    }

    /**
     * 非空输入形参：线路名称
     */
    public String getLineName() {
        return this.lineName;
    }

    private void setZhengWen(String value) {
        this.zhengWen = value;
    }

    /**
     * 输出形参：正文
     */
    public String getZhengWen() {
        return this.zhengWen;
    }

    private void setStationName(String value) {
        this.stationName = value;
    }

    /**
     * 非空输入形参：车站名称
     */
    public String getStationName() {
        return this.stationName;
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
                fireLineProbe("f28f22bfff10433988781a416cf3749a");
                // 拼接文本（text.splicingText） 文本1 = 列车名称; 文本2 = 定值bbc60b9f0b444a2f8c0e32cdc88e47e6; 文本3 = 线路名称;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("928dc07fa3814867aeb83e58b0d68a46");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值4cf8504824704198bf8e88fd05beeaea; 文本3 = 车站名称;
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
                activate(1);
            }
            case 1 -> {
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
        slots.put("trainName", GromaValues.encode(this.trainName));
        slots.put("lineName", GromaValues.encode(this.lineName));
        slots.put("stationName", GromaValues.encode(this.stationName));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.trainName = GromaValues.toText(slots.get("trainName"));
        this.lineName = GromaValues.toText(slots.get("lineName"));
        this.stationName = GromaValues.toText(slots.get("stationName"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
