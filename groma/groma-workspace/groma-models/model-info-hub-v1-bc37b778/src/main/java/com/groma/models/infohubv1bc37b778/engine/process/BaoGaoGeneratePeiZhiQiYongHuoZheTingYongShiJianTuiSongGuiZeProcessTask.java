package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.QiYongHuoZheTingYongShiJianTuiSongGuiZeRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：启用或者停用事件推送规则（方圆过程原名：启用或者停用事件推送规则；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "04ee905fb760445db7b2f79b7b28f9bf",
        zhName = "启用或者停用事件推送规则",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 非空输入形参：事件ID
     */
    private String shiJianId;

    /**
     * 非空输入形参：状态
     */
    private String state;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final QiYongHuoZheTingYongShiJianTuiSongGuiZeRuntimeBO frame = new QiYongHuoZheTingYongShiJianTuiSongGuiZeRuntimeBO();

    public BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask(
            GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self, String shiJianId,
            String state) {
        super(ctx, self, "dv:designView_37ed9b0b749140a6934ed475a8ba2aee", "启用或者停用事件推送规则", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 启用或者停用事件推送规则");
        this.self = self;
        this.shiJianId = shiJianId;
        this.state = state;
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

    private void setState(String value) {
        this.state = value;
    }

    /**
     * 非空输入形参：状态
     */
    public String getState() {
        return this.state;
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
                fireLineProbe("4ec8aa106c054f7fb92c176c3c3fd724");
                // 拼接文本（text.splicingText） 文本1 = 定值a1d03184c5524c68b7e5da8d1c49cfb5; 文本2 = 状态; 文本3 = 定值eb4cc228880d449781515b7a5cd7bd40;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("ed3d87c9772c4b109c0198453d7ab0f7");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 事件ID; 文本3 = 定值6883ffb9f38f4280b4d9d01c024b2b2d;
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
        slots.put("shiJianId", GromaValues.encode(this.shiJianId));
        slots.put("state", GromaValues.encode(this.state));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiJianId = GromaValues.toText(slots.get("shiJianId"));
        this.state = GromaValues.toText(slots.get("state"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
