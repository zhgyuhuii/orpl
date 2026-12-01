package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：删除定事件推送规则（方圆过程原名：删除定事件推送规则；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "bb4e575078b54dddb13e5a846cc767b2",
        zhName = "删除定事件推送规则",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：事件ID
     */
    private String shiJianId;

    public BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String shiJianId) {
        super(ctx, self, "dv:designView_dc872c767362452abc1908fb770d20ea", "删除定事件推送规则", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 删除定事件推送规则");
        this.self = self;
        this.shiJianId = shiJianId;
    }

    private void setShiJianId(String value) {
        this.shiJianId = value;
    }

    /**
     * 非空输入形参：事件ID
     */
    public String getShiJianId() {
        return this.shiJianId;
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
                fireLineProbe("8406ba17c37c4815ab7a3b283f812db3");
                // 拼接文本（text.splicingText） 文本1 = 定值b4075930d2e24e808fa6a28b21e87440; 文本2 = 事件ID; 文本3 = 定值06c9f7838b204f388fb573ab591362a5;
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
        slots.put("shiJianId", GromaValues.encode(this.shiJianId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiJianId = GromaValues.toText(slots.get("shiJianId"));
    }
}
