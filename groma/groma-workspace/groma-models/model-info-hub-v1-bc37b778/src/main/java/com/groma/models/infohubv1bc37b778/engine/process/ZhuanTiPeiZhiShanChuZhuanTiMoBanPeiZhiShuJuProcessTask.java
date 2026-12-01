package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.bo.ShanChuZhuanTiMoBanPeiZhiShuJuRuntimeBO;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：删除专题模板配置数据（方圆过程原名：删除专题模板配置数据；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "ae8fd14bdefe4073a5fa609271a215dc",
        zhName = "删除专题模板配置数据",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 非空输入形参：节点ID
     */
    private String jieDianId;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final ShanChuZhuanTiMoBanPeiZhiShuJuRuntimeBO frame = new ShanChuZhuanTiMoBanPeiZhiShuJuRuntimeBO();

    public ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, String jieDianId) {
        super(ctx, self, "dv:designView_1b7a7bad0c024749899a7ef087d56fad", "删除专题模板配置数据", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 删除专题模板配置数据");
        this.self = self;
        this.jieDianId = jieDianId;
    }

    private void setJieDianId(String value) {
        this.jieDianId = value;
    }

    /**
     * 非空输入形参：节点ID
     */
    public String getJieDianId() {
        return this.jieDianId;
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
                fireLineProbe("11868c94fad8477db956514b673b98da");
                // 拼接文本（text.splicingText） 文本1 = 定值97f5b5d88b8945baa8d783b0ba323610; 文本2 = 节点ID; 文本3 = 定值1312d68f2f25433e9e350bd2d4f1d011;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("3db111ba239044db8f627908758655e3");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 节点ID; 文本3 = 定值5a12355bc297422ea12381d9d2740858;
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
        slots.put("jieDianId", GromaValues.encode(this.jieDianId));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.jieDianId = GromaValues.toText(slots.get("jieDianId"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
