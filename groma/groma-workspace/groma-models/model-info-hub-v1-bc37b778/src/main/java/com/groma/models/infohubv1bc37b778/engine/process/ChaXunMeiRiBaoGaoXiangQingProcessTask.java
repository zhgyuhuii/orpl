package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：查询每日报告详情（方圆过程原名：查询每日报告详情；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "0473e4bc29574d39afb1cd909404d2ad",
        zhName = "查询每日报告详情",
        kind = "PROCESS_TASK"
)
public final class ChaXunMeiRiBaoGaoXiangQingProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：报告ID
     */
    private String baoGaoId;

    /**
     * 输出形参：报告1
     */
    private BaoGaoEntity baoGao1;

    public ChaXunMeiRiBaoGaoXiangQingProcessTask(GromaWorldContext ctx, String baoGaoId,
            BaoGaoEntity baoGao1) {
        super(ctx, null, "dv:designView_1c6c2191dd4246c38bceec76674b1084", "查询每日报告详情", TIMING);
        this.baoGaoId = baoGaoId;
        this.baoGao1 = baoGao1;
    }

    private void setBaoGaoId(String value) {
        this.baoGaoId = value;
    }

    /**
     * 非空输入形参：报告ID
     */
    public String getBaoGaoId() {
        return this.baoGaoId;
    }

    private void setBaoGao1(BaoGaoEntity value) {
        this.baoGao1 = value;
    }

    /**
     * 输出形参：报告1
     */
    public BaoGaoEntity getBaoGao1() {
        return this.baoGao1;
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
                fireLineProbe("f9f11bb11942446b9712f73c3af050d2");
                // 拼接文本（text.splicingText） 文本1 = 定值23c441790ea04b59b1168f382633e299; 文本2 = 报告ID; 文本3 = 定值3da22fbc0c4242aeaafd730f3cb7e861;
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
        slots.put("baoGaoId", GromaValues.encode(this.baoGaoId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.baoGaoId = GromaValues.toText(slots.get("baoGaoId"));
    }
}
