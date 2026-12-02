package com.groma.models.smartplanningapplication.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.AgentlbEntity;
import com.groma.models.smartplanningapplication.model.entity.AreaDianEntity;
import com.groma.models.smartplanningapplication.model.entity.AreaYangShiEntity;
import com.groma.models.smartplanningapplication.model.entity.BanSuiInfoEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.DiTuDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.smartplanningapplication.model.entity.FeiJiDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.FileInfoEntity;
import com.groma.models.smartplanningapplication.model.entity.FileServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.FileTypeEntity;
import com.groma.models.smartplanningapplication.model.entity.GeoPointEntity;
import com.groma.models.smartplanningapplication.model.entity.GeoRegionEntity;
import com.groma.models.smartplanningapplication.model.entity.GeoRouteEntity;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.HangXianDianEntity;
import com.groma.models.smartplanningapplication.model.entity.PointYangShiEntity;
import com.groma.models.smartplanningapplication.model.entity.RouteYangShiEntity;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionlbEntity;
import com.groma.models.smartplanningapplication.model.entity.SheShiDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import com.groma.models.smartplanningapplication.model.entity.TargetDianEntity;
import com.groma.models.smartplanningapplication.model.entity.WaterSurfaceJianTingDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.ZuoZhanTimeEntity;
import com.groma.models.smartplanningapplication.model.vo.AgentfwVO;
import com.groma.models.smartplanningapplication.model.vo.AgentlbVO;
import com.groma.models.smartplanningapplication.model.vo.AreaDianVO;
import com.groma.models.smartplanningapplication.model.vo.AreaYangShiVO;
import com.groma.models.smartplanningapplication.model.vo.BanSuiInfoVO;
import com.groma.models.smartplanningapplication.model.vo.CombatIntentAnalyzeAgentVO;
import com.groma.models.smartplanningapplication.model.vo.CombatPlanGenerateAgentVO;
import com.groma.models.smartplanningapplication.model.vo.CombatPlanVO;
import com.groma.models.smartplanningapplication.model.vo.DiTuDanYuanVO;
import com.groma.models.smartplanningapplication.model.vo.DiTuZhanShiObjectVO;
import com.groma.models.smartplanningapplication.model.vo.FeiJiDanYuanVO;
import com.groma.models.smartplanningapplication.model.vo.FileInfoVO;
import com.groma.models.smartplanningapplication.model.vo.FileServiceVO;
import com.groma.models.smartplanningapplication.model.vo.FileTypeVO;
import com.groma.models.smartplanningapplication.model.vo.GeoPointVO;
import com.groma.models.smartplanningapplication.model.vo.GeoRegionVO;
import com.groma.models.smartplanningapplication.model.vo.GeoRouteVO;
import com.groma.models.smartplanningapplication.model.vo.GisDiTuServiceVO;
import com.groma.models.smartplanningapplication.model.vo.HangXianDianVO;
import com.groma.models.smartplanningapplication.model.vo.PointYangShiVO;
import com.groma.models.smartplanningapplication.model.vo.RouteYangShiVO;
import com.groma.models.smartplanningapplication.model.vo.ScenarioConfigGenerateAgentVO;
import com.groma.models.smartplanningapplication.model.vo.SessionRecordManagerVO;
import com.groma.models.smartplanningapplication.model.vo.SessionRecordVO;
import com.groma.models.smartplanningapplication.model.vo.SessionlbVO;
import com.groma.models.smartplanningapplication.model.vo.SheShiDanYuanVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppSceneVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningSituationMapVO;
import com.groma.models.smartplanningapplication.model.vo.TargetDianVO;
import com.groma.models.smartplanningapplication.model.vo.WaterSurfaceJianTingDanYuanVO;
import com.groma.models.smartplanningapplication.model.vo.ZuoZhanTimeVO;

/**
 * 零反射 Entity -> VO 转换器
 */
public final class ModelConvertUtil {
    private ModelConvertUtil() {
    }

    public static SessionRecordManagerVO toSessionRecordManagerVO(
            SessionRecordManagerEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SessionRecordManagerVO(entity.getInstanceId(), entity.isAlive(), entity.getSessionRecordList() == null ? null : entity.getSessionRecordList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getHuiHuaShuJu());
    }

    public static CombatPlanGenerateAgentVO toCombatPlanGenerateAgentVO(
            CombatPlanGenerateAgentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new CombatPlanGenerateAgentVO(entity.getInstanceId(), entity.isAlive());
    }

    public static GeoRouteVO toGeoRouteVO(GeoRouteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRouteVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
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

    public static DiTuZhanShiObjectVO toDiTuZhanShiObjectVO(DiTuZhanShiObjectEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DiTuZhanShiObjectVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo());
    }

