package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：事件推送规则（方圆过程原名：事件推送规则；宿主对象：报告生成配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "64639c69544c4f2389c6ce0457854f3a",
        zhName = "事件推送规则",
        kind = "PROCESS_TASK"
)
public final class BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：报告生成配置）
     */
    private final BaoGaoGeneratePeiZhiEntity self;

    /**
     * 输出形参：事件推送规则1
     */
    private List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1;

    public BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1) {
        super(ctx, self, "dv:designView_e54facab06da4482a235fa724b332e0a", "事件推送规则", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 事件推送规则");
        this.self = self;
        this.shiJianTuiSongGuiZe1 = shiJianTuiSongGuiZe1;
    }

    private void setShiJianTuiSongGuiZe1(List<ShiJianTuiSongGuiZeEntity> value) {
        this.shiJianTuiSongGuiZe1 = value;
    }

    /**
     * 输出形参：事件推送规则1
     */
    public List<ShiJianTuiSongGuiZeEntity> getShiJianTuiSongGuiZe1() {
        return this.shiJianTuiSongGuiZe1;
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
