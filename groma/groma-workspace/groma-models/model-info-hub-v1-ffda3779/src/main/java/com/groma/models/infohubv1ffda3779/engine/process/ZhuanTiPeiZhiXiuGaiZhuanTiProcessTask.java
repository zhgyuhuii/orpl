package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.bo.XiuGaiZhuanTiRuntimeBO;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：修改专题（方圆过程原名：修改专题；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "a988fb67ff474368b4fa613eee1b3e12",
        zhName = "修改专题",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 非空输入形参：专题ID
     */
    private String zhuanTiId;

    /**
     * 非空输入形参：专题名称
     */
    private String zhuanTiName;

    /**
     * 非空输入形参：专题要求
     */
    private String zhuanTiYaoQiu;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final XiuGaiZhuanTiRuntimeBO frame = new XiuGaiZhuanTiRuntimeBO();

    public ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiId, String zhuanTiName, String zhuanTiYaoQiu) {
        super(ctx, self, "dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a", "修改专题", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 修改专题");
        this.self = self;
        this.zhuanTiId = zhuanTiId;
        this.zhuanTiName = zhuanTiName;
        this.zhuanTiYaoQiu = zhuanTiYaoQiu;
    }

    private void setZhuanTiId(String value) {
        this.zhuanTiId = value;
    }

    /**
     * 非空输入形参：专题ID
     */
    public String getZhuanTiId() {
        return this.zhuanTiId;
    }

    private void setZhuanTiName(String value) {
        this.zhuanTiName = value;
    }

    /**
     * 非空输入形参：专题名称
     */
    public String getZhuanTiName() {
        return this.zhuanTiName;
    }

    private void setZhuanTiYaoQiu(String value) {
        this.zhuanTiYaoQiu = value;
    }

    /**
     * 非空输入形参：专题要求
     */
    public String getZhuanTiYaoQiu() {
        return this.zhuanTiYaoQiu;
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
                fireLineProbe("89c1515b7968433f978201abcd17f074");
                // 拼接文本（text.splicingText） 文本1 = 定值bc6f8bc2a9244aac97552fa855669ad5; 文本2 = 专题名称; 文本3 = 定值37c4cfcfdd6a49b2bd9a6f55d490af8c;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut0(r);
            }
            case 1 -> {
                fireLineProbe("68179e8c526d40ef8cf318a52056a26d");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 专题要求; 文本3 = 定值d06aaeb3c83040c18c392fb4ba6a898f;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("0e46b6b19fb64d9983a50de734954c4f");
                // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 专题ID; 文本3 = 定值69e0f70434b54c758a25ffefd5db4a4b;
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
                activate(2);
            }
            case 2 -> {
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
        slots.put("zhuanTiId", GromaValues.encode(this.zhuanTiId));
        slots.put("zhuanTiName", GromaValues.encode(this.zhuanTiName));
        slots.put("zhuanTiYaoQiu", GromaValues.encode(this.zhuanTiYaoQiu));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhuanTiId = GromaValues.toText(slots.get("zhuanTiId"));
        this.zhuanTiName = GromaValues.toText(slots.get("zhuanTiName"));
        this.zhuanTiYaoQiu = GromaValues.toText(slots.get("zhuanTiYaoQiu"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
