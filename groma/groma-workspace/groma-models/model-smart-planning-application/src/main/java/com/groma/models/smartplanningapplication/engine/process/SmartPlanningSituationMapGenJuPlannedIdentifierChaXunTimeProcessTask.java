package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.GenJuPlannedIdentifierChaXunTimeRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：根据计划标识查询时刻（方圆过程原名：根据计划标识查询时刻；宿主对象：智能筹划态势地图）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "cba0ec0d3c094d57814ce6d258d3188a",
        zhName = "根据计划标识查询时刻",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划态势地图）
     */
    private final SmartPlanningSituationMapEntity self;

    /**
     * 非空输入形参：指定作战计划的计划标识
     */
    private String zhiDingCombatPlanDePlannedIdentifier;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final GenJuPlannedIdentifierChaXunTimeRuntimeBO frame = new GenJuPlannedIdentifierChaXunTimeRuntimeBO();

    public SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask(
            GromaWorldContext ctx, SmartPlanningSituationMapEntity self,
            String zhiDingCombatPlanDePlannedIdentifier) {
        super(ctx, self, "dv:designView_5c8cf405133443d59650df66e7411300", "根据计划标识查询时刻", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 根据计划标识查询时刻");
        this.self = self;
        this.zhiDingCombatPlanDePlannedIdentifier = zhiDingCombatPlanDePlannedIdentifier;
    }

    private void setZhiDingCombatPlanDePlannedIdentifier(String value) {
        this.zhiDingCombatPlanDePlannedIdentifier = value;
    }

    /**
     * 非空输入形参：指定作战计划的计划标识
     */
    public String getZhiDingCombatPlanDePlannedIdentifier() {
        return this.zhiDingCombatPlanDePlannedIdentifier;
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
                fireLineProbe("5e883cb14bc244fba9b919da99ec8b61");
                // 拼接文本（text.splicingText） 文本1 = 作战时刻查询语句前段; 文本2 = 指定作战计划的计划标识; 文本3 = 作战时刻查询语句中段;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("129c99e5b9374cb88f859a20a545de5a");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 指定作战计划的计划标识; 文本3 = 作战时刻查询语句后段;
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
        slots.put("zhiDingCombatPlanDePlannedIdentifier", GromaValues.encode(this.zhiDingCombatPlanDePlannedIdentifier));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhiDingCombatPlanDePlannedIdentifier = GromaValues.toText(slots.get("zhiDingCombatPlanDePlannedIdentifier"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
