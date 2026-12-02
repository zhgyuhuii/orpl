package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：多对象上图（方圆过程原名：多对象上图；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "d8vwUXZE4jxdD6hzWoT",
        zhName = "多对象上图",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceDuoObjectShangTuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：地图展示对象
     */
    private List<DiTuZhanShiObjectEntity> diTuZhanShiObject;

    public GisDiTuServiceDuoObjectShangTuProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, List<DiTuZhanShiObjectEntity> diTuZhanShiObject) {
        super(ctx, self, "ent:d8vwUXZE4jxdD6hzWoT", "多对象上图", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 多对象上图");
        this.self = self;
        this.diTuZhanShiObject = diTuZhanShiObject;
    }

    private void setDiTuZhanShiObject(List<DiTuZhanShiObjectEntity> value) {
        this.diTuZhanShiObject = value;
    }

    /**
     * 非空输入形参：地图展示对象
     */
    public List<DiTuZhanShiObjectEntity> getDiTuZhanShiObject() {
        return this.diTuZhanShiObject;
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
        if (this.diTuZhanShiObject == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("diTuZhanShiObject", GromaValues.encode(this.diTuZhanShiObject));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.diTuZhanShiObject = (List<DiTuZhanShiObjectEntity>) GromaValues.decode(slots.get("diTuZhanShiObject"), ctx);
    }
}
