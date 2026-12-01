package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：加载专题列表（方圆过程原名：加载专题列表；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "10244e848d024a4c890231ec16497fb1",
        zhName = "加载专题列表",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 输出形参：专题1
     */
    private List<ZhuanTiEntity> zhuanTi1;

    public ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, List<ZhuanTiEntity> zhuanTi1) {
        super(ctx, self, "dv:designView_324e112ec6064dda88ad4a51a7727fc9", "加载专题列表", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 加载专题列表");
        this.self = self;
        this.zhuanTi1 = zhuanTi1;
    }

    private void setZhuanTi1(List<ZhuanTiEntity> value) {
        this.zhuanTi1 = value;
    }

    /**
     * 输出形参：专题1
     */
    public List<ZhuanTiEntity> getZhuanTi1() {
        return this.zhuanTi1;
    }

    @Override
    protected boolean hasFlow() {
        return false;
    }

    @Override
    protected int[] entryNodes() {
        return new int[0];
    }

    @Override
    protected void execLeafBody() {
    }

    @Override
    protected boolean execNode(int pc) {
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        if (pc == -1) return;
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
    }
}
