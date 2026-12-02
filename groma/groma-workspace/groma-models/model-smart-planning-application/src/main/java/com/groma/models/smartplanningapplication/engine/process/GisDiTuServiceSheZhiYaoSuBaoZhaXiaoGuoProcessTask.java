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
 * 瞬时过程状态机：设置要素爆炸效果（方圆过程原名：设置要素爆炸效果；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "xfOgJxPRy8mUxortBwW",
        zhName = "设置要素爆炸效果",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：缩放
     */
    private double suoFang;

    /**
     * 非空输入形参：图片
     */
    private String tuPian;

    /**
     * 非空输入形参：开始时间
     */
    private String startTime;

    /**
     * 非空输入形参：持续时间
     */
    private double chiXuTime;

    /**
     * 非空输入形参：标识
     */
    private String identifier;

    /**
     * 非空输入形参：主题
     */
    private String zhuTi;

    public GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, double suoFang, String tuPian, String startTime,
            double chiXuTime, String identifier, String zhuTi) {
        super(ctx, self, "ent:xfOgJxPRy8mUxortBwW", "设置要素爆炸效果", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 设置要素爆炸效果");
        this.self = self;
        this.suoFang = suoFang;
        this.tuPian = tuPian;
        this.startTime = startTime;
        this.chiXuTime = chiXuTime;
        this.identifier = identifier;
        this.zhuTi = zhuTi;
    }

    private void setSuoFang(double value) {
        this.suoFang = value;
    }

    /**
     * 非空输入形参：缩放
     */
    public double getSuoFang() {
        return this.suoFang;
    }

    private void setTuPian(String value) {
        this.tuPian = value;
    }

    /**
     * 非空输入形参：图片
     */
    public String getTuPian() {
        return this.tuPian;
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

    private void setChiXuTime(double value) {
        this.chiXuTime = value;
    }

    /**
     * 非空输入形参：持续时间
     */
    public double getChiXuTime() {
        return this.chiXuTime;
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
        slots.put("suoFang", GromaValues.encode(this.suoFang));
        slots.put("tuPian", GromaValues.encode(this.tuPian));
        slots.put("startTime", GromaValues.encode(this.startTime));
        slots.put("chiXuTime", GromaValues.encode(this.chiXuTime));
        slots.put("identifier", GromaValues.encode(this.identifier));
        slots.put("zhuTi", GromaValues.encode(this.zhuTi));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("suoFang") != null) this.suoFang = GromaValues.toDouble(slots.get("suoFang"));
        this.tuPian = GromaValues.toText(slots.get("tuPian"));
        this.startTime = GromaValues.toText(slots.get("startTime"));
        if (slots.get("chiXuTime") != null) this.chiXuTime = GromaValues.toDouble(slots.get("chiXuTime"));
        this.identifier = GromaValues.toText(slots.get("identifier"));
        this.zhuTi = GromaValues.toText(slots.get("zhuTi"));
    }
}
