package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：加载专题详情（方圆过程原名：加载专题详情；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "6bccbff9da274f5d8b32907131f5025c",
        zhName = "加载专题详情",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask extends GromaProcessTask {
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
     * 输出形参：专题1
     */
    private ZhuanTiEntity zhuanTi1;

    public ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, String zhuanTiId, ZhuanTiEntity zhuanTi1) {
        super(ctx, self, "dv:designView_81b8a922066c41d7a033eab0db8ac521", "加载专题详情", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 加载专题详情");
        this.self = self;
        this.zhuanTiId = zhuanTiId;
        this.zhuanTi1 = zhuanTi1;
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

    private void setZhuanTi1(ZhuanTiEntity value) {
        this.zhuanTi1 = value;
    }

    /**
     * 输出形参：专题1
     */
    public ZhuanTiEntity getZhuanTi1() {
        return this.zhuanTi1;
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
                fireLineProbe("165e4e92025f44d5b7e86a5d3702a1b6");
                // 拼接文本（text.splicingText） 文本1 = 定值4fb1926244404147b2a262e3e6f3677c; 文本2 = 专题ID; 文本3 = 定值7dd9334929c3494f81e0e950202e3d2d;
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
        slots.put("zhuanTiId", GromaValues.encode(this.zhuanTiId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhuanTiId = GromaValues.toText(slots.get("zhuanTiId"));
    }
}
