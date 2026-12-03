package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ZhengLiStoppedAtStationEndBoBaoContentRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：整理停站结束播报内容（方圆过程原名：整理停站结束播报内容；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "00e1ecd0cd0e46d491fc84b4b8f0e89a",
        zhName = "整理停站结束播报内容",
        kind = "PROCESS_TASK"
)
public final class TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：车站名称
     */
    private String stationName;

    /**
     * 输出形参：播报正文
     */
    private String boBaoZhengWen;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ZhengLiStoppedAtStationEndBoBaoContentRuntimeBO frame = new ZhengLiStoppedAtStationEndBoBaoContentRuntimeBO();

    public TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask(GromaWorldContext ctx,
            TrainEntity self, String stationName, String boBaoZhengWen) {
        super(ctx, self, "dv:designView_27fbff3727ba4e6e88be81b347d199cd", "整理停站结束播报内容", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 整理停站结束播报内容");
        this.self = self;
        this.stationName = stationName;
        this.boBaoZhengWen = boBaoZhengWen;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_27fbff3727ba4e6e88be81b347d199cd", "00e1ecd0cd0e46d491fc84b4b8f0e89a", "整理停站结束播报内容", "Train", "列车", "瞬时算子", false, "");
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

    private void setBoBaoZhengWen(String value) {
        this.boBaoZhengWen = value;
    }

    /**
     * 输出形参：播报正文
     */
    public String getBoBaoZhengWen() {
        return this.boBaoZhengWen;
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
                fireLineProbe("4defcad5bd2c42febc598e21b27f4115");
                // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值f08ab11a34c4400e8bd8fb9f6f36747b; 文本3 = 车站名称;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("04d46b2e33bc4549b004232a00a072bc");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值e5b9b307e6c944ca81237a969899b73d; 写出: 结果文本 → 播报正文;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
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
                this.boBaoZhengWen = frame.getOut1();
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
        slots.put("stationName", GromaValues.encode(this.stationName));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.stationName = GromaValues.toText(slots.get("stationName"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
