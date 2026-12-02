package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：根据计划标识查询航线（方圆过程原名：根据计划标识查询航线；宿主对象：智能筹划态势地图）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "269d375072c6425bac37ccfbdf62e29a",
        zhName = "根据计划标识查询航线",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划态势地图）
     */
    private final SmartPlanningSituationMapEntity self;

    /**
     * 非空输入形参：指定作战计划的计划标识
     */
    private String zhiDingCombatPlanDePlannedIdentifier;

    public SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask(
            GromaWorldContext ctx, SmartPlanningSituationMapEntity self,
            String zhiDingCombatPlanDePlannedIdentifier) {
        super(ctx, self, "dv:designView_c6c98d45064d47f5b186fc0b5724569c", "根据计划标识查询航线", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 根据计划标识查询航线");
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
                fireLineProbe("c9c64acddf5e41dd8af4ab543afb6cb0");
                // 拼接文本（text.splicingText） 文本1 = 航线点查询语句前段; 文本2 = 指定作战计划的计划标识; 文本3 = 航线点查询语句后段;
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
        slots.put("zhiDingCombatPlanDePlannedIdentifier", GromaValues.encode(this.zhiDingCombatPlanDePlannedIdentifier));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhiDingCombatPlanDePlannedIdentifier = GromaValues.toText(slots.get("zhiDingCombatPlanDePlannedIdentifier"));
    }
}
