package com.groma.models.duojichengmoxing.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.bo.FuLei3ProcedureRuntimeBO;
import com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：父类3过程（方圆过程原名：父类3过程；宿主对象：子类）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "8BQ5h9pqILpOMumBTGI",
        zhName = "父类3过程",
        kind = "PROCESS_TASK"
)
public final class ZiLeiFuLei3ProcedureProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：子类）
     */
    private final ZiLeiEntity self;

    /**
     * 非空输入形参：文本1
     */
    private String text1;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final FuLei3ProcedureRuntimeBO frame = new FuLei3ProcedureRuntimeBO();

    public ZiLeiFuLei3ProcedureProcessTask(GromaWorldContext ctx, ZiLeiEntity self, String text1) {
        super(ctx, self, "dv:designView_djao6UkzeR3SoN3kU1Y", "父类3过程", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 父类3过程");
        this.self = self;
        this.text1 = text1;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_djao6UkzeR3SoN3kU1Y", "8BQ5h9pqILpOMumBTGI", "父类3过程", "ZiLei", "子类", "瞬时算子", false, "");
    }

    private void setText1(String value) {
        this.text1 = value;
    }

    /**
     * 非空输入形参：文本1
     */
    public String getText1() {
        return this.text1;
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
                fireLineProbe("ZJQDTnCQAfCPVdOgx41");
                // 赋值（assignment.assign） a = 父类1.成员; 写出: b → 文本1;
                String v0 = null;
                String r = v0;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("13NX9BKvQphJczvjr9O");
                // 赋值（assignment.assign） a = 本对象.成员; 写出: b → 文本2;
                String v0 = self.getMember();
                String r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("DOS3D9ip8fUo3QmsETk");
                // 赋值（assignment.assign） a = 父类2.成员; 写出: b → 文本3;
                String v0 = null;
                String r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("94cf7a4d7eda4084b81a88cebc8fd0ad");
                // 赋值（assignment.assign） a = 父类3.父类3成员; 写出: b → 文本4;
                String v0 = null;
                String r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("W5veFJTlnR9wMdAolW9");
                // 赋值（assignment.assign） a = 本对象.父类3成员; 写出: b → 文本5;
                long v0 = self.getFuLei3Member();
                long r = v0;
                frame.setOut4(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                frame.setText12(frame.getOut0());
                activate(1);
            }
            case 1 -> {
                frame.setText2(frame.getOut1());
                activate(2);
            }
            case 2 -> {
                frame.setText3(frame.getOut2());
                activate(3);
            }
            case 3 -> {
                frame.setText4(frame.getOut3());
                activate(4);
            }
            case 4 -> {
                frame.setText5(String.valueOf(frame.getOut4()));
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
        slots.put("text1", GromaValues.encode(this.text1));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.text1 = GromaValues.toText(slots.get("text1"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
