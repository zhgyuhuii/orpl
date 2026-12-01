package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：事件推送规则详情（方圆过程原名：事件推送规则详情；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "abfbede2ac0c45aca690233d7b2ecd30",
        zhName = "事件推送规则详情",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：规则ID
     */
    private String guiZeId;

    /**
     * 输出形参：事件推送规则1
     */
    private ShiJianTuiSongGuiZeEntity shiJianTuiSongGuiZe1;

    public BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String guiZeId,
            ShiJianTuiSongGuiZeEntity shiJianTuiSongGuiZe1) {
        super(ctx, self, "dv:designView_612452a078974aca8bccdd0217cf200f", "事件推送规则详情", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 事件推送规则详情");
        this.self = self;
        this.guiZeId = guiZeId;
        this.shiJianTuiSongGuiZe1 = shiJianTuiSongGuiZe1;
    }

    private void setGuiZeId(String value) {
        this.guiZeId = value;
    }

    /**
     * 非空输入形参：规则ID
     */
    public String getGuiZeId() {
        return this.guiZeId;
    }

    private void setShiJianTuiSongGuiZe1(ShiJianTuiSongGuiZeEntity value) {
        this.shiJianTuiSongGuiZe1 = value;
    }

    /**
     * 输出形参：事件推送规则1
     */
    public ShiJianTuiSongGuiZeEntity getShiJianTuiSongGuiZe1() {
        return this.shiJianTuiSongGuiZe1;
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
                fireLineProbe("560b4e5da0b14db495e9bb0826376175");
                // 拼接文本（text.splicingText） 文本1 = 定值4681cd72bb8a402288a66f23a185ba32; 文本2 = 规则ID; 文本3 = 定值6189d382c2ff47bd8ea440cdf1d05baf;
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
        slots.put("guiZeId", GromaValues.encode(this.guiZeId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.guiZeId = GromaValues.toText(slots.get("guiZeId"));
    }
}
