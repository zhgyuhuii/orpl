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
 * 瞬时过程状态机：更新地图对象位置JSON（方圆过程原名：更新地图对象位置JSON；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "KgcFJsXXKA7d9PJ52hq",
        zhName = "更新地图对象位置JSON",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：标识
     */
    private String identifier;

    /**
     * 非空输入形参：时间坐标
     */
    private String timeCoordinate;

    /**
     * 非空输入形参：主题
     */
    private String zhuTi;

    public GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String identifier, String timeCoordinate, String zhuTi) {
        super(ctx, self, "ent:KgcFJsXXKA7d9PJ52hq", "更新地图对象位置JSON", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 更新地图对象位置JSON");
        this.self = self;
        this.identifier = identifier;
        this.timeCoordinate = timeCoordinate;
        this.zhuTi = zhuTi;
    }

    private void setIdentifier(String value) {
        this.identifier = value;
    }

    /**
     * 非空输入形参：标识
     */
    public String getIdentifier() {
        return this.identifier;
    }

    private void setTimeCoordinate(String value) {
        this.timeCoordinate = value;
    }

    /**
     * 非空输入形参：时间坐标
     */
    public String getTimeCoordinate() {
        return this.timeCoordinate;
    }

    private void setZhuTi(String value) {
        this.zhuTi = value;
    }

    /**
     * 非空输入形参：主题
     */
    public String getZhuTi() {
        return this.zhuTi;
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
        slots.put("identifier", GromaValues.encode(this.identifier));
        slots.put("timeCoordinate", GromaValues.encode(this.timeCoordinate));
        slots.put("zhuTi", GromaValues.encode(this.zhuTi));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.identifier = GromaValues.toText(slots.get("identifier"));
        this.timeCoordinate = GromaValues.toText(slots.get("timeCoordinate"));
        this.zhuTi = GromaValues.toText(slots.get("zhuTi"));
    }
}
