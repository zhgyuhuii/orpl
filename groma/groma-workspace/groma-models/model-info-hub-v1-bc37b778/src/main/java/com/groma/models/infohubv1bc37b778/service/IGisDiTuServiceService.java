package com.groma.models.infohubv1bc37b778.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.infohubv1bc37b778.model.entity.GisDiTuServiceEntity;
import com.groma.models.infohubv1bc37b778.model.entity.api.DiTuZhanShiObjectReadOnly;
import java.lang.String;
import java.util.List;

/**
 * GIS地图服务 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IGisDiTuServiceService {
    /**
     * GIS地图服务（方圆过程原名：更新要素面板）—— 瞬时算子：同步执行完毕
     */
    boolean updateYaoSuMianBan(GromaWorldContext ctx, GisDiTuServiceEntity self, String identifier,
            String zhuTi);

    /**
     * GIS地图服务（方圆过程原名：初始化地图场景）—— 瞬时算子：同步执行完毕
     */
    boolean chuShiHuaDiTuScene(GromaWorldContext ctx, GisDiTuServiceEntity self, String currentTime,
            String zhuTi, String shiFouJinXuanRan3DMoShi, String startTime,
            double fuYangJiaoDuValue, double currentDongHuaSpeed, double directionJiaoDuValue,
            String stopTime, double fanGunJiaoDuValue, String identifier,
            double zhongXinCoordinateLatitude, String shiFouKaiQiShiZhongDongHua,
            double zhongXinCoordinateHeight, String shiFouXianShiTaiYang,
            double zhongXinCoordinateLongitude, String shiFouXianShiYueLiang);

    /**
     * GIS地图服务（方圆过程原名：更新地图对象位置JSON）—— 瞬时算子：同步执行完毕
     */
    boolean updateDiTuObjectPositionJson(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String timeCoordinate, String zhuTi);

    /**
     * GIS地图服务（方圆过程原名：停止要素移动）—— 瞬时算子：同步执行完毕
     */
    boolean stopYaoSuYiDong(GromaWorldContext ctx, GisDiTuServiceEntity self, String identifier);

    /**
     * GIS地图服务（方圆过程原名：设置要素闪烁效果）—— 瞬时算子：同步执行完毕
     */
    boolean sheZhiYaoSuShanShuoXiaoGuo(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi, double buChang, double zuiDaTouMingDu, String yanSe,
            double time);

    /**
     * GIS地图服务（方圆过程原名：清空场景）—— 瞬时算子：同步执行完毕
     */
    boolean qingKongScene(GromaWorldContext ctx, GisDiTuServiceEntity self, String zhuTi);

    /**
     * GIS地图服务（方圆过程原名：地图动画控制）—— 瞬时算子：同步执行完毕
     */
    boolean diTuDongHuaKongZhi(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String kongZhiType);

    /**
     * GIS地图服务（方圆过程原名：控制图层树）—— 瞬时算子：同步执行完毕
     */
    boolean kongZhiTuCengShu(GromaWorldContext ctx, GisDiTuServiceEntity self, String zhuTi,
            String shiFouXianShi);

    /**
     * GIS地图服务（方圆过程原名：移除图层和对象）—— 瞬时算子：同步执行完毕
     */
    boolean yiChuTuCengHeObject(GromaWorldContext ctx, GisDiTuServiceEntity self, String tuCeng,
            String zhuTi);

    /**
     * GIS地图服务（方圆过程原名：地图上移除对象）—— 瞬时算子：同步执行完毕
     */
    boolean diTuShangYiChuObject(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi);

    /**
     * GIS地图服务（方圆过程原名：更新要素样式）—— 瞬时算子：同步执行完毕
     */
    boolean updateYaoSuYangShi(GromaWorldContext ctx, GisDiTuServiceEntity self, String shiFouTieDi,
            String tuXingType, double touMingDu, String identifier, String zhuTi, String yanSe);

    /**
     * GIS地图服务（方圆过程原名：初始化时间轴）—— 瞬时算子：同步执行完毕
     */
    boolean chuShiHuaTimeZhou(GromaWorldContext ctx, GisDiTuServiceEntity self, String endTime,
            String startTime);

    /**
     * GIS地图服务（方圆过程原名：单个对象上图）—— 瞬时算子：同步执行完毕
     */
    boolean danGeObjectShangTu(GromaWorldContext ctx, GisDiTuServiceEntity self,
            DiTuZhanShiObjectReadOnly diTuZhanShiObject);

    /**
     * GIS地图服务（方圆过程原名：多对象上图）—— 瞬时算子：同步执行完毕
     */
    boolean duoObjectShangTu(GromaWorldContext ctx, GisDiTuServiceEntity self,
            List<DiTuZhanShiObjectEntity> diTuZhanShiObject);

    /**
     * GIS地图服务（方圆过程原名：添加单个要素到地图上）—— 瞬时算子：同步执行完毕
     */
    boolean tianJiaDanGeYaoSuDaoDiTuShang(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String danGeYaoSuInfo);

    /**
     * GIS地图服务（方圆过程原名：地图呈现）—— 瞬时算子：同步执行完毕
     */
    boolean diTuChengXian(GromaWorldContext ctx, GisDiTuServiceEntity self, String geoInfo);

    /**
     * GIS地图服务（方圆过程原名：更新要素弹出面板Html）—— 瞬时算子：同步执行完毕
     */
    boolean updateYaoSuDanChuMianBanHtml(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String yaoSuInfo, String zhuTi);

    /**
     * GIS地图服务（方圆过程原名：设置要素爆炸效果）—— 瞬时算子：同步执行完毕
     */
    boolean sheZhiYaoSuBaoZhaXiaoGuo(GromaWorldContext ctx, GisDiTuServiceEntity self,
            double suoFang, String tuPian, String startTime, double chiXuTime, String identifier,
            String zhuTi);
}
