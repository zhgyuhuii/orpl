package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.FetchCombatIntentJiQingBaoInfoRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：获取作战意图及情报信息（方圆过程原名：获取作战意图及情报信息；宿主对象：智能筹划应用场景）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "c1cd44f6445740bf98e7d5e528e62bc3",
        zhName = "获取作战意图及情报信息",
        kind = "PROCESS_TASK"
)
public final class SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：智能筹划应用场景）
     */
    private final SmartPlanningAppSceneEntity self;

    /**
     * 非空输入形参：意图
     */
    private String yiTu;

    /**
     * 输出形参：请求文字
     */
    private String qingQiuWenZi;

    /**
     * 非空输入形参：约束
     */
    private String yueShu;

    /**
     * 非空输入形参：兵力
     */
    private String bingLi;

    /**
     * 非空输入形参：敌方情报
     */
    private String diFangQingBao;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final FetchCombatIntentJiQingBaoInfoRuntimeBO frame = new FetchCombatIntentJiQingBaoInfoRuntimeBO();

    public SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask(GromaWorldContext ctx,
            SmartPlanningAppSceneEntity self, String yiTu, String qingQiuWenZi, String yueShu,
            String bingLi, String diFangQingBao) {
        super(ctx, self, "dv:designView_098e0e35b31149b1bef22e1542d5e836", "获取作战意图及情报信息", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 获取作战意图及情报信息");
        this.self = self;
        this.yiTu = yiTu;
        this.qingQiuWenZi = qingQiuWenZi;
        this.yueShu = yueShu;
        this.bingLi = bingLi;
        this.diFangQingBao = diFangQingBao;
    }

    private void setYiTu(String value) {
        this.yiTu = value;
    }

    /**
     * 非空输入形参：意图
     */
    public String getYiTu() {
        return this.yiTu;
    }

    private void setQingQiuWenZi(String value) {
        this.qingQiuWenZi = value;
    }

    /**
     * 输出形参：请求文字
     */
    public String getQingQiuWenZi() {
        return this.qingQiuWenZi;
    }

    private void setYueShu(String value) {
        this.yueShu = value;
    }

    /**
     * 非空输入形参：约束
     */
    public String getYueShu() {
        return this.yueShu;
    }

    private void setBingLi(String value) {
        this.bingLi = value;
    }

    /**
     * 非空输入形参：兵力
     */
    public String getBingLi() {
        return this.bingLi;
    }

    private void setDiFangQingBao(String value) {
        this.diFangQingBao = value;
    }

    /**
     * 非空输入形参：敌方情报
     */
    public String getDiFangQingBao() {
        return this.diFangQingBao;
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
                fireLineProbe("66c66ecc9e164801bffcae5085d12b58");
                // 拼接文本（text.splicingText） 文本1 = 意图; 文本2 = 兵力; 文本3 = 约束;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("c617f926b0a74656865cc685e3df9292");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本3 = 敌方情报; 写出: 结果文本 → 请求文字;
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
                this.qingQiuWenZi = frame.getOut1();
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
        slots.put("yiTu", GromaValues.encode(this.yiTu));
        slots.put("yueShu", GromaValues.encode(this.yueShu));
        slots.put("bingLi", GromaValues.encode(this.bingLi));
        slots.put("diFangQingBao", GromaValues.encode(this.diFangQingBao));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.yiTu = GromaValues.toText(slots.get("yiTu"));
        this.yueShu = GromaValues.toText(slots.get("yueShu"));
        this.bingLi = GromaValues.toText(slots.get("bingLi"));
        this.diFangQingBao = GromaValues.toText(slots.get("diFangQingBao"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
