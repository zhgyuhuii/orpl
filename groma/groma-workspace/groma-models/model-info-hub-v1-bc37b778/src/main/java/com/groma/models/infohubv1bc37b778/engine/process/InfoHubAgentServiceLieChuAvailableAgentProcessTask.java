package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.Agentlb2Entity;
import com.groma.models.infohubv1bc37b778.model.entity.Xhagentfw2Entity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：列出可用agent（方圆过程原名：列出可用agent；宿主对象：讯汇agent服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "E71Irx528Ioqu9boTTG",
        zhName = "列出可用agent",
        kind = "PROCESS_TASK"
)
public final class InfoHubAgentServiceLieChuAvailableAgentProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：讯汇agent服务）
     */
    private final Xhagentfw2Entity self;

    /**
     * 输出形参：agent列表
     */
    private List<Agentlb2Entity> agentList;

    public InfoHubAgentServiceLieChuAvailableAgentProcessTask(GromaWorldContext ctx,
            Xhagentfw2Entity self, List<Agentlb2Entity> agentList) {
        super(ctx, self, "ent:E71Irx528Ioqu9boTTG", "列出可用agent", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 列出可用agent");
        this.self = self;
        this.agentList = agentList;
    }

    private void setAgentList(List<Agentlb2Entity> value) {
        this.agentList = value;
    }

    /**
     * 输出形参：agent列表
     */
    public List<Agentlb2Entity> getAgentList() {
        return this.agentList;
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
