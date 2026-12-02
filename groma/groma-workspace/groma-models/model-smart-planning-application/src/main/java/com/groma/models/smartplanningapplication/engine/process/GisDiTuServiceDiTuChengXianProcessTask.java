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
 * 瞬时过程状态机：地图呈现（方圆过程原名：地图呈现；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "jKcxdyhDaxyJkn3hu9n",
        zhName = "地图呈现",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceDiTuChengXianProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：地理信息
     */
    private String geoInfo;

    public GisDiTuServiceDiTuChengXianProcessTask(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String geoInfo) {
        super(ctx, self, "ent:jKcxdyhDaxyJkn3hu9n", "地图呈现", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 地图呈现");
        this.self = self;
        this.geoInfo = geoInfo;
    }

    private void setGeoInfo(String value) {
        this.geoInfo = value;
    }

    /**
     * 非空输入形参：地理信息
     */
    public String getGeoInfo() {
        return this.geoInfo;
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
        slots.put("geoInfo", GromaValues.encode(this.geoInfo));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.geoInfo = GromaValues.toText(slots.get("geoInfo"));
    }
}
