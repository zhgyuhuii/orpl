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
 * 瞬时过程状态机：设置要素闪烁效果（方圆过程原名：设置要素闪烁效果；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "OVrUDhb8B63U2R7pAHc",
        zhName = "设置要素闪烁效果",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask extends GromaProcessTask {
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
     * 非空输入形参：主题
     */
    private String zhuTi;

    /**
     * 非空输入形参：步长
     */
    private double buChang;

    /**
     * 非空输入形参：最大透明度
     */
    private double zuiDaTouMingDu;

    /**
     * 非空输入形参：颜色
     */
    private String yanSe;

    /**
     * 非空输入形参：时间
     */
    private double time;

    public GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String identifier, String zhuTi, double buChang,
            double zuiDaTouMingDu, String yanSe, double time) {
        super(ctx, self, "ent:OVrUDhb8B63U2R7pAHc", "设置要素闪烁效果", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 设置要素闪烁效果");
        this.self = self;
        this.identifier = identifier;
        this.zhuTi = zhuTi;
        this.buChang = buChang;
        this.zuiDaTouMingDu = zuiDaTouMingDu;
        this.yanSe = yanSe;
        this.time = time;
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

    private void setBuChang(double value) {
        this.buChang = value;
    }

    /**
     * 非空输入形参：步长
     */
    public double getBuChang() {
        return this.buChang;
    }

    private void setZuiDaTouMingDu(double value) {
        this.zuiDaTouMingDu = value;
    }

    /**
     * 非空输入形参：最大透明度
     */
    public double getZuiDaTouMingDu() {
        return this.zuiDaTouMingDu;
    }

    private void setYanSe(String value) {
        this.yanSe = value;
    }

    /**
     * 非空输入形参：颜色
     */
    public String getYanSe() {
        return this.yanSe;
    }

    private void setTime(double value) {
        this.time = value;
    }

    /**
     * 非空输入形参：时间
     */
    public double getTime() {
        return this.time;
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
        slots.put("zhuTi", GromaValues.encode(this.zhuTi));
        slots.put("buChang", GromaValues.encode(this.buChang));
        slots.put("zuiDaTouMingDu", GromaValues.encode(this.zuiDaTouMingDu));
        slots.put("yanSe", GromaValues.encode(this.yanSe));
        slots.put("time", GromaValues.encode(this.time));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.identifier = GromaValues.toText(slots.get("identifier"));
        this.zhuTi = GromaValues.toText(slots.get("zhuTi"));
        if (slots.get("buChang") != null) this.buChang = GromaValues.toDouble(slots.get("buChang"));
        if (slots.get("zuiDaTouMingDu") != null) this.zuiDaTouMingDu = GromaValues.toDouble(slots.get("zuiDaTouMingDu"));
        this.yanSe = GromaValues.toText(slots.get("yanSe"));
        if (slots.get("time") != null) this.time = GromaValues.toDouble(slots.get("time"));
    }
}
