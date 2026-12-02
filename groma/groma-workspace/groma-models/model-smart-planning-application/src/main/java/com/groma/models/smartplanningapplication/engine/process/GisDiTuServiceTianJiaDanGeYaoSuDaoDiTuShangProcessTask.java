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
 * 瞬时过程状态机：添加单个要素到地图上（方圆过程原名：添加单个要素到地图上；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "ewCDQksodRRI02RURSE",
        zhName = "添加单个要素到地图上",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：单个要素信息
     */
    private String danGeYaoSuInfo;

    public GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String danGeYaoSuInfo) {
        super(ctx, self, "ent:ewCDQksodRRI02RURSE", "添加单个要素到地图上", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 添加单个要素到地图上");
        this.self = self;
        this.danGeYaoSuInfo = danGeYaoSuInfo;
    }

    private void setDanGeYaoSuInfo(String value) {
        this.danGeYaoSuInfo = value;
    }

    /**
     * 非空输入形参：单个要素信息
     */
    public String getDanGeYaoSuInfo() {
        return this.danGeYaoSuInfo;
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
        slots.put("danGeYaoSuInfo", GromaValues.encode(this.danGeYaoSuInfo));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.danGeYaoSuInfo = GromaValues.toText(slots.get("danGeYaoSuInfo"));
    }
}
