package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.ExecuteHuiDaRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.DaMoXingWenDaEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.WenTiListEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：执行回答（方圆过程原名：执行回答；宿主对象：大模型问答）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "Xl1Y1baM4dWqqn2Co5y",
        zhName = "执行回答",
        kind = "PROCESS_TASK"
)
public final class DaMoXingWenDaExecuteHuiDaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "FIXED", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：大模型问答）
     */
    private final DaMoXingWenDaEntity self;

    /**
     * 非空输入形参：模型
     */
    private String moXing;

    /**
     * 输出形参：答案
     */
    private String daAn;

    /**
     * 非空输入形参：问题
     */
    private String wenTi;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ExecuteHuiDaRuntimeBO frame = new ExecuteHuiDaRuntimeBO();

    public DaMoXingWenDaExecuteHuiDaProcessTask(GromaWorldContext ctx, DaMoXingWenDaEntity self,
            String moXing, String daAn, String wenTi) {
        super(ctx, self, "dv:designView_qEyziWAETSeY6GU8gHL", "执行回答", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 执行回答");
        this.self = self;
        this.moXing = moXing;
        this.daAn = daAn;
        this.wenTi = wenTi;
    }

    private void setMoXing(String value) {
        this.moXing = value;
    }

    /**
     * 非空输入形参：模型
     */
    public String getMoXing() {
        return this.moXing;
    }

    private void setDaAn(String value) {
        this.daAn = value;
    }

    /**
     * 输出形参：答案
     */
    public String getDaAn() {
        return this.daAn;
    }

    private void setWenTi(String value) {
        this.wenTi = value;
    }

    /**
     * 非空输入形参：问题
     */
    public String getWenTi() {
        return this.wenTi;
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
                fireLineProbe("y9YmoWNx9YiluKKz0VA");
                // 赋值（assignment.assign） a = 问题; 写出: b → 问题列表1.问题内容;
                String v0 = this.wenTi;
                String r = v0;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("JAs2qFKT4MHkv4HH5lP");
                // 赋值（assignment.assign） a = 定值1; 写出: b → 问题列表1.用户角色;
                String v0 = "user";
                String r = v0;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("N6YKDkMn2O5cBsLF3Mc");
                // 赋值（assignment.assign） a = 空的值; 写出: b → 答案;
                String v0 = "";
                String r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("vbEMmqYAohZOXUWt31a");
                // 尾部增加元素（innerCollectionArray.addTail） 元素 = 问题列表1;
                WenTiListEntity v0 = frame.getWenTiList1();
                BuiltinTools.addTail(frame.getWenTiList2(), v0);
            }
            case 4 -> {
                fireLineProbe("PCebjbMmikT9qEBoZKN");
                // 调用耗时子过程：大模型问答 使用模型 = 模型; 使用流返回数据 = 定值2; 问题列表 = 问题列表2;
                frame.setChild4(new WaiWangDaMoXingServiceDaMoXingWenDaProcessTask(ctx, frame.getWaiWangDaMoXingService1(), this.moXing, 0L, "true", frame.getWenTiList2(), new java.util.ArrayList<>(16)));
                if (!spawnOrRun(4, frame.getChild4())) return false;
            }
            case 5 -> {
                fireLineProbe("fN5OnK5FqYjKSKFJkJX");
                // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 定值3; 写出: 元素 → 结果信息清单2;
                long v0 = 1L;
                ResultInfoQingDanEntity r = (ResultInfoQingDanEntity) BuiltinTools.getByIndex(frame.getResultInfoQingDan1(), v0);
                frame.setOut5(r);
            }
            case 6 -> {
                fireLineProbe("VMOb3fNcV5Xac6hlLlC");
                // 小于（compare.lt） a = 结果信息清单1.长度; b = 定值3;
                double v0 = BuiltinTools.length(frame.getResultInfoQingDan1());
                double v1 = 1L;
                boolean r = v0 < v1;
                frame.setOut6(r);
            }
            case 7 -> {
                fireLineProbe("wFc4N5YxHter6zL2SUC");
                // 拼接文本（text.splicingText） 文本1 = 答案; 文本2 = 结果信息清单2.结果信息.回答内容; 文本3 = 空的值; 写出: 结果文本 → 答案;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut7(r);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                frame.getWenTiList1().setWenTiContent(frame.getOut0(), ctx);
                activate(1);
            }
            case 1 -> {
                frame.getWenTiList1().setYongHuJiaoSe(frame.getOut1(), ctx);
                activate(2);
            }
            case 2 -> {
                this.daAn = frame.getOut2();
                activate(3);
            }
            case 3 -> {
                activate(4);
            }
            case 4 -> {
                // 回写：结果信息清单1 ← 大模型问答.结果信息清单
                frame.setResultInfoQingDan1(frame.getChild4().getResultInfoQingDan());
                // 回写：批次号 ← 大模型问答.批次号
                frame.setBatchNo(frame.getChild4().getBatchNo());
            }
            case 5 -> {
                frame.setResultInfoQingDan2(frame.getOut5());
                activate(7);
            }
            case 6 -> {
                if (!(frame.getOut6())) {
                    activate(5);
                }
            }
            case 7 -> {
                this.daAn = frame.getOut7();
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
        slots.put("moXing", GromaValues.encode(this.moXing));
        slots.put("wenTi", GromaValues.encode(this.wenTi));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.moXing = GromaValues.toText(slots.get("moXing"));
        this.wenTi = GromaValues.toText(slots.get("wenTi"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 4) {
            frame.setChild4((WaiWangDaMoXingServiceDaMoXingWenDaProcessTask) child);
        }
    }
}
