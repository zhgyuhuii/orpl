package com.groma.models.infohubv1bc37b778.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.infohubv1bc37b778.model.entity.AgentfwEntity;
import com.groma.models.infohubv1bc37b778.model.entity.Agentlb2Entity;
import com.groma.models.infohubv1bc37b778.model.entity.Agentlb3Entity;
import com.groma.models.infohubv1bc37b778.model.entity.AgentlbEntity;
import com.groma.models.infohubv1bc37b778.model.entity.AreaDianEntity;
import com.groma.models.infohubv1bc37b778.model.entity.AreaYangShiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.BanSuiInfoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.CombatPlanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DaMoXingWenDaEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DefaultSceneEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DiTuDanYuanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1bc37b778.model.entity.FanHuiResultEntity;
import com.groma.models.infohubv1bc37b778.model.entity.FeiJiDanYuanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.FileInfoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.FileServiceEntity;
import com.groma.models.infohubv1bc37b778.model.entity.FileTypeEntity;
import com.groma.models.infohubv1bc37b778.model.entity.GeoPointEntity;
import com.groma.models.infohubv1bc37b778.model.entity.GeoRegionEntity;
import com.groma.models.infohubv1bc37b778.model.entity.GeoRouteEntity;
import com.groma.models.infohubv1bc37b778.model.entity.GisDiTuServiceEntity;
import com.groma.models.infohubv1bc37b778.model.entity.GuanKeyCiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.HangXianDianEntity;
import com.groma.models.infohubv1bc37b778.model.entity.JianSuoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.PointYangShiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.QingBaoCaiJiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.QingBaoTotalLanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ResultInfoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.RouteYangShiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1bc37b778.model.entity.Sessionlb2Entity;
import com.groma.models.infohubv1bc37b778.model.entity.Sessionlb3Entity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionlbEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SheShiDanYuanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShiYongMoBanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShuJuYuanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShuYuDingShiTaskEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShuYuTuiSongGuiZeEntity;
import com.groma.models.infohubv1bc37b778.model.entity.TargetDianEntity;
import com.groma.models.infohubv1bc37b778.model.entity.TongZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1bc37b778.model.entity.WaterSurfaceJianTingDanYuanEntity;
import com.groma.models.infohubv1bc37b778.model.entity.WenTiListEntity;
import com.groma.models.infohubv1bc37b778.model.entity.Xhagentfw2Entity;
import com.groma.models.infohubv1bc37b778.model.entity.XhagentfwEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhengJuEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhiNengWenDaBaoGaoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhiNengWenDaHuiHuaEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZuoZhanTimeEntity;
import com.groma.models.infohubv1bc37b778.model.vo.AgentfwVO;
import com.groma.models.infohubv1bc37b778.model.vo.Agentlb2VO;
import com.groma.models.infohubv1bc37b778.model.vo.Agentlb3VO;
import com.groma.models.infohubv1bc37b778.model.vo.AgentlbVO;
import com.groma.models.infohubv1bc37b778.model.vo.AreaDianVO;
import com.groma.models.infohubv1bc37b778.model.vo.AreaYangShiVO;
import com.groma.models.infohubv1bc37b778.model.vo.BanSuiInfoVO;
import com.groma.models.infohubv1bc37b778.model.vo.BaoGaoGeneratePeiZhiVO;
import com.groma.models.infohubv1bc37b778.model.vo.BaoGaoMoBanPeiZhiVO;
import com.groma.models.infohubv1bc37b778.model.vo.BaoGaoMoBanVO;
import com.groma.models.infohubv1bc37b778.model.vo.BaoGaoVO;
import com.groma.models.infohubv1bc37b778.model.vo.CombatPlanVO;
import com.groma.models.infohubv1bc37b778.model.vo.DaMoXingWenDaVO;
import com.groma.models.infohubv1bc37b778.model.vo.DefaultSceneVO;
import com.groma.models.infohubv1bc37b778.model.vo.DiTuDanYuanVO;
import com.groma.models.infohubv1bc37b778.model.vo.DiTuZhanShiObjectVO;
import com.groma.models.infohubv1bc37b778.model.vo.DingShiBaoGaoTaskVO;
import com.groma.models.infohubv1bc37b778.model.vo.FanHuiResultVO;
import com.groma.models.infohubv1bc37b778.model.vo.FeiJiDanYuanVO;
import com.groma.models.infohubv1bc37b778.model.vo.FileInfoVO;
import com.groma.models.infohubv1bc37b778.model.vo.FileServiceVO;
import com.groma.models.infohubv1bc37b778.model.vo.FileTypeVO;
import com.groma.models.infohubv1bc37b778.model.vo.GeoPointVO;
import com.groma.models.infohubv1bc37b778.model.vo.GeoRegionVO;
import com.groma.models.infohubv1bc37b778.model.vo.GeoRouteVO;
import com.groma.models.infohubv1bc37b778.model.vo.GisDiTuServiceVO;
import com.groma.models.infohubv1bc37b778.model.vo.GuanKeyCiVO;
import com.groma.models.infohubv1bc37b778.model.vo.HangXianDianVO;
import com.groma.models.infohubv1bc37b778.model.vo.JianSuoVO;
import com.groma.models.infohubv1bc37b778.model.vo.PointYangShiVO;
import com.groma.models.infohubv1bc37b778.model.vo.QingBaoCaiJiVO;
import com.groma.models.infohubv1bc37b778.model.vo.QingBaoTotalLanVO;
import com.groma.models.infohubv1bc37b778.model.vo.ResultInfoQingDanVO;
import com.groma.models.infohubv1bc37b778.model.vo.ResultInfoVO;
import com.groma.models.infohubv1bc37b778.model.vo.RouteYangShiVO;
import com.groma.models.infohubv1bc37b778.model.vo.SessionRecordManagerVO;
import com.groma.models.infohubv1bc37b778.model.vo.SessionRecordVO;
import com.groma.models.infohubv1bc37b778.model.vo.Sessionlb2VO;
import com.groma.models.infohubv1bc37b778.model.vo.Sessionlb3VO;
import com.groma.models.infohubv1bc37b778.model.vo.SessionlbVO;
import com.groma.models.infohubv1bc37b778.model.vo.SheShiDanYuanVO;
import com.groma.models.infohubv1bc37b778.model.vo.ShiJianTuiSongGuiZeVO;
import com.groma.models.infohubv1bc37b778.model.vo.ShiYongMoBanVO;
import com.groma.models.infohubv1bc37b778.model.vo.ShuJuYuanVO;
import com.groma.models.infohubv1bc37b778.model.vo.ShuYuDingShiTaskVO;
import com.groma.models.infohubv1bc37b778.model.vo.ShuYuTuiSongGuiZeVO;
import com.groma.models.infohubv1bc37b778.model.vo.TargetDianVO;
import com.groma.models.infohubv1bc37b778.model.vo.TongZhiVO;
import com.groma.models.infohubv1bc37b778.model.vo.WaiWangDaMoXingServiceVO;
import com.groma.models.infohubv1bc37b778.model.vo.WaterSurfaceJianTingDanYuanVO;
import com.groma.models.infohubv1bc37b778.model.vo.WenTiListVO;
import com.groma.models.infohubv1bc37b778.model.vo.Xhagentfw2VO;
import com.groma.models.infohubv1bc37b778.model.vo.XhagentfwVO;
import com.groma.models.infohubv1bc37b778.model.vo.ZhengJuVO;
import com.groma.models.infohubv1bc37b778.model.vo.ZhiNengWenDaBaoGaoVO;
import com.groma.models.infohubv1bc37b778.model.vo.ZhiNengWenDaHuiHuaVO;
import com.groma.models.infohubv1bc37b778.model.vo.ZhuanTiPeiZhiVO;
import com.groma.models.infohubv1bc37b778.model.vo.ZhuanTiVO;
import com.groma.models.infohubv1bc37b778.model.vo.ZuoZhanTimeVO;

