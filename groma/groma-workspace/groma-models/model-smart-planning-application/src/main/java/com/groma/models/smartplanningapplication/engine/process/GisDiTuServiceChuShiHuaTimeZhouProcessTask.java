package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：初始化时间轴（方圆过程原名：初始化时间轴；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "Xd9HNb3GDD6iHzBnyyr",
        zhName = "初始化时间轴",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceChuShiHuaTimeZhouProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：结束时间
     */
    private String endTime;

    /**
     * 非空输入形参：开始时间
     */
    private String startTime;

    public GisDiTuServiceChuShiHuaTimeZhouProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String endTime, String startTime) {
        super(ctx, self, "ent:Xd9HNb3GDD6iHzBnyyr", "初始化时间轴", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 初始化时间轴");
        this.self = self;
        this.endTime = endTime;
        this.startTime = startTime;
    }

    private void setEndTime(String value) {
        this.endTime = value;
    }

    /**
     * 非空输入形参：结束时间
     */
    public String getEndTime() {
        return this.endTime;
    }

    private void setStartTime(String value) {
        this.startTime = value;
    }

    /**
     * 非空输入形参：开始时间
     */
    public String getStartTime() {
        return this.startTime;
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
        slots.put("endTime", GromaValues.encode(this.endTime));
        slots.put("startTime", GromaValues.encode(this.startTime));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.endTime = GromaValues.toText(slots.get("endTime"));
        this.startTime = GromaValues.toText(slots.get("startTime"));
    }
}
