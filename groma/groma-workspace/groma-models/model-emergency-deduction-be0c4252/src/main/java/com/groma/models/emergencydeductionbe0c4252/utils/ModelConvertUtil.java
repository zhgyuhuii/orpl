package com.groma.models.emergencydeductionbe0c4252.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaYuStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DisposalPlanEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileInfoEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileServiceEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileTypeEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoRegionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoRouteEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.PlanExecutorEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.PlanGeneratorEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallYuAreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.Scene1Entity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.vo.AreaVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.AreaYuStationVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.DaYinVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.DisposalPlanVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.FileInfoVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.FileServiceVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.FileTypeVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.GeoPointVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.GeoRegionVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.GeoRouteVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.LineWithSectionVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.LineWithStationVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.LineWithTrainVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.MetroLineVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.MetroSectionVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.PlanExecutorVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.PlanGeneratorVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.RainfallVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.RainfallYuAreaVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.Scene1VO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.SectionYuStationVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.SectionYuTrainVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.SectionYuYiDongShuiBengVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.ShiJianQiangVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.ShiJianVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.ShuiBengDiaoYunAnPaiVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.StationVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.StationYuTrainVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.StationYuYiDongShuiBengVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.TrainVO;
import com.groma.models.emergencydeductionbe0c4252.model.vo.YiDongShuiBengVO;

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
        return new ShuiBengDiaoYunAnPaiVO(entity.getInstanceId(), entity.isAlive(), entity.getDiaoYunShuiBeng() == null ? null : entity.getDiaoYunShuiBeng().getInstanceId(), entity.getTargetSection() == null ? null : entity.getTargetSection().getInstanceId(), entity.getTargetStation() == null ? null : entity.getTargetStation().getInstanceId(), entity.getShuiBengBuShuStationRelation() == null ? null : entity.getShuiBengBuShuStationRelation().getInstanceId(), entity.getShuiBengBuShuSectionRelation() == null ? null : entity.getShuiBengBuShuSectionRelation().getInstanceId(), entity.getStationIdentifier(), entity.getSectionIdentifier());
    }

    public static DaYinVO toDaYinVO(DaYinEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DaYinVO(entity.getInstanceId(), entity.isAlive(), entity.getDaYinContent());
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
        return new AreaVO(entity.getInstanceId(), entity.isAlive(), entity.getCatchmentArea(), entity.getRunoffCoeff(), entity.getEquivalentStorageArea(), entity.getGroundElevation(), entity.getSurfaceDrainCapacity(), entity.getWaterVolume(), entity.getWaterDepth(), entity.getName(), entity.getPosition() == null ? null : entity.getPosition().getInstanceId(), entity.getWaterloggingState());
    }

    public static ShiJianVO toShiJianVO(ShiJianEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ShiJianVO(entity.getInstanceId(), entity.isAlive(), entity.getTime(), entity.getShiJianContent(), entity.getShiJianJiBie() == null ? null : ((BaseSimEntity) entity.getShiJianJiBie()).getInstanceId(), entity.getShiJianTuPian(), entity.getShiJianLianJie());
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
        return new PlanGeneratorVO(entity.getInstanceId(), entity.isAlive(), entity.getCandidatePlanList() == null ? null : entity.getCandidatePlanList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getRainfall() == null ? null : entity.getRainfall().getInstanceId(), entity.getSurfaceWaterloggingArea() == null ? null : entity.getSurfaceWaterloggingArea().getInstanceId(), entity.getFloodWall() == null ? null : entity.getFloodWall().getInstanceId(), entity.getMetroSection() == null ? null : entity.getMetroSection().getInstanceId(), entity.getTrain() == null ? null : entity.getTrain().getInstanceId());
    }

    public static PlanExecutorVO toPlanExecutorVO(PlanExecutorEntity entity) {
        if (entity == null) {
            return null;
        }
        return new PlanExecutorVO(entity.getInstanceId(), entity.isAlive(), entity.getActivePlan() == null ? null : entity.getActivePlan().getInstanceId(), entity.getCurrentPlanStage(), entity.getActualIssueTime(), entity.getActualEffectiveTime());
    }

    public static YiDongShuiBengVO toYiDongShuiBengVO(YiDongShuiBengEntity entity) {
        if (entity == null) {
            return null;
        }
        return new YiDongShuiBengVO(entity.getInstanceId(), entity.isAlive(), entity.getRunningState(), entity.getDiaoYunState(), entity.getName(), entity.getEDingDrainCapacity());
    }

    public static TrainVO toTrainVO(TrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new TrainVO(entity.getInstanceId(), entity.isAlive(), entity.getCurrentSpeed(), entity.getForcedStopTime(), entity.getInitialPosition() == null ? null : entity.getInitialPosition().getInstanceId(), entity.getName(), entity.getTrainState(), entity.getDirection(), entity.getCurrentPosition() == null ? null : entity.getCurrentPosition().getInstanceId(), entity.getTravelSpeed(), entity.getCurrentLine() == null ? null : entity.getCurrentLine().getInstanceId(), entity.isArriveTerminalStation());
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
        return new MetroSectionVO(entity.getInstanceId(), entity.isAlive(), entity.getLength(), entity.getEquivalentStorageWidth(), entity.getDangerDepth(), entity.getForcedStopDepth(), entity.getWaterVolume(), entity.getRepresentativeDepth(), entity.isReleaseAllowed(), entity.getName(), entity.getPosition() == null ? null : entity.getPosition().getInstanceId(), entity.getRepresentativeFloorElevation(), entity.getWaterloggingState(), entity.getSectionShuiBengState(), entity.getRatedDrainCapacity());
    }

    public static StationVO toStationVO(StationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StationVO(entity.getInstanceId(), entity.isAlive(), entity.getStationWaterVolume(), entity.getFailureThreshold(), entity.getFailureDuration(), entity.getFloodWallTopElevation(), entity.getName(), entity.getRatedDrainCapacity(), entity.getStationFloorElevation(), entity.getEquivalentStorageArea(), entity.getStationWaterDepth(), entity.getEvacuationCapacity(), entity.getPosition() == null ? null : entity.getPosition().getInstanceId(), entity.getWaterloggingState(), entity.getFloodWallState(), entity.getIntactFlowWidth(), entity.getFailedFlowWidth(), entity.getInletFloorElevation(), entity.getInletFlowCoeff(), entity.getOverlimitDuration(), entity.getStationShuiBengState());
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
        return new DisposalPlanVO(entity.getInstanceId(), entity.isAlive(), entity.getPlanCode(), entity.getPlanName(), entity.getAssociatedTrain() == null ? null : entity.getAssociatedTrain().getInstanceId(), entity.getTrainPassTime(), entity.getSuspensionIssueTime(), entity.getReleaseStopTime());
    }

    public static ThreeStationTwoSectionWaterloggingYuTrainRunningVO toThreeStationTwoSectionWaterloggingYuTrainRunningVO(
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ThreeStationTwoSectionWaterloggingYuTrainRunningVO(entity.getInstanceId(), entity.isAlive(), entity.getJinshuiRainfall() == null ? null : entity.getJinshuiRainfall().getInstanceId(), entity.getJinshuiHaitansiZhan() == null ? null : entity.getJinshuiHaitansiZhan().getInstanceId(), entity.getHaitansiZhanYuHaiShaSection() == null ? null : entity.getHaitansiZhanYuHaiShaSection().getInstanceId(), entity.getJinshuiShakouluZhan() == null ? null : entity.getJinshuiShakouluZhan().getInstanceId(), entity.getJinshuiYueJiGongYuanZhan() == null ? null : entity.getJinshuiYueJiGongYuanZhan().getInstanceId(), entity.getShakouluZhanYuHaiShaSection() == null ? null : entity.getShakouluZhanYuHaiShaSection().getInstanceId(), entity.getShakouluZhanYuShaYueSection() == null ? null : entity.getShakouluZhanYuShaYueSection().getInstanceId(), entity.getYueJiGongYuanZhanYuShaYueSection() == null ? null : entity.getYueJiGongYuanZhanYuShaYueSection().getInstanceId(), entity.getLineWithTrain() == null ? null : entity.getLineWithTrain().getInstanceId(), entity.getShuiBengDiaoYunAnPai() == null ? null : entity.getShuiBengDiaoYunAnPai().getInstanceId(), entity.getShiJianBoBao() == null ? null : entity.getShiJianBoBao().getInstanceId());
    }

    public static Scene1VO toScene1VO(Scene1Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Scene1VO(entity.getInstanceId(), entity.isAlive());
    }

    public static LineWithTrainVO toLineWithTrainVO(LineWithTrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LineWithTrainVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroLine() == null ? null : entity.getMetroLine().getInstanceId(), entity.getTrain() == null ? null : entity.getTrain().getInstanceId(), entity.getCurrentParkedRelation() == null ? null : entity.getCurrentParkedRelation().getInstanceId(), entity.getCurrentLineMileage(), entity.getCurrentRunningRelation() == null ? null : entity.getCurrentRunningRelation().getInstanceId(), entity.isArriveTerminalStation());
    }

    public static SectionYuStationVO toSectionYuStationVO(SectionYuStationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SectionYuStationVO(entity.getInstanceId(), entity.isAlive(), entity.getSection() == null ? null : entity.getSection().getInstanceId(), entity.getStation() == null ? null : entity.getStation().getInstanceId(), entity.getSectionXiangDuiStationDePosition(), entity.getStationXiangDuiSectionDePosition(), entity.getStepFlowVolume(), entity.getJunctionFloorElevation(), entity.getEffectiveFlowWidth(), entity.getCurrentFlowRate(), entity.getFlowCoeff());
    }

    public static SectionYuTrainVO toSectionYuTrainVO(SectionYuTrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SectionYuTrainVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroSection() == null ? null : entity.getMetroSection().getInstanceId(), entity.getTrain() == null ? null : entity.getTrain().getInstanceId(), entity.getDepartureStation() == null ? null : entity.getDepartureStation().getInstanceId(), entity.getTargetStation() == null ? null : entity.getTargetStation().getInstanceId(), entity.getTravelledDistance(), entity.isArrivedTargetStation());
    }

    public static RainfallYuAreaVO toRainfallYuAreaVO(RainfallYuAreaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new RainfallYuAreaVO(entity.getInstanceId(), entity.isAlive(), entity.getRainfall() == null ? null : entity.getRainfall().getInstanceId(), entity.getArea() == null ? null : entity.getArea().getInstanceId(), entity.getRainfallSeries(), entity.getCumulativeRainfall(), entity.getCurrentRainIntensity(), entity.getCurrentCatchmentFlow(), entity.getStepCatchmentVolume());
    }

    public static AreaYuStationVO toAreaYuStationVO(AreaYuStationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AreaYuStationVO(entity.getInstanceId(), entity.isAlive(), entity.getArea() == null ? null : entity.getArea().getInstanceId(), entity.getStation() == null ? null : entity.getStation().getInstanceId(), entity.getStepFlowVolume(), entity.getCurrentFlowRate());
    }

    public static StationYuYiDongShuiBengVO toStationYuYiDongShuiBengVO(
            StationYuYiDongShuiBengEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StationYuYiDongShuiBengVO(entity.getInstanceId(), entity.isAlive(), entity.getStation() == null ? null : entity.getStation().getInstanceId(), entity.getYiDongShuiBeng() == null ? null : entity.getYiDongShuiBeng().getInstanceId());
    }

    public static LineWithStationVO toLineWithStationVO(LineWithStationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LineWithStationVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroLine() == null ? null : entity.getMetroLine().getInstanceId(), entity.getStation() == null ? null : entity.getStation().getInstanceId(), entity.getLineMileage(), entity.getZhanDianIndex(), entity.getZhanDianJiaoSe());
    }

    public static StationYuTrainVO toStationYuTrainVO(StationYuTrainEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StationYuTrainVO(entity.getInstanceId(), entity.isAlive(), entity.getStation() == null ? null : entity.getStation().getInstanceId(), entity.getTrain() == null ? null : entity.getTrain().getInstanceId(), entity.isDepartureAllowed(), entity.getPrescribedStopDuration(), entity.getActualArrivalTime(), entity.getActualDepartureTime());
    }

    public static SectionYuYiDongShuiBengVO toSectionYuYiDongShuiBengVO(
            SectionYuYiDongShuiBengEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SectionYuYiDongShuiBengVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroSection() == null ? null : entity.getMetroSection().getInstanceId(), entity.getYiDongShuiBeng() == null ? null : entity.getYiDongShuiBeng().getInstanceId());
    }

    public static LineWithSectionVO toLineWithSectionVO(LineWithSectionEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LineWithSectionVO(entity.getInstanceId(), entity.isAlive(), entity.getMetroLine() == null ? null : entity.getMetroLine().getInstanceId(), entity.getMetroSection() == null ? null : entity.getMetroSection().getInstanceId(), entity.getSectionStartMileage(), entity.getSectionEndMileage());
    }
}