/**
 * 零反射 Entity -> VO 转换器
 */
public final class ModelConvertUtil {
    private ModelConvertUtil() {
    }

    public static WenTiListVO toWenTiListVO(WenTiListEntity entity) {
        if (entity == null) {
            return null;
        }
        return new WenTiListVO(entity.getInstanceId(), entity.isAlive(), entity.getWenTiContent(), entity.getYongHuJiaoSe());
    }

    public static BaoGaoGeneratePeiZhiVO toBaoGaoGeneratePeiZhiVO(
            BaoGaoGeneratePeiZhiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BaoGaoGeneratePeiZhiVO(entity.getInstanceId(), entity.isAlive());
    }

    public static ZhiNengWenDaBaoGaoVO toZhiNengWenDaBaoGaoVO(ZhiNengWenDaBaoGaoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZhiNengWenDaBaoGaoVO(entity.getInstanceId(), entity.isAlive());
    }

    public static GeoRouteVO toGeoRouteVO(GeoRouteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRouteVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static XhagentfwVO toXhagentfwVO(XhagentfwEntity entity) {
        if (entity == null) {
            return null;
        }
        return new XhagentfwVO(entity.getInstanceId(), entity.isAlive());
    }

    public static GuanKeyCiVO toGuanKeyCiVO(GuanKeyCiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GuanKeyCiVO(entity.getInstanceId(), entity.isAlive(), entity.getGuanKeyCiId(), entity.getGuanKeyCiContent(), entity.getSuoShuBaoGao());
    }

    public static AreaYangShiVO toAreaYangShiVO(AreaYangShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AreaYangShiVO(entity.getInstanceId(), entity.isAlive(), entity.isTianChong(), entity.getTianChongYanSe(), entity.getTianChongTouMingDu(), entity.getCaiZhiType(), entity.isXianShiBianKuang(), entity.getBianKuangYanSe(), entity.getBianKuangWidth(), entity.getBianKuangTouMingDu());
    }

    public static AreaDianVO toAreaDianVO(AreaDianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AreaDianVO(entity.getInstanceId(), entity.isAlive(), entity.getAreaName(), entity.getAreaDianName(), entity.getLongitude(), entity.getLatitude(), entity.getHeight(), entity.getPlannedIdentifier(), entity.getSuoShuHangXianIdentifier(), entity.getSuoShuDanYuanIdentifier());
    }

    public static FileTypeVO toFileTypeVO(FileTypeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileTypeVO(entity.getInstanceId(), entity.isAlive(), entity.getPath(), entity.getName(), entity.getType(), entity.getSize(), entity.getCreateTime(), entity.getModifyTime(), entity.getHashValue());
    }

    public static GeoRegionVO toGeoRegionVO(GeoRegionEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRegionVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static Xhagentfw2VO toXhagentfw2VO(Xhagentfw2Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Xhagentfw2VO(entity.getInstanceId(), entity.isAlive());
    }

    public static DiTuZhanShiObjectVO toDiTuZhanShiObjectVO(DiTuZhanShiObjectEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DiTuZhanShiObjectVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo());
    }

    public static ResultInfoQingDanVO toResultInfoQingDanVO(ResultInfoQingDanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ResultInfoQingDanVO(entity.getInstanceId(), entity.isAlive(), entity.getResultInfo() == null ? null : entity.getResultInfo().getInstanceId(), entity.getEndOriginalYin());
    }

    public static HangXianDianVO toHangXianDianVO(HangXianDianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new HangXianDianVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getLongitude(), entity.getLatitude(), entity.getHeight(), entity.getSuoShuDanYuanIdentifier(), entity.getSuoShuHangXianIdentifier(), entity.getIndex(), entity.getPlannedIdentifier(), entity.getZhenYingIdentifier());
    }

