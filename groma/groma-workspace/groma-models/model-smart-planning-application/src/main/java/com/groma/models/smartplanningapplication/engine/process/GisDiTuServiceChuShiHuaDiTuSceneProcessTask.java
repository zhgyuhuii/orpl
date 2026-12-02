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
 * 瞬时过程状态机：初始化地图场景（方圆过程原名：初始化地图场景；宿主对象：GIS地图服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "7C0bxcDfdgUwxNIYDtT",
        zhName = "初始化地图场景",
        kind = "PROCESS_TASK"
)
public final class GisDiTuServiceChuShiHuaDiTuSceneProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：GIS地图服务）
     */
    private final GisDiTuServiceEntity self;

    /**
     * 非空输入形参：当前时间
     */
    private String currentTime;

    /**
     * 非空输入形参：主题
     */
    private String zhuTi;

    /**
     * 非空输入形参：是否仅渲染3D模式
     */
    private String shiFouJinXuanRan3DMoShi;

    /**
     * 非空输入形参：开始时间
     */
    private String startTime;

    /**
     * 非空输入形参：俯仰角度值
     */
    private double fuYangJiaoDuValue;

    /**
     * 非空输入形参：当前动画速度
     */
    private double currentDongHuaSpeed;

    /**
     * 非空输入形参：方向角度值
     */
    private double directionJiaoDuValue;

    /**
     * 非空输入形参：停止时间
     */
    private String stopTime;

    /**
     * 非空输入形参：翻滚角度值
     */
    private double fanGunJiaoDuValue;

    /**
     * 非空输入形参：标识
     */
    private String identifier;

    /**
     * 非空输入形参：中心坐标纬度
     */
    private double zhongXinCoordinateLatitude;

    /**
     * 非空输入形参：是否开启时钟动画
     */
    private String shiFouKaiQiShiZhongDongHua;

    /**
     * 非空输入形参：中心坐标高度
     */
    private double zhongXinCoordinateHeight;

    /**
     * 非空输入形参：是否显示太阳
     */
    private String shiFouXianShiTaiYang;

    /**
     * 非空输入形参：中心坐标经度
     */
    private double zhongXinCoordinateLongitude;

    /**
     * 非空输入形参：是否显示月亮
     */
    private String shiFouXianShiYueLiang;

    public GisDiTuServiceChuShiHuaDiTuSceneProcessTask(GromaWorldContext ctx,
            GisDiTuServiceEntity self, String currentTime, String zhuTi,
            String shiFouJinXuanRan3DMoShi, String startTime, double fuYangJiaoDuValue,
            double currentDongHuaSpeed, double directionJiaoDuValue, String stopTime,
            double fanGunJiaoDuValue, String identifier, double zhongXinCoordinateLatitude,
            String shiFouKaiQiShiZhongDongHua, double zhongXinCoordinateHeight,
            String shiFouXianShiTaiYang, double zhongXinCoordinateLongitude,
            String shiFouXianShiYueLiang) {
        super(ctx, self, "ent:7C0bxcDfdgUwxNIYDtT", "初始化地图场景", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 初始化地图场景");
        this.self = self;
        this.currentTime = currentTime;
        this.zhuTi = zhuTi;
        this.shiFouJinXuanRan3DMoShi = shiFouJinXuanRan3DMoShi;
        this.startTime = startTime;
        this.fuYangJiaoDuValue = fuYangJiaoDuValue;
        this.currentDongHuaSpeed = currentDongHuaSpeed;
        this.directionJiaoDuValue = directionJiaoDuValue;
        this.stopTime = stopTime;
        this.fanGunJiaoDuValue = fanGunJiaoDuValue;
        this.identifier = identifier;
        this.zhongXinCoordinateLatitude = zhongXinCoordinateLatitude;
        this.shiFouKaiQiShiZhongDongHua = shiFouKaiQiShiZhongDongHua;
        this.zhongXinCoordinateHeight = zhongXinCoordinateHeight;
        this.shiFouXianShiTaiYang = shiFouXianShiTaiYang;
        this.zhongXinCoordinateLongitude = zhongXinCoordinateLongitude;
        this.shiFouXianShiYueLiang = shiFouXianShiYueLiang;
    }

    private void setCurrentTime(String value) {
        this.currentTime = value;
    }

    /**
     * 非空输入形参：当前时间
     */
    public String getCurrentTime() {
        return this.currentTime;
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

    private void setShiFouJinXuanRan3DMoShi(String value) {
        this.shiFouJinXuanRan3DMoShi = value;
    }

    /**
     * 非空输入形参：是否仅渲染3D模式
     */
    public String getShiFouJinXuanRan3DMoShi() {
        return this.shiFouJinXuanRan3DMoShi;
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

    private void setFuYangJiaoDuValue(double value) {
        this.fuYangJiaoDuValue = value;
    }

    /**
     * 非空输入形参：俯仰角度值
     */
    public double getFuYangJiaoDuValue() {
        return this.fuYangJiaoDuValue;
    }

    private void setCurrentDongHuaSpeed(double value) {
        this.currentDongHuaSpeed = value;
    }

    /**
     * 非空输入形参：当前动画速度
     */
    public double getCurrentDongHuaSpeed() {
        return this.currentDongHuaSpeed;
    }

    private void setDirectionJiaoDuValue(double value) {
        this.directionJiaoDuValue = value;
    }

    /**
     * 非空输入形参：方向角度值
     */
    public double getDirectionJiaoDuValue() {
        return this.directionJiaoDuValue;
    }

    private void setStopTime(String value) {
        this.stopTime = value;
    }

    /**
     * 非空输入形参：停止时间
     */
    public String getStopTime() {
        return this.stopTime;
    }

    private void setFanGunJiaoDuValue(double value) {
        this.fanGunJiaoDuValue = value;
    }

    /**
     * 非空输入形参：翻滚角度值
     */
    public double getFanGunJiaoDuValue() {
        return this.fanGunJiaoDuValue;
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

    private void setZhongXinCoordinateLatitude(double value) {
        this.zhongXinCoordinateLatitude = value;
    }

    /**
     * 非空输入形参：中心坐标纬度
     */
    public double getZhongXinCoordinateLatitude() {
        return this.zhongXinCoordinateLatitude;
    }

    private void setShiFouKaiQiShiZhongDongHua(String value) {
        this.shiFouKaiQiShiZhongDongHua = value;
    }

    /**
     * 非空输入形参：是否开启时钟动画
     */
    public String getShiFouKaiQiShiZhongDongHua() {
        return this.shiFouKaiQiShiZhongDongHua;
    }

    private void setZhongXinCoordinateHeight(double value) {
        this.zhongXinCoordinateHeight = value;
    }

    /**
     * 非空输入形参：中心坐标高度
     */
    public double getZhongXinCoordinateHeight() {
        return this.zhongXinCoordinateHeight;
    }

    private void setShiFouXianShiTaiYang(String value) {
        this.shiFouXianShiTaiYang = value;
    }

    /**
     * 非空输入形参：是否显示太阳
     */
    public String getShiFouXianShiTaiYang() {
        return this.shiFouXianShiTaiYang;
    }

    private void setZhongXinCoordinateLongitude(double value) {
        this.zhongXinCoordinateLongitude = value;
    }

    /**
     * 非空输入形参：中心坐标经度
     */
    public double getZhongXinCoordinateLongitude() {
        return this.zhongXinCoordinateLongitude;
    }

    private void setShiFouXianShiYueLiang(String value) {
        this.shiFouXianShiYueLiang = value;
    }

    /**
     * 非空输入形参：是否显示月亮
     */
    public String getShiFouXianShiYueLiang() {
        return this.shiFouXianShiYueLiang;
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
        slots.put("currentTime", GromaValues.encode(this.currentTime));
        slots.put("zhuTi", GromaValues.encode(this.zhuTi));
        slots.put("shiFouJinXuanRan3DMoShi", GromaValues.encode(this.shiFouJinXuanRan3DMoShi));
        slots.put("startTime", GromaValues.encode(this.startTime));
        slots.put("fuYangJiaoDuValue", GromaValues.encode(this.fuYangJiaoDuValue));
        slots.put("currentDongHuaSpeed", GromaValues.encode(this.currentDongHuaSpeed));
        slots.put("directionJiaoDuValue", GromaValues.encode(this.directionJiaoDuValue));
        slots.put("stopTime", GromaValues.encode(this.stopTime));
        slots.put("fanGunJiaoDuValue", GromaValues.encode(this.fanGunJiaoDuValue));
        slots.put("identifier", GromaValues.encode(this.identifier));
        slots.put("zhongXinCoordinateLatitude", GromaValues.encode(this.zhongXinCoordinateLatitude));
        slots.put("shiFouKaiQiShiZhongDongHua", GromaValues.encode(this.shiFouKaiQiShiZhongDongHua));
        slots.put("zhongXinCoordinateHeight", GromaValues.encode(this.zhongXinCoordinateHeight));
        slots.put("shiFouXianShiTaiYang", GromaValues.encode(this.shiFouXianShiTaiYang));
        slots.put("zhongXinCoordinateLongitude", GromaValues.encode(this.zhongXinCoordinateLongitude));
        slots.put("shiFouXianShiYueLiang", GromaValues.encode(this.shiFouXianShiYueLiang));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.currentTime = GromaValues.toText(slots.get("currentTime"));
        this.zhuTi = GromaValues.toText(slots.get("zhuTi"));
        this.shiFouJinXuanRan3DMoShi = GromaValues.toText(slots.get("shiFouJinXuanRan3DMoShi"));
        this.startTime = GromaValues.toText(slots.get("startTime"));
        if (slots.get("fuYangJiaoDuValue") != null) this.fuYangJiaoDuValue = GromaValues.toDouble(slots.get("fuYangJiaoDuValue"));
        if (slots.get("currentDongHuaSpeed") != null) this.currentDongHuaSpeed = GromaValues.toDouble(slots.get("currentDongHuaSpeed"));
        if (slots.get("directionJiaoDuValue") != null) this.directionJiaoDuValue = GromaValues.toDouble(slots.get("directionJiaoDuValue"));
        this.stopTime = GromaValues.toText(slots.get("stopTime"));
        if (slots.get("fanGunJiaoDuValue") != null) this.fanGunJiaoDuValue = GromaValues.toDouble(slots.get("fanGunJiaoDuValue"));
        this.identifier = GromaValues.toText(slots.get("identifier"));
        if (slots.get("zhongXinCoordinateLatitude") != null) this.zhongXinCoordinateLatitude = GromaValues.toDouble(slots.get("zhongXinCoordinateLatitude"));
        this.shiFouKaiQiShiZhongDongHua = GromaValues.toText(slots.get("shiFouKaiQiShiZhongDongHua"));
        if (slots.get("zhongXinCoordinateHeight") != null) this.zhongXinCoordinateHeight = GromaValues.toDouble(slots.get("zhongXinCoordinateHeight"));
        this.shiFouXianShiTaiYang = GromaValues.toText(slots.get("shiFouXianShiTaiYang"));
        if (slots.get("zhongXinCoordinateLongitude") != null) this.zhongXinCoordinateLongitude = GromaValues.toDouble(slots.get("zhongXinCoordinateLongitude"));
        this.shiFouXianShiYueLiang = GromaValues.toText(slots.get("shiFouXianShiYueLiang"));
    }
}
