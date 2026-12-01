package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：删除专题（方圆过程原名：删除专题；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "334d91c1ede04edab2bbaba876c1764d",
        zhName = "删除专题",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiShanChuZhuanTiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 非空输入形参：专题ID
     */
    private String zhuanTiId;

    public ZhuanTiPeiZhiShanChuZhuanTiProcessTask(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiId) {
        super(ctx, self, "dv:designView_08349d60b09a41adb4b1f07b264f7fe4", "删除专题", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 删除专题");
        this.self = self;
        this.zhuanTiId = zhuanTiId;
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
                fireLineProbe("338a01068148455da4e2367b1b57fe93");
                // 拼接文本（text.splicingText） 文本1 = 定值7def3c1cff9040ccb6b9790b9b450608; 文本2 = 专题ID; 文本3 = 定值842eb00962424991a8603c24b16d96b5;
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
