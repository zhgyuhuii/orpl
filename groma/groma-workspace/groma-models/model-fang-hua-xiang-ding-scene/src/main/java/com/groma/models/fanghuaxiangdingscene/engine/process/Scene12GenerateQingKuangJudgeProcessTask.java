package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：2-生成情况判断（方圆过程原名：2-生成情况判断；宿主对象：场景1）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "313458b5df304f9fbe47bcafc05b1030",
        zhName = "2-生成情况判断",
        kind = "PROCESS_TASK"
)
public final class Scene12GenerateQingKuangJudgeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：场景1）
     */
    private final Scene1Entity self;

    /**
     * 双向形参：作业
     */
    private ZuoYeEntity zuoYe;

    /**
     * 非空输入形参：学生补充
     */
    private String xueShengBuChong;

    /**
     * 输出形参：分析结果
     */
    private String analyzeResult;

    public Scene12GenerateQingKuangJudgeProcessTask(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe, String xueShengBuChong, String analyzeResult) {
        super(ctx, self, "dv:designView_7654c06056f0458bad2bd4f609c9f963", "2-生成情况判断", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 2-生成情况判断");
        this.self = self;
        this.zuoYe = zuoYe;
        this.xueShengBuChong = xueShengBuChong;
        this.analyzeResult = analyzeResult;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_7654c06056f0458bad2bd4f609c9f963", "313458b5df304f9fbe47bcafc05b1030", "2-生成情况判断", "Scene1", "场景1", "瞬时算子", false, "");
    }

    private void setZuoYe(ZuoYeEntity value) {
        this.zuoYe = value;
    }

    /**
     * 双向形参：作业
     */
    public ZuoYeEntity getZuoYe() {
        return this.zuoYe;
    }

    private void setXueShengBuChong(String value) {
        this.xueShengBuChong = value;
    }

    /**
     * 非空输入形参：学生补充
     */
    public String getXueShengBuChong() {
        return this.xueShengBuChong;
    }

    private void setAnalyzeResult(String value) {
        this.analyzeResult = value;
    }

    /**
     * 输出形参：分析结果
     */
    public String getAnalyzeResult() {
        return this.analyzeResult;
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
                fireLineProbe("22c00876f7304a28a72c0fd903266d6e");
                // 调用瞬时子过程：过程1
                if (!spawnOrRun(0, new Scene1Procedure1ProcessTask3(ctx, self))) return false;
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
        if (this.zuoYe == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("zuoYe", GromaValues.encode(this.zuoYe));
        slots.put("xueShengBuChong", GromaValues.encode(this.xueShengBuChong));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zuoYe = (ZuoYeEntity) GromaValues.decode(slots.get("zuoYe"), ctx);
        this.xueShengBuChong = GromaValues.toText(slots.get("xueShengBuChong"));
    }
}
