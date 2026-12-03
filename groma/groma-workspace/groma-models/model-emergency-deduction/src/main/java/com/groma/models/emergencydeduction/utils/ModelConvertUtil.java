package com.groma.models.emergencydeduction.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.AreaWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import com.groma.models.emergencydeduction.model.entity.DisposalPlanEntity;
import com.groma.models.emergencydeduction.model.entity.FileInfoEntity;
import com.groma.models.emergencydeduction.model.entity.FileServiceEntity;
import com.groma.models.emergencydeduction.model.entity.FileTypeEntity;
import com.groma.models.emergencydeduction.model.entity.GeoPointEntity;
import com.groma.models.emergencydeduction.model.entity.GeoRegionEntity;
import com.groma.models.emergencydeduction.model.entity.GeoRouteEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithSectionEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.PlanExecutorEntity;
import com.groma.models.emergencydeduction.model.entity.PlanGeneratorEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallAffectedAreaEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity;
import com.groma.models.emergencydeduction.model.vo.AreaVO;
import com.groma.models.emergencydeduction.model.vo.AreaWithStationVO;
import com.groma.models.emergencydeduction.model.vo.DiTieNeiLaoYingJiTuiYanXiTongVO;
import com.groma.models.emergencydeduction.model.vo.DisposalPlanVO;
import com.groma.models.emergencydeduction.model.vo.FileInfoVO;
import com.groma.models.emergencydeduction.model.vo.FileServiceVO;
import com.groma.models.emergencydeduction.model.vo.FileTypeVO;
import com.groma.models.emergencydeduction.model.vo.GeoPointVO;
import com.groma.models.emergencydeduction.model.vo.GeoRegionVO;
import com.groma.models.emergencydeduction.model.vo.GeoRouteVO;
import com.groma.models.emergencydeduction.model.vo.LineWithSectionVO;
import com.groma.models.emergencydeduction.model.vo.LineWithStationVO;
import com.groma.models.emergencydeduction.model.vo.LineWithTrainVO;
import com.groma.models.emergencydeduction.model.vo.MetroLineVO;
import com.groma.models.emergencydeduction.model.vo.MetroSectionVO;
import com.groma.models.emergencydeduction.model.vo.PlanExecutorVO;
import com.groma.models.emergencydeduction.model.vo.PlanGeneratorVO;
import com.groma.models.emergencydeduction.model.vo.RainfallAffectedAreaVO;
import com.groma.models.emergencydeduction.model.vo.RainfallVO;
import com.groma.models.emergencydeduction.model.vo.SectionWithTrain2VO;
import com.groma.models.emergencydeduction.model.vo.SectionWithTrainVO;
import com.groma.models.emergencydeduction.model.vo.SectionYuYiDongShuiBengVO;
import com.groma.models.emergencydeduction.model.vo.ShiJianQiangVO;
import com.groma.models.emergencydeduction.model.vo.ShiJianVO;
import com.groma.models.emergencydeduction.model.vo.ShuiBengDiaoYunAnPaiVO;
import com.groma.models.emergencydeduction.model.vo.StationVO;
import com.groma.models.emergencydeduction.model.vo.StationWithParkedTrainVO;
import com.groma.models.emergencydeduction.model.vo.StationYuYiDongShuiBengVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionVO;
import com.groma.models.emergencydeduction.model.vo.TrainVO;
import com.groma.models.emergencydeduction.model.vo.YiDongShuiBengVO;
import com.groma.models.emergencydeduction.model.vo.ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanVO;

/**
 * 零反射 Entity -> VO 转换器
 */
public final class ModelConvertUtil {
    private ModelConvertUtil() {
    }

    public static MetroLineVO toMetroLineVO(MetroLineEntity entity) {
        if (entity == null) {
            return null;
        }
        return new MetroLineVO(entity.getInstanceId(), entity.isAlive(), entity.getLineName(), entity.getStartMileage(), entity.getEndMileage(), entity.isAlongIncreasingMileage());
    }

