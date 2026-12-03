package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ZhengLiStartStoppedAtStationBoBaoContentRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：整理开始停站播报内容（方圆过程原名：整理开始停站播报内容；宿主对象：列车）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "575a88cce3f84667a13ef3a3dad186df",
        zhName = "整理开始停站播报内容",
        kind = "PROCESS_TASK"
)
public final class TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：列车）
     */
    private final TrainEntity self;

    /**
     * 非空输入形参：停靠关联
     */
    private StationWithParkedTrainReadOnly dockingRelation;

    /**
     * 输出形参：播报正文
     */
    private String boBaoZhengWen;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ZhengLiStartStoppedAtStationBoBaoContentRuntimeBO frame = new ZhengLiStartStoppedAtStationBoBaoContentRuntimeBO();

    public TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask(GromaWorldContext ctx,
            TrainEntity self, StationWithParkedTrainReadOnly dockingRelation,
            String boBaoZhengWen) {
        super(ctx, self, "dv:designView_ed550dbf309645af9ebde6ca0c76e6c4", "整理开始停站播报内容", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 整理开始停站播报内容");
        this.self = self;
        this.dockingRelation = dockingRelation;
        this.boBaoZhengWen = boBaoZhengWen;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_ed550dbf309645af9ebde6ca0c76e6c4", "575a88cce3f84667a13ef3a3dad186df", "整理开始停站播报内容", "Train", "列车", "瞬时算子", false, "");
    }

    private void setDockingRelation(StationWithParkedTrainReadOnly value) {
        this.dockingRelation = value;
    }

    /**
     * 非空输入形参：停靠关联
     */
    public StationWithParkedTrainReadOnly getDockingRelation() {
        return this.dockingRelation;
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
                fireLineProbe("696c75cc57b94e8889876a34d9bb91ac");
                // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值02cd4b3847214d93be05a9f80f4c5a45; 文本3 = 停靠关联.车站.名称;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("7b84619b769141bcb80104863717a5d6");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值144a95f32ad945e3a521c63069b165d4; 文本3 = 停靠关联.规定停站时长;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("39e19b4239034151907ad210ace4aa04");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值3d3f35d9dbbd455d8fae44186d44e44c; 写出: 结果文本 → 播报正文;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut2(r);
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
                activate(2);
            }
            case 2 -> {
                this.boBaoZhengWen = frame.getOut2();
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.dockingRelation == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("dockingRelation", GromaValues.encode(this.dockingRelation));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.dockingRelation = (StationWithParkedTrainReadOnly) GromaValues.decode(slots.get("dockingRelation"), ctx);
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
