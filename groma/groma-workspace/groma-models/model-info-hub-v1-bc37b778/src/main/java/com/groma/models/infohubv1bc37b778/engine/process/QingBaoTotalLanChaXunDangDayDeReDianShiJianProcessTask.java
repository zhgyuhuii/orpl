package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.QingBaoTotalLanEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：查询当天的热点事件（方圆过程原名：查询当天的热点事件；宿主对象：情报总览）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "3bc67df407074076a9549a6736348dcd",
        zhName = "查询当天的热点事件",
        kind = "PROCESS_TASK"
)
public final class QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：情报总览）
     */
    private final QingBaoTotalLanEntity self;

    /**
     * 输出形参：报告1
     */
    private List<BaoGaoEntity> baoGao1;

    public QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask(GromaWorldContext ctx,
            QingBaoTotalLanEntity self, List<BaoGaoEntity> baoGao1) {
        super(ctx, self, "dv:designView_c823730aff9344cfa1b3d30a6d6a50e3", "查询当天的热点事件", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 查询当天的热点事件");
        this.self = self;
        this.baoGao1 = baoGao1;
    }

    private void setBaoGao1(List<BaoGaoEntity> value) {
        this.baoGao1 = value;
    }

    /**
     * 输出形参：报告1
     */
    public List<BaoGaoEntity> getBaoGao1() {
        return this.baoGao1;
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
