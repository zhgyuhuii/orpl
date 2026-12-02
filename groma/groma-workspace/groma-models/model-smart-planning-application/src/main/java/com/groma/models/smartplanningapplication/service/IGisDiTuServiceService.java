package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.api.DiTuZhanShiObjectReadOnly;
import java.lang.String;
import java.util.List;

/**
 * GIS地图服务 业务过程服务接口
 */
public interface IGisDiTuServiceService {
    /**
     * 过程「更新要素面板」
     */
    boolean updateYaoSuMianBan(GromaWorldContext ctx, GisDiTuServiceEntity self, String identifier,
            String zhuTi);

    /**
     * 过程「初始化地图场景」
     */
    boolean chuShiHuaDiTuScene(GromaWorldContext ctx, GisDiTuServiceEntity self, String currentTime,
            String zhuTi, String shiFouJinXuanRan3DMoShi, String startTime,
            double fuYangJiaoDuValue, double currentDongHuaSpeed, double directionJiaoDuValue,
            String stopTime, double fanGunJiaoDuValue, String identifier,
            double zhongXinCoordinateLatitude, String shiFouKaiQiShiZhongDongHua,
            double zhongXinCoordinateHeight, String shiFouXianShiTaiYang,
            double zhongXinCoordinateLongitude, String shiFouXianShiYueLiang);

    /**
     * 过程「更新地图对象位置JSON」
     */
    boolean updateDiTuObjectPositionJson(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String timeCoordinate, String zhuTi);

    /**
     * 过程「停止要素移动」
     */
    boolean stopYaoSuYiDong(GromaWorldContext ctx, GisDiTuServiceEntity self, String identifier);

    /**
     * 过程「设置要素闪烁效果」
     */
    boolean sheZhiYaoSuShanShuoXiaoGuo(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi, double buChang, double zuiDaTouMingDu, String yanSe,
            double time);

    /**
     * 过程「清空场景」
     */
    boolean qingKongScene(GromaWorldContext ctx, GisDiTuServiceEntity self, String zhuTi);

    /**
     * 过程「地图动画控制」
     */
    boolean diTuDongHuaKongZhi(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String kongZhiType);

    /**
     * 过程「控制图层树」
     */
    boolean kongZhiTuCengShu(GromaWorldContext ctx, GisDiTuServiceEntity self, String zhuTi,
            String shiFouXianShi);

    /**
     * 过程「移除图层和对象」
     */
    boolean yiChuTuCengHeObject(GromaWorldContext ctx, GisDiTuServiceEntity self, String tuCeng,
            String zhuTi);

    /**
     * 过程「地图上移除对象」
     */
    boolean diTuShangYiChuObject(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi);

    /**
     * 过程「更新要素样式」
     */
    boolean updateYaoSuYangShi(GromaWorldContext ctx, GisDiTuServiceEntity self, String shiFouTieDi,
            String tuXingType, double touMingDu, String identifier, String zhuTi, String yanSe);

    /**
     * 过程「初始化时间轴」
     */
    boolean chuShiHuaTimeZhou(GromaWorldContext ctx, GisDiTuServiceEntity self, String endTime,
            String startTime);

    /**
     * 过程「单个对象上图」
     */
    boolean danGeObjectShangTu(GromaWorldContext ctx, GisDiTuServiceEntity self,
            DiTuZhanShiObjectReadOnly diTuZhanShiObject);

    /**
     * 过程「多对象上图」
     */
    boolean duoObjectShangTu(GromaWorldContext ctx, GisDiTuServiceEntity self,
            List<DiTuZhanShiObjectEntity> diTuZhanShiObject);

    /**
     * 过程「添加单个要素到地图上」
     */
    boolean tianJiaDanGeYaoSuDaoDiTuShang(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String danGeYaoSuInfo);

    /**
     * 过程「地图呈现」
     */
    boolean diTuChengXian(GromaWorldContext ctx, GisDiTuServiceEntity self, String geoInfo);

    /**
     * 过程「更新要素弹出面板Html」
     */
    boolean updateYaoSuDanChuMianBanHtml(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String yaoSuInfo, String zhuTi);

    /**
     * 过程「设置要素爆炸效果」
     */
    boolean sheZhiYaoSuBaoZhaXiaoGuo(GromaWorldContext ctx, GisDiTuServiceEntity self,
            double suoFang, String tuPian, String startTime, double chiXuTime, String identifier,
            String zhuTi);
}