    public static GeoRouteVO toGeoRouteVO(GeoRouteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRouteVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static RainfallVO toRainfallVO(RainfallEntity entity) {
        if (entity == null) {
            return null;
        }
        return new RainfallVO(entity.getInstanceId(), entity.isAlive());
    }

    public static ShuiBengDiaoYunAnPaiVO toShuiBengDiaoYunAnPaiVO(
            ShuiBengDiaoYunAnPaiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShuiBengDiaoYunAnPaiVO(entity.getInstanceId(), entity.isAlive(), entity.getDiaoYunShuiBeng() == null ? null : entity.getDiaoYunShuiBeng() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getDiaoYunShuiBeng()), entity.getTargetSection() == null ? null : entity.getTargetSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTargetSection()), entity.getTargetStation() == null ? null : entity.getTargetStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTargetStation()), entity.getShuiBengBuShuStationRelation() == null ? null : entity.getShuiBengBuShuStationRelation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShuiBengBuShuStationRelation()), entity.getShuiBengBuShuSectionRelation() == null ? null : entity.getShuiBengBuShuSectionRelation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShuiBengBuShuSectionRelation()), entity.getStationIdentifier(), entity.getSectionIdentifier(), entity.getAllStation() == null ? null : entity.getAllStation().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getAllSection() == null ? null : entity.getAllSection().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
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

    public static AreaVO toAreaVO(AreaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AreaVO(entity.getInstanceId(), entity.isAlive(), entity.getCatchmentArea(), entity.getRunoffCoeff(), entity.getEquivalentStorageArea(), entity.getGroundElevation(), entity.getSurfaceDrainCapacity(), entity.getWaterVolume(), entity.getWaterDepth(), entity.getName(), entity.getPosition() == null ? null : entity.getPosition() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getPosition()), entity.getWaterloggingState());
    }

    public static ShiJianVO toShiJianVO(ShiJianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShiJianVO(entity.getInstanceId(), entity.isAlive(), entity.getTime(), entity.getShiJianContent(), entity.getShiJianJiBie() == null ? null : entity.getShiJianJiBie() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShiJianJiBie()), entity.getShiJianTuPian(), entity.getShiJianLianJie());
    }

    public static FileServiceVO toFileServiceVO(FileServiceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileServiceVO(entity.getInstanceId(), entity.isAlive());
    }

    public static PlanGeneratorVO toPlanGeneratorVO(PlanGeneratorEntity entity) {
        if (entity == null) {
            return null;
        }
        return new PlanGeneratorVO(entity.getInstanceId(), entity.isAlive(), entity.getCandidatePlanList() == null ? null : entity.getCandidatePlanList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getRainfall() == null ? null : entity.getRainfall() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getRainfall()), entity.getSurfaceWaterloggingArea() == null ? null : entity.getSurfaceWaterloggingArea() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getSurfaceWaterloggingArea()), entity.getFloodWall() == null ? null : entity.getFloodWall() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getFloodWall()), entity.getMetroSection() == null ? null : entity.getMetroSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroSection()), entity.getTrain() == null ? null : entity.getTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTrain()));
    }

    public static PlanExecutorVO toPlanExecutorVO(PlanExecutorEntity entity) {
        if (entity == null) {
            return null;
        }
        return new PlanExecutorVO(entity.getInstanceId(), entity.isAlive(), entity.getActivePlan() == null ? null : entity.getActivePlan() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getActivePlan()), entity.getCurrentPlanStage(), entity.getActualIssueTime(), entity.getActualEffectiveTime());
    }

    public static DiTieNeiLaoYingJiTuiYanXiTongVO toDiTieNeiLaoYingJiTuiYanXiTongVO(
            DiTieNeiLaoYingJiTuiYanXiTongEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DiTieNeiLaoYingJiTuiYanXiTongVO(entity.getInstanceId(), entity.isAlive(), entity.getJinshuiRainfall() == null ? null : entity.getJinshuiRainfall() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshuiRainfall()), entity.getJinshui() == null ? null : entity.getJinshui() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshui()), entity.getJinshui2() == null ? null : entity.getJinshui2() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshui2()), entity.getJinshuiYueJiGongYuanZhan() == null ? null : entity.getJinshuiYueJiGongYuanZhan() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshuiYueJiGongYuanZhan()), entity.getHaitansi() == null ? null : entity.getHaitansi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getHaitansi()), entity.getInletFlowSection() == null ? null : entity.getInletFlowSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getInletFlowSection()), entity.getShakouluZhanYuShaYueSection() == null ? null : entity.getShakouluZhanYuShaYueSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShakouluZhanYuShaYueSection()), entity.getYueJiGongYuanZhanYuShaYueSection() == null ? null : entity.getYueJiGongYuanZhanYuShaYueSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getYueJiGongYuanZhanYuShaYueSection()), entity.getShiJianBoBao() == null ? null : entity.getShiJianBoBao() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShiJianBoBao()), entity.getLineWithTrain() == null ? null : entity.getLineWithTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getLineWithTrain()));
    }

    public static YiDongShuiBengVO toYiDongShuiBengVO(YiDongShuiBengEntity entity) {
        if (entity == null) {
            return null;
        }
        return new YiDongShuiBengVO(entity.getInstanceId(), entity.isAlive(), entity.getRunningState(), entity.getSuspensionState(), entity.getName(), entity.getDetermineDrain());
    }

    public static TrainVO toTrainVO(TrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new TrainVO(entity.getInstanceId(), entity.isAlive(), entity.getCurrentSpeed(), entity.getForcedStopTime(), entity.getInitialPosition() == null ? null : entity.getInitialPosition() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getInitialPosition()), entity.getName(), entity.getTrainState(), entity.getDirection(), entity.getCurrentPosition() == null ? null : entity.getCurrentPosition() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCurrentPosition()), entity.getTravelSpeed(), entity.getCurrentLine() == null ? null : entity.getCurrentLine() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCurrentLine()), entity.isArriveTerminalStation());
    }

    public static GeoPointVO toGeoPointVO(GeoPointEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoPointVO(entity.getInstanceId(), entity.isAlive(), entity.getLongitude(), entity.getLatitude(), entity.getHeight());
    }

    public static MetroSectionVO toMetroSectionVO(MetroSectionEntity entity) {
        if (entity == null) {
            return null;
        }
        return new MetroSectionVO(entity.getInstanceId(), entity.isAlive(), entity.getLength(), entity.getEquivalentStorageWidth(), entity.getDangerDepth(), entity.getForcedStopDepth(), entity.getWaterVolume(), entity.getRepresentativeDepth(), entity.isReleaseAllowed(), entity.getName(), entity.getPosition() == null ? null : entity.getPosition() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getPosition()), entity.getRepresentativeFloorElevation(), entity.getWaterloggingState(), entity.getSectionShuiBengState(), entity.getRatedDrainCapacity());
    }

    public static StationVO toStationVO(StationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StationVO(entity.getInstanceId(), entity.isAlive(), entity.getStationWaterVolume(), entity.getFailureThreshold(), entity.getFailureDuration(), entity.getFloodWallTopElevation(), entity.getName(), entity.getRatedDrainCapacity(), entity.getStationFloorElevation(), entity.getEquivalentStorageArea(), entity.getStationWaterDepth(), entity.getEvacuationCapacity(), entity.getPosition() == null ? null : entity.getPosition() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getPosition()), entity.getWaterloggingState(), entity.getFloodWallState(), entity.getIntactFlowWidth(), entity.getFailedFlowWidth(), entity.getInletFloorElevation(), entity.getInletFlowCoeff(), entity.getOverlimitDuration(), entity.getStationShuiBengState());
    }

    public static FileInfoVO toFileInfoVO(FileInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getCreateTime(), entity.getName(), entity.getHashValue(), entity.getSize(), entity.getType(), entity.getModifyTime());
    }

    public static ShiJianQiangVO toShiJianQiangVO(ShiJianQiangEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShiJianQiangVO(entity.getInstanceId(), entity.isAlive(), entity.getShiJianList() == null ? null : entity.getShiJianList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getShiJianQiangInfo());
    }

    public static DisposalPlanVO toDisposalPlanVO(DisposalPlanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DisposalPlanVO(entity.getInstanceId(), entity.isAlive(), entity.getPlanCode(), entity.getPlanName(), entity.getAssociatedTrain() == null ? null : entity.getAssociatedTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getAssociatedTrain()), entity.getTrainPassTime(), entity.getSuspensionIssueTime(), entity.getReleaseStopTime());
    }

    public static ThreeStationTwoSectionVO toThreeStationTwoSectionVO(
            ThreeStationTwoSectionEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ThreeStationTwoSectionVO(entity.getInstanceId(), entity.isAlive(), entity.getJinshuiRainfall() == null ? null : entity.getJinshuiRainfall() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshuiRainfall()), entity.getJinshui() == null ? null : entity.getJinshui() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshui()), entity.getHaitansi() == null ? null : entity.getHaitansi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getHaitansi()), entity.getJinshui2() == null ? null : entity.getJinshui2() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshui2()), entity.getJinshuiYueJiGongYuanZhan() == null ? null : entity.getJinshuiYueJiGongYuanZhan() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getJinshuiYueJiGongYuanZhan()), entity.getInletFlowSection() == null ? null : entity.getInletFlowSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getInletFlowSection()), entity.getShakouluZhanYuShaYueSection() == null ? null : entity.getShakouluZhanYuShaYueSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShakouluZhanYuShaYueSection()), entity.getYueJiGongYuanZhanYuShaYueSection() == null ? null : entity.getYueJiGongYuanZhanYuShaYueSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getYueJiGongYuanZhanYuShaYueSection()), entity.getLineWithTrain() == null ? null : entity.getLineWithTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getLineWithTrain()), entity.getShuiBengDiaoYunAnPai() == null ? null : entity.getShuiBengDiaoYunAnPai() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShuiBengDiaoYunAnPai()), entity.getShiJianBoBao() == null ? null : entity.getShiJianBoBao() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getShiJianBoBao()));
    }

    public static ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanVO toZhengzhouDiTieRainstormNeiLaoYingJiTuiYanVO(
            ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanVO(entity.getInstanceId(), entity.isAlive(), entity.getZhengzhouDiTie5LineThreeStationTwoSection() == null ? null : entity.getZhengzhouDiTie5LineThreeStationTwoSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getZhengzhouDiTie5LineThreeStationTwoSection()));
    }

    public static LineWithTrainVO toLineWithTrainVO(LineWithTrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LineWithTrainVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroLine() == null ? null : entity.getMetroLine() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroLine()), entity.getTrain() == null ? null : entity.getTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTrain()), entity.getCurrentParkedRelation() == null ? null : entity.getCurrentParkedRelation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCurrentParkedRelation()), entity.getCurrentLineMileage(), entity.getCurrentRunningRelation() == null ? null : entity.getCurrentRunningRelation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCurrentRunningRelation()), entity.isArriveTerminalStation());
    }

    public static SectionWithTrainVO toSectionWithTrainVO(SectionWithTrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SectionWithTrainVO(entity.getInstanceId(), entity.isAlive(), entity.getSection() == null ? null : entity.getSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getSection()), entity.getStation() == null ? null : entity.getStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getStation()), entity.getSectionXiangDuiStationDePosition(), entity.getStationXiangDuiSectionDePosition(), entity.getStepFlowVolume(), entity.getJunctionFloorElevation(), entity.getEffectiveFlowWidth(), entity.getCurrentFlowRate(), entity.getFlowCoeff());
    }

    public static SectionWithTrain2VO toSectionWithTrain2VO(SectionWithTrain2Entity entity) {
        if (entity == null) {
            return null;
        }
        return new SectionWithTrain2VO(entity.getInstanceId(), entity.isAlive(), entity.getMetroSection() == null ? null : entity.getMetroSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroSection()), entity.getTrain() == null ? null : entity.getTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTrain()), entity.getDepartureStation() == null ? null : entity.getDepartureStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getDepartureStation()), entity.getTargetStation() == null ? null : entity.getTargetStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTargetStation()), entity.getTravelledDistance(), entity.isArrivedTargetStation());
    }

    public static RainfallAffectedAreaVO toRainfallAffectedAreaVO(
            RainfallAffectedAreaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new RainfallAffectedAreaVO(entity.getInstanceId(), entity.isAlive(), entity.getRainfall() == null ? null : entity.getRainfall() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getRainfall()), entity.getArea() == null ? null : entity.getArea() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getArea()), entity.getRainfallSeries(), entity.getCumulativeRainfall(), entity.getCurrentRainIntensity(), entity.getCurrentCatchmentFlow(), entity.getStepCatchmentVolume());
    }

    public static AreaWithStationVO toAreaWithStationVO(AreaWithStationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AreaWithStationVO(entity.getInstanceId(), entity.isAlive(), entity.getArea() == null ? null : entity.getArea() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getArea()), entity.getStation() == null ? null : entity.getStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getStation()), entity.getStepFlowVolume(), entity.getCurrentFlowRate());
    }

    public static StationYuYiDongShuiBengVO toStationYuYiDongShuiBengVO(
            StationYuYiDongShuiBengEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StationYuYiDongShuiBengVO(entity.getInstanceId(), entity.isAlive(), entity.getStation() == null ? null : entity.getStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getStation()), entity.getYiDongShuiBeng() == null ? null : entity.getYiDongShuiBeng() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getYiDongShuiBeng()));
    }

    public static LineWithStationVO toLineWithStationVO(LineWithStationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LineWithStationVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroLine() == null ? null : entity.getMetroLine() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroLine()), entity.getStation() == null ? null : entity.getStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getStation()), entity.getLineMileage(), entity.getStationLevel(), entity.getZhanDianJiaoSe());
    }

    public static StationWithParkedTrainVO toStationWithParkedTrainVO(
            StationWithParkedTrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StationWithParkedTrainVO(entity.getInstanceId(), entity.isAlive(), entity.getStation() == null ? null : entity.getStation() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getStation()), entity.getTrain() == null ? null : entity.getTrain() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getTrain()), entity.isDepartureAllowed(), entity.getPrescribedStopDuration(), entity.getActualArrivalTime(), entity.getActualDepartureTime());
    }

    public static SectionYuYiDongShuiBengVO toSectionYuYiDongShuiBengVO(
            SectionYuYiDongShuiBengEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SectionYuYiDongShuiBengVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroSection() == null ? null : entity.getMetroSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroSection()), entity.getYiDongShuiBeng() == null ? null : entity.getYiDongShuiBeng() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getYiDongShuiBeng()));
    }

    public static LineWithSectionVO toLineWithSectionVO(LineWithSectionEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LineWithSectionVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroLine() == null ? null : entity.getMetroLine() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroLine()), entity.getMetroSection() == null ? null : entity.getMetroSection() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getMetroSection()), entity.getSectionStartMileage(), entity.getSectionEndMileage());
    }
}
