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
 * 瞬时过程状态机：更新要素样式（方圆过程原名：更新要素样式；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "Vr9Fc18cQwCWaDaCHfH",
        zhName = "更新要素样式",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceUpdateYaoSuYangShiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：是否贴地
     */
    private String shiFouTieDi;

    /**
     * 非空输入形参：图形类型
     */
    private String tuXingType;

    /**
     * 非空输入形参：透明度
     */
    private double touMingDu;

    /**
     * 非空输入形参：标识
     */
    private String identifier;

    /**
     * 非空输入形参：主题
     */
    private String zhuTi;

    /**
     * 非空输入形参：颜色
     */
    private String yanSe;

    public GisDiTuServiceUpdateYaoSuYangShiProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String shiFouTieDi, String tuXingType, double touMingDu,
            String identifier, String zhuTi, String yanSe) {
        super(ctx, self, "ent:Vr9Fc18cQwCWaDaCHfH", "更新要素样式", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 更新要素样式");
        this.self = self;
        this.shiFouTieDi = shiFouTieDi;
        this.tuXingType = tuXingType;
        this.touMingDu = touMingDu;
        this.identifier = identifier;
        this.zhuTi = zhuTi;
        this.yanSe = yanSe;
    }

    private void setShiFouTieDi(String value) {
        this.shiFouTieDi = value;
    }

    /**
     * 非空输入形参：是否贴地
     */
    public String getShiFouTieDi() {
        return this.shiFouTieDi;
    }

    private void setTuXingType(String value) {
        this.tuXingType = value;
    }

    /**
     * 非空输入形参：图形类型
     */
    public String getTuXingType() {
        return this.tuXingType;
    }

    private void setTouMingDu(double value) {
        this.touMingDu = value;
    }

    /**
     * 非空输入形参：透明度
     */
    public double getTouMingDu() {
        return this.touMingDu;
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

    private void setYanSe(String value) {
        this.yanSe = value;
    }

    /**
     * 非空输入形参：颜色
     */
    public String getYanSe() {
        return this.yanSe;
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
        slots.put("shiFouTieDi", GromaValues.encode(this.shiFouTieDi));
        slots.put("tuXingType", GromaValues.encode(this.tuXingType));
        slots.put("touMingDu", GromaValues.encode(this.touMingDu));
        slots.put("identifier", GromaValues.encode(this.identifier));
        slots.put("zhuTi", GromaValues.encode(this.zhuTi));
        slots.put("yanSe", GromaValues.encode(this.yanSe));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiFouTieDi = GromaValues.toText(slots.get("shiFouTieDi"));
        this.tuXingType = GromaValues.toText(slots.get("tuXingType"));
        if (slots.get("touMingDu") != null) this.touMingDu = GromaValues.toDouble(slots.get("touMingDu"));
        this.identifier = GromaValues.toText(slots.get("identifier"));
        this.zhuTi = GromaValues.toText(slots.get("zhuTi"));
        this.yanSe = GromaValues.toText(slots.get("yanSe"));
    }
}