    public static BaoGaoMoBanPeiZhiVO toBaoGaoMoBanPeiZhiVO(BaoGaoMoBanPeiZhiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BaoGaoMoBanPeiZhiVO(entity.getInstanceId(), entity.isAlive(), entity.getJieDianId(), entity.getFuJieDianId(), entity.getName(), entity.getSuoShuZhuanTiId(), entity.getShunXu(), entity.getType(), entity.getLieDingYi(), entity.getGenerateYaoQiu(), entity.getCengJi(), entity.getBianMa(), entity.getShuoMing(), entity.getGenerateFangShi(), entity.getShuJuLaiYuan(), entity.getSuoShuZhuanTi());
    }

    public static QingBaoCaiJiVO toQingBaoCaiJiVO(QingBaoCaiJiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new QingBaoCaiJiVO(entity.getInstanceId(), entity.isAlive());
    }

    public static TargetDianVO toTargetDianVO(TargetDianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new TargetDianVO(entity.getInstanceId(), entity.isAlive(), entity.getName(), entity.getZhenYing(), entity.getLongitude(), entity.getType(), entity.getLatitude(), entity.getHeight(), entity.getSpeed());
    }

    public static ZhengJuVO toZhengJuVO(ZhengJuEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZhengJuVO(entity.getInstanceId(), entity.isAlive(), entity.getSuoShuBaoGao(), entity.getCaiJiTime(), entity.getFaBuTime(), entity.getZhengJuMiaoShu(), entity.getYinYongShuJuYuan(), entity.getOriginalWenLianJie(), entity.getOriginalWenKuaiZhao(), entity.getZhengJuId());
    }