    public static HangXianDianVO toHangXianDianVO(HangXianDianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new HangXianDianVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getLongitude(), entity.getLatitude(), entity.getHeight(), entity.getSuoShuDanYuanIdentifier(), entity.getSuoShuHangXianIdentifier(), entity.getIndex(), entity.getPlannedIdentifier(), entity.getZhenYingIdentifier());
    }

    public static SmartPlanningSituationMapVO toSmartPlanningSituationMapVO(
            SmartPlanningSituationMapEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SmartPlanningSituationMapVO(entity.getInstanceId(), entity.isAlive(), entity.getChouHuaDiTu() == null ? null : entity.getChouHuaDiTu() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getChouHuaDiTu()), entity.getTaiShiSheShiDanYuan() == null ? null : entity.getTaiShiSheShiDanYuan().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getZuoZhanTime() == null ? null : entity.getZuoZhanTime().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getHangXianDian() == null ? null : entity.getHangXianDian().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getCombatPlan() == null ? null : entity.getCombatPlan().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getZhiDingCombatPlanIdentifier());
    }

    public static TargetDianVO toTargetDianVO(TargetDianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new TargetDianVO(entity.getInstanceId(), entity.isAlive(), entity.getName(), entity.getZhenYing(), entity.getLongitude(), entity.getType(), entity.getLatitude(), entity.getHeight(), entity.getSpeed());
    }

    public static ScenarioConfigGenerateAgentVO toScenarioConfigGenerateAgentVO(
            ScenarioConfigGenerateAgentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ScenarioConfigGenerateAgentVO(entity.getInstanceId(), entity.isAlive());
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

    public static FeiJiDanYuanVO toFeiJiDanYuanVO(FeiJiDanYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FeiJiDanYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getName(), entity.getZhenYing(), entity.getType(), entity.getLongitude(), entity.getLatitude(), entity.getCount(), entity.getSuoShuDanYuanInfo(), entity.getShiLiName());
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

    public static GeoPointVO toGeoPointVO(GeoPointEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoPointVO(entity.getInstanceId(), entity.isAlive(), entity.getLongitude(), entity.getLatitude(), entity.getHeight());
    }

    public static CombatIntentAnalyzeAgentVO toCombatIntentAnalyzeAgentVO(
            CombatIntentAnalyzeAgentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new CombatIntentAnalyzeAgentVO(entity.getInstanceId(), entity.isAlive());
    }

    public static SessionlbVO toSessionlbVO(SessionlbEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SessionlbVO(entity.getInstanceId(), entity.isAlive(), entity.getCreateTime(), entity.getHuiHuaState(), entity.getAgentName(), entity.getHuiHuaId());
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
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getCreateTime(), entity.getName(), entity.getHashValue(), entity.getSize(), entity.getType(), entity.getModifyTime());
    }

    public static RouteYangShiVO toRouteYangShiVO(RouteYangShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new RouteYangShiVO(entity.getInstanceId(), entity.isAlive(), entity.getXianTiaoType(), entity.getYanSe(), entity.getJianGeYanSe(), entity.getXianTiaoWidth(), entity.getTouMingDu(), entity.getJianGeLength(), entity.getMoShi());
    }

    public static PointYangShiVO toPointYangShiVO(PointYangShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new PointYangShiVO(entity.getInstanceId(), entity.isAlive(), entity.getTuPianDiZhi(), entity.getWaiGuanName(), entity.isGenJuTuPianGenerateName(), entity.getYanSe(), entity.getSuoFangBiLi(), entity.getDirectionJiao(), entity.getTouMingDu(), entity.isSuiDistanceSuoFang());
    }

    public static AgentlbVO toAgentlbVO(AgentlbEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AgentlbVO(entity.getInstanceId(), entity.isAlive(), entity.getZhiChiCapacity(), entity.isAvailable(), entity.getName(), entity.getXianShiName(), entity.getMoRenMoXing(), entity.getBanBen());
    }

    public static WaterSurfaceJianTingDanYuanVO toWaterSurfaceJianTingDanYuanVO(
            WaterSurfaceJianTingDanYuanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new WaterSurfaceJianTingDanYuanVO(entity.getInstanceId(), entity.isAlive(), entity.getObjectIdentifier(), entity.getObjectName(), entity.getObjectType(), entity.getZhuTi(), entity.getTuCeng(), entity.getBanJing(), entity.getStateIdentifier(), entity.getKongJianType(), entity.getPointYangShi(), entity.getRouteYangShi(), entity.getGeoPoint(), entity.getGeoRoute(), entity.getGeoRegion(), entity.getAreaYangShi(), entity.getBanSuiInfo(), entity.getLongitude(), entity.getZhenYing(), entity.getType(), entity.getCount(), entity.getSuoShuDanYuanInfo(), entity.getName(), entity.getLatitude(), entity.getShiLiName());
    }

    public static SmartPlanningAppSceneVO toSmartPlanningAppSceneVO(
            SmartPlanningAppSceneEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SmartPlanningAppSceneVO(entity.getInstanceId(), entity.isAlive(), entity.getWoFangYiTu(), entity.getWoFangAvailableBingLi(), entity.getYueShu(), entity.getCombatIntentJiQingBaoInfo(), entity.getSmartPlanningHuiHua(), entity.getAnalyzeCombatIntentAgent() == null ? null : entity.getAnalyzeCombatIntentAgent() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getAnalyzeCombatIntentAgent()), entity.getScenarioConfigGenerateProcedure(), entity.getGenerateCombatPlanAgent() == null ? null : entity.getGenerateCombatPlanAgent() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getGenerateCombatPlanAgent()), entity.getGenerateScenarioConfigAgent() == null ? null : entity.getGenerateScenarioConfigAgent() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getGenerateScenarioConfigAgent()), entity.getCombatIntentAnalyzeProcedure(), entity.getCombatPlanGenerateProcedure(), entity.getCombatIntentAnalyzeResult(), entity.getCombatPlanGenerateResult(), entity.getScenarioConfigResult(), entity.getDiFangQingBao(), entity.getCombatIntentBuChongContent(), entity.getCombatPlanBuChongContent(), entity.getXiangDingGenerateBuChongContent(), entity.getSmartPlanningSituationMap() == null ? null : entity.getSmartPlanningSituationMap() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getSmartPlanningSituationMap()), entity.getSessionRecordManager() == null ? null : entity.getSessionRecordManager() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getSessionRecordManager()));
    }
}
