package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ZhengLiArriveStationBoBaoContentRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：整理到达车站播报内容（方圆过程原名：整理到达车站播报内容；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "395564f2fb0e488cb13e71e8ba730e98",
        zhName = "整理到达车站播报内容",
        kind = "PROCESS_TASK"
)
public final class TrainZhengLiArriveStationBoBaoContentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：车站名
     */
    private String stationEvacuation;

    /**
     * 输出形参：播报内容
     */
    private String boBaoContent;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ZhengLiArriveStationBoBaoContentRuntimeBO frame = new ZhengLiArriveStationBoBaoContentRuntimeBO();

    public TrainZhengLiArriveStationBoBaoContentProcessTask(GromaWorldContext ctx, TrainEntity self,
            String stationEvacuation, String boBaoContent) {
        super(ctx, self, "dv:designView_bd1cc2e737b348a6a07353a05b0bebbb", "整理到达车站播报内容", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 整理到达车站播报内容");
        this.self = self;
        this.stationEvacuation = stationEvacuation;
        this.boBaoContent = boBaoContent;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_bd1cc2e737b348a6a07353a05b0bebbb", "395564f2fb0e488cb13e71e8ba730e98", "整理到达车站播报内容", "Train", "列车", "瞬时算子", false, "");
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

    private void setBoBaoContent(String value) {
        this.boBaoContent = value;
    }

    /**
     * 输出形参：播报内容
     */
    public String getBoBaoContent() {
        return this.boBaoContent;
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
                fireLineProbe("9ff61dfdaaa44f5c9bc91c918e3b6cea");
                // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值48dff7461c6440dcaf3e98675cdec201; 文本3 = 车站名; 写出: 结果文本 → 播报内容;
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
                this.boBaoContent = frame.getOut0();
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
        slots.put("stationEvacuation", GromaValues.encode(this.stationEvacuation));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.stationEvacuation = GromaValues.toText(slots.get("stationEvacuation"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
