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
 * 瞬时过程状态机：控制图层树（方圆过程原名：控制图层树；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "T1AeolPYr3x0aly1Bx0",
        zhName = "控制图层树",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceKongZhiTuCengShuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：主题
     */
    private String zhuTi;

    /**
     * 非空输入形参：是否显示
     */
    private String shiFouXianShi;

    public GisDiTuServiceKongZhiTuCengShuProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String zhuTi, String shiFouXianShi) {
        super(ctx, self, "ent:T1AeolPYr3x0aly1Bx0", "控制图层树", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 控制图层树");
        this.self = self;
        this.zhuTi = zhuTi;
        this.shiFouXianShi = shiFouXianShi;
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

    private void setShiFouXianShi(String value) {
        this.shiFouXianShi = value;
    }

    /**
     * 非空输入形参：是否显示
     */
    public String getShiFouXianShi() {
        return this.shiFouXianShi;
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
        slots.put("zhuTi", GromaValues.encode(this.zhuTi));
        slots.put("shiFouXianShi", GromaValues.encode(this.shiFouXianShi));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.zhuTi = GromaValues.toText(slots.get("zhuTi"));
        this.shiFouXianShi = GromaValues.toText(slots.get("shiFouXianShi"));
    }
}
