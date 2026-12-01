package com.groma.models.emergencydeductionbe0c4252.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.bo.DaYinRuntimeBO;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：打印（方圆过程原名：打印；宿主对象：打印）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "b2b2a3b6e5de4dcf92a3b27d5cbd8f4a",
        zhName = "打印",
        kind = "PROCESS_TASK"
)
public final class DaYinDaYinProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：打印）
     */
    private final DaYinEntity self;

    /**
     * 非空输入形参：输入内容
     */
    private String shuRuContent;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final DaYinRuntimeBO frame = new DaYinRuntimeBO();

    public DaYinDaYinProcessTask(GromaWorldContext ctx, DaYinEntity self, String shuRuContent) {
        super(ctx, self, "dv:designView_a26db290b7ef4759a2d8022484785ea0", "打印", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 打印");
        this.self = self;
        this.shuRuContent = shuRuContent;
    }

    private void setShuRuContent(String value) {
        this.shuRuContent = value;
    }

    /**
     * 非空输入形参：输入内容
     */
    public String getShuRuContent() {
        return this.shuRuContent;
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
                fireLineProbe("39d1561284604e07af2cd21d908d42a9");
                // 拼接文本（text.splicingText） 文本1 = 本对象.打印内容; 文本2 = 定值856a449986d447cea5d6a261be343544; 文本3 = 仿真时间.时间日期;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("57fe72abb8dc4c4687356f37e56440a6");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值5a2f9372f1534630b8a1193c38de9614; 文本3 = 输入内容; 写出: 结果文本 → 本对象.打印内容;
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
                self.setDaYinContent(frame.getOut1(), ctx);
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
        slots.put("shuRuContent", GromaValues.encode(this.shuRuContent));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shuRuContent = GromaValues.toText(slots.get("shuRuContent"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
