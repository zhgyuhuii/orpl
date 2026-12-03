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
 * 瞬时过程状态机：3-生成并对比候选方案（方圆过程原名：3-生成并对比候选方案；宿主对象：场景1）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "9bb4e3d31519444bb94334883bb93172",
        zhName = "3-生成并对比候选方案",
        kind = "PROCESS_TASK"
)
public final class Scene13GenerateBingDuiBiCandidatePlanProcessTask extends GromaProcessTask {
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
     * 输出形参：分析过程
     */
    private String analyzeProcedure;

    /**
     * 非空输入形参：学生补充
     */
    private String xueShengBuChong;

    public Scene13GenerateBingDuiBiCandidatePlanProcessTask(GromaWorldContext ctx,
            Scene1Entity self, ZuoYeEntity zuoYe, String analyzeProcedure, String xueShengBuChong) {
        super(ctx, self, "dv:designView_bca94bbd0d8f4c628696b8690d808545", "3-生成并对比候选方案", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 3-生成并对比候选方案");
        this.self = self;
        this.zuoYe = zuoYe;
        this.analyzeProcedure = analyzeProcedure;
        this.xueShengBuChong = xueShengBuChong;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_bca94bbd0d8f4c628696b8690d808545", "9bb4e3d31519444bb94334883bb93172", "3-生成并对比候选方案", "Scene1", "场景1", "瞬时算子", false, "");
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

    private void setAnalyzeProcedure(String value) {
        this.analyzeProcedure = value;
    }

    /**
     * 输出形参：分析过程
     */
    public String getAnalyzeProcedure() {
        return this.analyzeProcedure;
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
                fireLineProbe("dd69670f24df46b7a3b6ac41ac632471");
                // 调用瞬时子过程：过程1
                if (!spawnOrRun(0, new Scene1Procedure1ProcessTask2(ctx, self))) return false;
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