    public static SessionlbVO toSessionlbVO(SessionlbEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SessionlbVO(entity.getInstanceId(), entity.isAlive(), entity.getAgentName(), entity.getCreateTime(), entity.getHuiHuaState(), entity.getHuiHuaId());
    }

    public static Sessionlb2VO toSessionlb2VO(Sessionlb2Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Sessionlb2VO(entity.getInstanceId(), entity.isAlive(), entity.getAgentName(), entity.getCreateTime(), entity.getHuiHuaState(), entity.getHuiHuaId());
    }

    public static FileServiceVO toFileServiceVO(FileServiceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileServiceVO(entity.getInstanceId(), entity.isAlive());
    }

    public static ZuoZhanTimeVO toZuoZhanTimeVO(ZuoZhanTimeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZuoZhanTimeVO(entity.getInstanceId(), entity.isAlive(), entity.getStage(), entity.getStartTime(), entity.getPlannedIdentifier(), entity.getEndTime(), entity.getTimeDanWei(), entity.getDiYu(), entity.getTaskName(), entity.getWanChengBiaoZhi(), entity.getZhenYingIdentifier(), entity.getTaskExecuteZhuTi());
    }

    public static DaMoXingWenDaVO toDaMoXingWenDaVO(DaMoXingWenDaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DaMoXingWenDaVO(entity.getInstanceId(), entity.isAlive());
    }

