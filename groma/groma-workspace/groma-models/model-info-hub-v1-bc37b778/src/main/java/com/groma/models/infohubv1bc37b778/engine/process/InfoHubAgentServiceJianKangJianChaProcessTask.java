package com.groma.models.infohubv1bc37b778.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.Xhagentfw2Entity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：健康检查（方圆过程原名：健康检查；宿主对象：讯汇agent服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "AzgtjxBmCpnpDITuPMy",
        zhName = "健康检查",
        kind = "PROCESS_TASK"
)
public final class InfoHubAgentServiceJianKangJianChaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：讯汇agent服务）
     */
    private final Xhagentfw2Entity self;

    /**
     * 输出形参：时间戳
     */
    private String timeChuo;

    /**
     * 输出形参：状态
     */
    private String state;

    /**
     * 形参：状态
     */
    private String state2;

    public InfoHubAgentServiceJianKangJianChaProcessTask(GromaWorldContext ctx,
            Xhagentfw2Entity self, String timeChuo, String state, String state2) {
        super(ctx, self, "ent:AzgtjxBmCpnpDITuPMy", "健康检查", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 健康检查");
        this.self = self;
        this.timeChuo = timeChuo;
        this.state = state;
        this.state2 = state2;
    }

    private void setTimeChuo(String value) {
        this.timeChuo = value;
    }

    /**
     * 输出形参：时间戳
     */
    public String getTimeChuo() {
        return this.timeChuo;
    }

    private void setState(String value) {
        this.state = value;
    }

    /**
     * 输出形参：状态
     */
    public String getState() {
        return this.state;
    }

    private void setState2(String value) {
        this.state2 = value;
    }

    /**
     * 形参：状态
     */
    public String getState2() {
        return this.state2;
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
        slots.put("state2", GromaValues.encode(this.state2));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.state2 = GromaValues.toText(slots.get("state2"));
    }
}
