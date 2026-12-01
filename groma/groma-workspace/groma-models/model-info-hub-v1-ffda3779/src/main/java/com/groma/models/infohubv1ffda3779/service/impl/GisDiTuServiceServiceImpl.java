package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceChuShiHuaDiTuSceneProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceChuShiHuaTimeZhouProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDanGeObjectShangTuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDiTuChengXianProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDiTuDongHuaKongZhiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDiTuShangYiChuObjectProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDuoObjectShangTuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceKongZhiTuCengShuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceQingKongSceneProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceStopYaoSuYiDongProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateYaoSuMianBanProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateYaoSuYangShiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceYiChuTuCengHeObjectProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GisDiTuServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.DiTuZhanShiObjectReadOnly;
import com.groma.models.infohubv1ffda3779.service.IGisDiTuServiceService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * GIS地图服务 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class GisDiTuServiceServiceImpl implements IGisDiTuServiceService {
    @Override
    public boolean updateYaoSuMianBan(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi) {
        // @GromaUserCode-START ["6hAPQC0t1vsWD9ejqeV"]
        // 过程「更新要素面板」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6hAPQC0t1vsWD9ejqeV"]

        return new GisDiTuServiceUpdateYaoSuMianBanProcessTask(ctx, self, identifier, zhuTi).startTopLevel();
    }

    @Override
    public boolean chuShiHuaDiTuScene(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String currentTime, String zhuTi, String shiFouJinXuanRan3DMoShi, String startTime,
            double fuYangJiaoDuValue, double currentDongHuaSpeed, double directionJiaoDuValue,
            String stopTime, double fanGunJiaoDuValue, String identifier,
            double zhongXinCoordinateLatitude, String shiFouKaiQiShiZhongDongHua,
            double zhongXinCoordinateHeight, String shiFouXianShiTaiYang,
            double zhongXinCoordinateLongitude, String shiFouXianShiYueLiang) {
        // @GromaUserCode-START ["7C0bxcDfdgUwxNIYDtT"]
        // 过程「初始化地图场景」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["7C0bxcDfdgUwxNIYDtT"]

        return new GisDiTuServiceChuShiHuaDiTuSceneProcessTask(ctx, self, currentTime, zhuTi, shiFouJinXuanRan3DMoShi, startTime, fuYangJiaoDuValue, currentDongHuaSpeed, directionJiaoDuValue, stopTime, fanGunJiaoDuValue, identifier, zhongXinCoordinateLatitude, shiFouKaiQiShiZhongDongHua, zhongXinCoordinateHeight, shiFouXianShiTaiYang, zhongXinCoordinateLongitude, shiFouXianShiYueLiang).startTopLevel();
    }

    @Override
    public boolean updateDiTuObjectPositionJson(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String timeCoordinate, String zhuTi) {
        // @GromaUserCode-START ["KgcFJsXXKA7d9PJ52hq"]
        // 过程「更新地图对象位置JSON」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["KgcFJsXXKA7d9PJ52hq"]

        return new GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask(ctx, self, identifier, timeCoordinate, zhuTi).startTopLevel();
    }

    @Override
    public boolean stopYaoSuYiDong(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier) {
        // @GromaUserCode-START ["Ly7TliEA6etBwHGJs2F"]
        // 过程「停止要素移动」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Ly7TliEA6etBwHGJs2F"]

        return new GisDiTuServiceStopYaoSuYiDongProcessTask(ctx, self, identifier).startTopLevel();
    }

    @Override
    public boolean sheZhiYaoSuShanShuoXiaoGuo(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi, double buChang, double zuiDaTouMingDu, String yanSe,
            double time) {
        // @GromaUserCode-START ["OVrUDhb8B63U2R7pAHc"]
        // 过程「设置要素闪烁效果」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["OVrUDhb8B63U2R7pAHc"]

        return new GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask(ctx, self, identifier, zhuTi, buChang, zuiDaTouMingDu, yanSe, time).startTopLevel();
    }

    @Override
    public boolean qingKongScene(GromaWorldContext ctx, GisDiTuServiceEntity self, String zhuTi) {
        // @GromaUserCode-START ["PMH0PRDS5GljpsOF6fj"]
        // 过程「清空场景」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["PMH0PRDS5GljpsOF6fj"]

        return new GisDiTuServiceQingKongSceneProcessTask(ctx, self, zhuTi).startTopLevel();
    }

    @Override
    public boolean diTuDongHuaKongZhi(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String kongZhiType) {
        // @GromaUserCode-START ["QQS0PWO1q0NBAZDEg6b"]
        // 过程「地图动画控制」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["QQS0PWO1q0NBAZDEg6b"]

        return new GisDiTuServiceDiTuDongHuaKongZhiProcessTask(ctx, self, kongZhiType).startTopLevel();
    }

    @Override
    public boolean kongZhiTuCengShu(GromaWorldContext ctx, GisDiTuServiceEntity self, String zhuTi,
            String shiFouXianShi) {
        // @GromaUserCode-START ["T1AeolPYr3x0aly1Bx0"]
        // 过程「控制图层树」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["T1AeolPYr3x0aly1Bx0"]

        return new GisDiTuServiceKongZhiTuCengShuProcessTask(ctx, self, zhuTi, shiFouXianShi).startTopLevel();
    }

    @Override
    public boolean yiChuTuCengHeObject(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String tuCeng, String zhuTi) {
        // @GromaUserCode-START ["UIldc3bQC7D4w3VRGda"]
        // 过程「移除图层和对象」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["UIldc3bQC7D4w3VRGda"]

        return new GisDiTuServiceYiChuTuCengHeObjectProcessTask(ctx, self, tuCeng, zhuTi).startTopLevel();
    }

    @Override
    public boolean diTuShangYiChuObject(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String zhuTi) {
        // @GromaUserCode-START ["VBueTjXkPFZsI9kyxvN"]
        // 过程「地图上移除对象」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VBueTjXkPFZsI9kyxvN"]

        return new GisDiTuServiceDiTuShangYiChuObjectProcessTask(ctx, self, identifier, zhuTi).startTopLevel();
    }

    @Override
    public boolean updateYaoSuYangShi(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String shiFouTieDi, String tuXingType, double touMingDu, String identifier,
            String zhuTi, String yanSe) {
        // @GromaUserCode-START ["Vr9Fc18cQwCWaDaCHfH"]
        // 过程「更新要素样式」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Vr9Fc18cQwCWaDaCHfH"]

        return new GisDiTuServiceUpdateYaoSuYangShiProcessTask(ctx, self, shiFouTieDi, tuXingType, touMingDu, identifier, zhuTi, yanSe).startTopLevel();
    }

    @Override
    public boolean chuShiHuaTimeZhou(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String endTime, String startTime) {
        // @GromaUserCode-START ["Xd9HNb3GDD6iHzBnyyr"]
        // 过程「初始化时间轴」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Xd9HNb3GDD6iHzBnyyr"]

        return new GisDiTuServiceChuShiHuaTimeZhouProcessTask(ctx, self, endTime, startTime).startTopLevel();
    }

    @Override
    public boolean danGeObjectShangTu(GromaWorldContext ctx, GisDiTuServiceEntity self,
            DiTuZhanShiObjectReadOnly diTuZhanShiObject) {
        // @GromaUserCode-START ["bd0iFaB2smnrylwXXeZ"]
        // 过程「单个对象上图」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bd0iFaB2smnrylwXXeZ"]

        return new GisDiTuServiceDanGeObjectShangTuProcessTask(ctx, self, diTuZhanShiObject).startTopLevel();
    }

    @Override
    public boolean duoObjectShangTu(GromaWorldContext ctx, GisDiTuServiceEntity self,
            List<DiTuZhanShiObjectEntity> diTuZhanShiObject) {
        // @GromaUserCode-START ["d8vwUXZE4jxdD6hzWoT"]
        // 过程「多对象上图」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["d8vwUXZE4jxdD6hzWoT"]

        return new GisDiTuServiceDuoObjectShangTuProcessTask(ctx, self, diTuZhanShiObject).startTopLevel();
    }

    @Override
    public boolean tianJiaDanGeYaoSuDaoDiTuShang(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String danGeYaoSuInfo) {
        // @GromaUserCode-START ["ewCDQksodRRI02RURSE"]
        // 过程「添加单个要素到地图上」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ewCDQksodRRI02RURSE"]

        return new GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask(ctx, self, danGeYaoSuInfo).startTopLevel();
    }

    @Override
    public boolean diTuChengXian(GromaWorldContext ctx, GisDiTuServiceEntity self, String geoInfo) {
        // @GromaUserCode-START ["jKcxdyhDaxyJkn3hu9n"]
        // 过程「地图呈现」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["jKcxdyhDaxyJkn3hu9n"]

        return new GisDiTuServiceDiTuChengXianProcessTask(ctx, self, geoInfo).startTopLevel();
    }

    @Override
    public boolean updateYaoSuDanChuMianBanHtml(GromaWorldContext ctx, GisDiTuServiceEntity self,
            String identifier, String yaoSuInfo, String zhuTi) {
        // @GromaUserCode-START ["rJaDutEkN44oYKuki55"]
        // 过程「更新要素弹出面板Html」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["rJaDutEkN44oYKuki55"]

        return new GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask(ctx, self, identifier, yaoSuInfo, zhuTi).startTopLevel();
    }

    @Override
    public boolean sheZhiYaoSuBaoZhaXiaoGuo(GromaWorldContext ctx, GisDiTuServiceEntity self,
            double suoFang, String tuPian, String startTime, double chiXuTime, String identifier,
            String zhuTi) {
        // @GromaUserCode-START ["xfOgJxPRy8mUxortBwW"]
        // 过程「设置要素爆炸效果」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["xfOgJxPRy8mUxortBwW"]

        return new GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask(ctx, self, suoFang, tuPian, startTime, chiXuTime, identifier, zhuTi).startTopLevel();
    }
}