    public static BanSuiInfoVO toBanSuiInfoVO(BanSuiInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BanSuiInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getHtmlYeMian(), entity.getXPianYiLiang(), entity.getYPianYiLiang(), entity.isXianShiGuanBiAnNiu(), entity.isZiDongGuanBi(), entity.getZiDongGuanBiTime(), entity.isShiQuJiaoDianShiGuanBi(), entity.isQieHuanXianShi());
    }

    public static SheShiDanYuanVO toSheShiDanYuanVO(SheShiDanYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SheShiDanYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getLongitude(), entity.getZhenYing(), entity.getType(), entity.getCount(), entity.getSuoShuDanYuanInfo(), entity.getName(), entity.getLatitude(), entity.getShiLiName());
    }

    public static ShuJuYuanVO toShuJuYuanVO(ShuJuYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShuJuYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getShuJuYuanId(), entity.getName(), entity.getYuMingLianJie(), entity.getCaiJiPinLvXianZhi());
    }

    public static ShiJianTuiSongGuiZeVO toShiJianTuiSongGuiZeVO(ShiJianTuiSongGuiZeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShiJianTuiSongGuiZeVO(entity.getInstanceId(), entity.isAlive(), entity.getShiJianTuiSongGuiZeId(), entity.getGuiZeName(), entity.getSuoShuZhuanTi(), entity.getShiJianMiaoShu(), entity.getShangCiExecuteRiQi(), entity.getSuoShuZhuanTiId());
    }

    public static GisDiTuServiceVO toGisDiTuServiceVO(GisDiTuServiceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GisDiTuServiceVO(entity.getInstanceId(), entity.isAlive());
    }

    public static AgentfwVO toAgentfwVO(AgentfwEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AgentfwVO(entity.getInstanceId(), entity.isAlive());
    }

    public static DingShiBaoGaoTaskVO toDingShiBaoGaoTaskVO(DingShiBaoGaoTaskEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DingShiBaoGaoTaskVO(entity.getInstanceId(), entity.isAlive(), entity.getDingShiBaoGaoTaskId(), entity.getTaskName(), entity.getSuoShuZhuanTi(), entity.getExecuteRiQi(), entity.getExecuteTime(), entity.getBuChongYaoQiu(), entity.getJieShouFanWei(), entity.getCreateRen(), entity.getShangCiExecuteRiQi(), entity.getQiYongState(), entity.getSuoShuZhuanTiId());
    }

    public static TongZhiVO toTongZhiVO(TongZhiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new TongZhiVO(entity.getInstanceId(), entity.isAlive(), entity.getTongZhiId(), entity.getJieShouRen(), entity.getRelationObject(), entity.getContent(), entity.getFaSongTime());
    }

    public static FeiJiDanYuanVO toFeiJiDanYuanVO(FeiJiDanYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FeiJiDanYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getName(), entity.getZhenYing(), entity.getType(), entity.getLongitude(), entity.getLatitude(), entity.getCount(), entity.getSuoShuDanYuanInfo(), entity.getShiLiName());
    }

    public static ZhuanTiVO toZhuanTiVO(ZhuanTiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZhuanTiVO(entity.getInstanceId(), entity.isAlive(), entity.getZhuanTiId(), entity.getZhuanTiName(), entity.getMiaoShu(), entity.getCreateRen(), entity.getBaoGaoMoBanYaoQiu());
    }

    public static DiTuDanYuanVO toDiTuDanYuanVO(DiTuDanYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DiTuDanYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getLongitude(), entity.getLatitude(), entity.getHeight(), entity.getName(), entity.getType(), entity.getIdentifier(), entity.getPlannedIdentifier(), entity.getZhenYingIdentifier(), entity.getCount(), entity.getSuoShuBianGroup());
    }

    public static SessionRecordVO toSessionRecordVO(SessionRecordEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SessionRecordVO(entity.getInstanceId(), entity.isAlive(), entity.getHuiHuaIdentifier(), entity.getTiJiaoContent(), entity.getHuiHuaState(), entity.getGenerateProcedureContent(), entity.getGenerateResultContent(), entity.getErrorMessage());
    }

    public static SessionRecordManagerVO toSessionRecordManagerVO(
            SessionRecordManagerEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SessionRecordManagerVO(entity.getInstanceId(), entity.isAlive(), entity.getSessionRecordList() == null ? null : entity.getSessionRecordList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getHuiHuaShuJu());
    }

    public static ResultInfoVO toResultInfoVO(ResultInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ResultInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getHuiDaContent());
    }

    public static FanHuiResultVO toFanHuiResultVO(FanHuiResultEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FanHuiResultVO(entity.getInstanceId(), entity.isAlive(), entity.getResultInfoQingDan() == null ? null : entity.getResultInfoQingDan().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getBatchNo());
    }

    public static AgentlbVO toAgentlbVO(AgentlbEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AgentlbVO(entity.getInstanceId(), entity.isAlive(), entity.getBanBen(), entity.getName(), entity.isAvailable(), entity.getMoRenMoXing(), entity.getXianShiName(), entity.getZhiChiCapacity());
    }

    public static Agentlb2VO toAgentlb2VO(Agentlb2Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Agentlb2VO(entity.getInstanceId(), entity.isAlive(), entity.getBanBen(), entity.getName(), entity.isAvailable(), entity.getMoRenMoXing(), entity.getXianShiName(), entity.getZhiChiCapacity());
    }

    public static QingBaoTotalLanVO toQingBaoTotalLanVO(QingBaoTotalLanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new QingBaoTotalLanVO(entity.getInstanceId(), entity.isAlive());
    }

    public static BaoGaoMoBanVO toBaoGaoMoBanVO(BaoGaoMoBanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BaoGaoMoBanVO(entity.getInstanceId(), entity.isAlive(), entity.getMoBanId(), entity.getJieGouName(), entity.getZhangJieShunXu(), entity.getSuoShuZhuanTi(), entity.getShiFouKePeiZhi());
    }

    public static ZhuanTiPeiZhiVO toZhuanTiPeiZhiVO(ZhuanTiPeiZhiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZhuanTiPeiZhiVO(entity.getInstanceId(), entity.isAlive());
    }

    public static GeoPointVO toGeoPointVO(GeoPointEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoPointVO(entity.getInstanceId(), entity.isAlive(), entity.getLongitude(), entity.getLatitude(), entity.getHeight());
    }

    public static Sessionlb3VO toSessionlb3VO(Sessionlb3Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Sessionlb3VO(entity.getInstanceId(), entity.isAlive(), entity.getCreateTime(), entity.getHuiHuaState(), entity.getAgentName(), entity.getHuiHuaId());
    }

    public static ZhiNengWenDaHuiHuaVO toZhiNengWenDaHuiHuaVO(ZhiNengWenDaHuiHuaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZhiNengWenDaHuiHuaVO(entity.getInstanceId(), entity.isAlive(), entity.getHuiHuaId(), entity.getTiWenRen(), entity.getWenTi(), entity.getXuanZeZhuanTi(), entity.getGenerateBaoGao(), entity.getTiWenTime());
    }

    public static CombatPlanVO toCombatPlanVO(CombatPlanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new CombatPlanVO(entity.getInstanceId(), entity.isAlive(), entity.getName(), entity.getMiaoShu(), entity.getPlannedIdentifier(), entity.getCreateTime());
    }

    public static FileInfoVO toFileInfoVO(FileInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getCreateTime(), entity.getName(), entity.getHashValue(), entity.getType(), entity.getSize(), entity.getModifyTime());
    }

    public static RouteYangShiVO toRouteYangShiVO(RouteYangShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new RouteYangShiVO(entity.getInstanceId(), entity.isAlive(), entity.getXianTiaoType(), entity.getYanSe(), entity.getJianGeYanSe(), entity.getXianTiaoWidth(), entity.getTouMingDu(), entity.getJianGeLength(), entity.getMoShi());
    }

    public static BaoGaoVO toBaoGaoVO(BaoGaoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BaoGaoVO(entity.getInstanceId(), entity.isAlive(), entity.getBaoGaoId(), entity.getBiaoTi(), entity.getZhengWen(), entity.getZhaiYao(), entity.getGenerateTime(), entity.getSuoShuTime(), entity.getCreateRen(), entity.getSuoShuZhuanTi(), entity.getBaoGaoTaskId(), entity.getTaskType());
    }

    public static PointYangShiVO toPointYangShiVO(PointYangShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new PointYangShiVO(entity.getInstanceId(), entity.isAlive(), entity.getTuPianDiZhi(), entity.getWaiGuanName(), entity.isGenJuTuPianGenerateName(), entity.getYanSe(), entity.getSuoFangBiLi(), entity.getDirectionJiao(), entity.getTouMingDu(), entity.isSuiDistanceSuoFang());
    }

    public static JianSuoVO toJianSuoVO(JianSuoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new JianSuoVO(entity.getInstanceId(), entity.isAlive(), entity.getJianSuoId(), entity.getJianSuoRen(), entity.getJianSuoCi(), entity.getSuoShuZhuanTi(), entity.getJianSuoTime(), entity.getResultCount());
    }

    public static WaiWangDaMoXingServiceVO toWaiWangDaMoXingServiceVO(
            WaiWangDaMoXingServiceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new WaiWangDaMoXingServiceVO(entity.getInstanceId(), entity.isAlive());
    }

    public static Agentlb3VO toAgentlb3VO(Agentlb3Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Agentlb3VO(entity.getInstanceId(), entity.isAlive(), entity.getZhiChiCapacity(), entity.isAvailable(), entity.getName(), entity.getXianShiName(), entity.getMoRenMoXing(), entity.getBanBen());
    }

    public static WaterSurfaceJianTingDanYuanVO toWaterSurfaceJianTingDanYuanVO(
            WaterSurfaceJianTingDanYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new WaterSurfaceJianTingDanYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getLongitude(), entity.getZhenYing(), entity.getType(), entity.getCount(), entity.getSuoShuDanYuanInfo(), entity.getName(), entity.getLatitude(), entity.getShiLiName());
    }

    public static DefaultSceneVO toDefaultSceneVO(DefaultSceneEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DefaultSceneVO(entity.getInstanceId(), entity.isAlive(), entity.getBaoGaoId(), entity.getZhiNengWenDaBaoGao1() == null ? null : entity.getZhiNengWenDaBaoGao1().getInstanceId(), entity.getYongHuTiChuWenTi(), entity.getWenDaSiKaoContent(), entity.getZhuanTiName(), entity.getZhuanTiJianJie(), entity.getZhuanTiList() == null ? null : entity.getZhuanTiList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getCreateDingShiBaoGaoTask() == null ? null : entity.getCreateDingShiBaoGaoTask().getInstanceId(), entity.getDingShiBaoGaoTaskList() == null ? null : entity.getDingShiBaoGaoTaskList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getReDianShiJianList() == null ? null : entity.getReDianShiJianList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getCreateShiJianTuiSongGuiZe() == null ? null : entity.getCreateShiJianTuiSongGuiZe().getInstanceId(), entity.getShiJianTuiSongGuiZeList() == null ? null : entity.getShiJianTuiSongGuiZeList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getMeiRiBaoGaoListShuJu() == null ? null : entity.getMeiRiBaoGaoListShuJu().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getBaoGaoXiangQingShuJu() == null ? null : entity.getBaoGaoXiangQingShuJu().getInstanceId(), entity.getSessionRecordManager1() == null ? null : entity.getSessionRecordManager1().getInstanceId(), entity.getSiKaoProcedure(), entity.getCurrentHuiHuaId(), entity.getQingBaoTotalLan1() == null ? null : entity.getQingBaoTotalLan1().getInstanceId(), entity.getReDianShiJianTuiSongCount(), entity.getBenYueAlreadyGenerateBaoGaoShuCount(), entity.getJianKongZhuanTiCount(), entity.getBenRiNewZengQingBaoCount(), entity.getZhuanTiPeiZhi1() == null ? null : entity.getZhuanTiPeiZhi1().getInstanceId(), entity.getZhuanTiId(), entity.getXiuGaiZhuanTiId(), entity.getXiuGaiZhuanTiName(), entity.getXiuGaiZhuanTiYaoQiu(), entity.getMoBanZhuanTiId(), entity.getZhuanTiXiangQing() == null ? null : entity.getZhuanTiXiangQing().getInstanceId(), entity.getBaoGaoMoBanPeiZhiShuJu() == null ? null : entity.getBaoGaoMoBanPeiZhiShuJu().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getNewZengBaoGaoMoBanPeiZhi() == null ? null : entity.getNewZengBaoGaoMoBanPeiZhi().getInstanceId(), entity.getXiuGaiMoBanZhuanTiId(), entity.getXiuGaiBaoGaoMoBanPeiZhi() == null ? null : entity.getXiuGaiBaoGaoMoBanPeiZhi().getInstanceId(), entity.getJieDianId(), entity.getMoBanPeiZhiSuoShuZhuanTiId(), entity.getBaoGaoZhongXinList() == null ? null : entity.getBaoGaoZhongXinList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getReDianYuQingList() == null ? null : entity.getReDianYuQingList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getBaoGaoGeneratePeiZhi1() == null ? null : entity.getBaoGaoGeneratePeiZhi1().getInstanceId(), entity.getShiJianId(), entity.getShiJianState(), entity.getTaskId(), entity.getTaskState(), entity.getTaskXiangQingId(), entity.getDingShiBaoGaoTaskXiangQing() == null ? null : entity.getDingShiBaoGaoTaskXiangQing().getInstanceId(), entity.getGuiZeXiangQingId(), entity.getShiJianTuiSongGuiZeXiangQing() == null ? null : entity.getShiJianTuiSongGuiZeXiangQing().getInstanceId(), entity.getShanChuGuiZeId(), entity.getShanChuTaskId(), entity.getXiuGaiGuiZeId(), entity.getShiJianXiuGaiContent(), entity.getXiuGaiTaskId(), entity.getXiuGaiDingShiBaoGaoTask() == null ? null : entity.getXiuGaiDingShiBaoGaoTask().getInstanceId(), entity.getMoBanGenerateYaoQiu(), entity.getAiXiuGaiPeiZhiZhuanTiId(), entity.getAiXiuGaiPeiZhiZhuanTiName(), entity.getAiXiuGaiPeiZhiMiaoShu(), entity.getAiHuiHuaId(), entity.getAiSiKaoProcedure(), entity.getAiWenDaResult(), entity.getAiSessionRecordManager() == null ? null : entity.getAiSessionRecordManager().getInstanceId(), entity.getQingBaoCaiJi1() == null ? null : entity.getQingBaoCaiJi1().getInstanceId());
    }

    public static ShiYongMoBanVO toShiYongMoBanVO(ShiYongMoBanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShiYongMoBanVO(entity.getInstanceId(), entity.isAlive(), entity.getZhuanTi() == null ? null : entity.getZhuanTi().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getBaoGaoMoBan() == null ? null : entity.getBaoGaoMoBan().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static ShuYuTuiSongGuiZeVO toShuYuTuiSongGuiZeVO(ShuYuTuiSongGuiZeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShuYuTuiSongGuiZeVO(entity.getInstanceId(), entity.isAlive(), entity.getShiJianTuiSongGuiZe() == null ? null : entity.getShiJianTuiSongGuiZe().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getZhuanTi() == null ? null : entity.getZhuanTi().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static ShuYuDingShiTaskVO toShuYuDingShiTaskVO(ShuYuDingShiTaskEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShuYuDingShiTaskVO(entity.getInstanceId(), entity.isAlive(), entity.getDingShiBaoGaoTask() == null ? null : entity.getDingShiBaoGaoTask().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getZhuanTi() == null ? null : entity.getZhuanTi().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }
}
