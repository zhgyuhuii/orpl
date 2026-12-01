package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：查询事件推送规则（方圆过程原名：查询事件推送规则；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "b38b06c3f98147ee83de0ac1cbb27662",
        zhName = "查询事件推送规则",
        kind = "PROCESS_TASK"
)
public final class ChaXunShiJianTuiSongGuiZeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 输出形参：事件推送规则1
     */
    private List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1;

    public ChaXunShiJianTuiSongGuiZeProcessTask(GromaWorldContext ctx,
            List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1) {
        super(ctx, null, "dv:designView_32fa616e2ea64d0a9340712b36715e6d", "查询事件推送规则", TIMING);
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
