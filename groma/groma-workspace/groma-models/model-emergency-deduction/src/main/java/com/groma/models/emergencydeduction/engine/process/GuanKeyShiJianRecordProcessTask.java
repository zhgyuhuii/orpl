package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.GuanKeyShiJianRecordRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：关键事件记录（方圆过程原名：关键事件记录；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "1c1a893344694c1fb4b0137ba913c8e1",
        zhName = "关键事件记录",
        kind = "PROCESS_TASK"
)
public final class GuanKeyShiJianRecordProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：事件内容
     */
    private String shiJianContent;

    /**
     * 非空输入形参：事件级别
     */
    private ShiJianJiBieEnum shiJianJiBie;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final GuanKeyShiJianRecordRuntimeBO frame = new GuanKeyShiJianRecordRuntimeBO();

    public GuanKeyShiJianRecordProcessTask(GromaWorldContext ctx, String shiJianContent,
            ShiJianJiBieEnum shiJianJiBie) {
        super(ctx, null, "dv:designView_cdde0d4d23cc4264a7501fd97d4b779d", "关键事件记录", TIMING);
        this.shiJianContent = shiJianContent;
        this.shiJianJiBie = shiJianJiBie;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_cdde0d4d23cc4264a7501fd97d4b779d", "1c1a893344694c1fb4b0137ba913c8e1", "关键事件记录", "", "独立过程", "瞬时算子", false, "");
    }

    private void setShiJianContent(String value) {
        this.shiJianContent = value;
    }

    /**
     * 非空输入形参：事件内容
     */
    public String getShiJianContent() {
        return this.shiJianContent;
    }

    private void setShiJianJiBie(ShiJianJiBieEnum value) {
        this.shiJianJiBie = value;
    }

    /**
     * 非空输入形参：事件级别
     */
    public ShiJianJiBieEnum getShiJianJiBie() {
        return this.shiJianJiBie;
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
                fireLineProbe("48b4f7d6979045dc9e15000062482834");
                // 调用瞬时子过程：创建新事件
                if (!spawnOrRun(0, new CreateNewShiJianProcessTask(ctx))) return false;
            }
            case 1 -> {
                fireLineProbe("3db298070f164beca6ee712f87a341f0");
                // 赋值（assignment.assign） a = 事件内容; 写出: b → 新事件.事件内容;
                String v0 = this.shiJianContent;
                String r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("b58c00d973bf4801a112487466708084");
                // 赋值（assignment.assign） a = 事件级别; 写出: b → 新事件.事件级别;
                ShiJianJiBieEnum v0 = this.shiJianJiBie;
                ShiJianJiBieEnum r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("ae6c770616684c7392505cfcd1e9dfd7");
                // 赋值（assignment.assign） a = 仿真时间.时间日期; 写出: b → 新事件.时间;
                long v0 = ctx.currentWorldTimeMs();
                long r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("1aa2a6af67a1405f865174f86d54945e");
                // 头部增加元素（innerCollectionArray.addHead） 元素 = 新事件;
                ShiJianEntity v0 = frame.getNewShiJian();
                BuiltinTools.addHead(((ShiJianQiangEntity) ((BaseSimEntity) ctx.namedInstance("f0b7dc12a655412a88efc9bb4732ec75"))).getShiJianList(), v0);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 生成：新事件
                frame.setNewShiJian(ctx.spawn(new ShiJianEntity(ctx.nextInstanceId("ShiJian"))));
                activate(1);
            }
            case 1 -> {
                frame.getNewShiJian().setShiJianContent(frame.getOut1(), ctx);
                activate(2);
            }
            case 2 -> {
                frame.getNewShiJian().setShiJianJiBie(frame.getOut2(), ctx);
                activate(3);
            }
            case 3 -> {
                frame.getNewShiJian().setTime(frame.getOut3(), ctx);
                activate(4);
            }
            case 4 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        if (this.shiJianJiBie == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("shiJianContent", GromaValues.encode(this.shiJianContent));
        slots.put("shiJianJiBie", GromaValues.encode(this.shiJianJiBie));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiJianContent = GromaValues.toText(slots.get("shiJianContent"));
        this.shiJianJiBie = slots.get("shiJianJiBie") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, slots.get("shiJianJiBie"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
