package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.XiuGaiShiJianTuiSongGuiZeRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：修改事件推送规则（方圆过程原名：修改事件推送规则；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "9af866d0a8e642d2ad6647e22b12f600",
        zhName = "修改事件推送规则",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask extends GromaProcessTask {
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
     * 非空输入形参：事件修改内容
     */
    private String shiJianXiuGaiContent;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final XiuGaiShiJianTuiSongGuiZeRuntimeBO frame = new XiuGaiShiJianTuiSongGuiZeRuntimeBO();

    public BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String shiJianId, String shiJianXiuGaiContent) {
        super(ctx, self, "dv:designView_ed53a35f78244cc2b4027aa83b4331f1", "修改事件推送规则", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 修改事件推送规则");
        this.self = self;
        this.shiJianId = shiJianId;
        this.shiJianXiuGaiContent = shiJianXiuGaiContent;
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

    private void setShiJianXiuGaiContent(String value) {
        this.shiJianXiuGaiContent = value;
    }

    /**
     * 非空输入形参：事件修改内容
     */
    public String getShiJianXiuGaiContent() {
        return this.shiJianXiuGaiContent;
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
                fireLineProbe("f9a00001278f419da8d4edb76d54315f");
                // 拼接文本（text.splicingText） 文本1 = 定值7f4b528ca6e0433d88469d9a9e8b8838; 文本2 = 事件修改内容; 文本3 = 定值8c53a22e62fb4483bacfd78bcbb4a49b;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("f1966fcd17b34752b8d24cccb9b9fb1e");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 事件ID; 文本3 = 定值f19e5b6724fd45f193a2265fe9d6f2d4;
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
        slots.put("shiJianXiuGaiContent", GromaValues.encode(this.shiJianXiuGaiContent));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiJianId = GromaValues.toText(slots.get("shiJianId"));
        this.shiJianXiuGaiContent = GromaValues.toText(slots.get("shiJianXiuGaiContent"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
