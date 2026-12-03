package com.groma.models.fanghuaxiangdingscene.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileInfoEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileServiceEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileTypeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.GeoPointEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.GeoRegionEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.GeoRouteEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.PlanEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.vo.FileInfoVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.FileServiceVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.FileTypeVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.GeoPointVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.GeoRegionVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.GeoRouteVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.PlanVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1VO;
import com.groma.models.fanghuaxiangdingscene.model.vo.SessionRecordManagerVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.SessionRecordVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.ZuoYeTaskVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.ZuoYeVO;

/**
 * 零反射 Entity -> VO 转换器
 */
public final class ModelConvertUtil {
    private ModelConvertUtil() {
    }

    public static ZuoYeVO toZuoYeVO(ZuoYeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZuoYeVO(entity.getInstanceId(), entity.isAlive(), entity.getZuoYeTask() == null ? null : entity.getZuoYeTask() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getZuoYeTask()), entity.getDecisionJudge(), entity.getPlan() == null ? null : entity.getPlan() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getPlan()), entity.getJueXinBaoGao(), entity.getPeopleCount(), entity.getPingYu(), entity.getCurrentStage());
    }

    public static GeoRouteVO toGeoRouteVO(GeoRouteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRouteVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static PlanVO toPlanVO(PlanEntity entity) {
        if (entity == null) {
            return null;
        }
        return new PlanVO(entity.getInstanceId(), entity.isAlive());
    }

    public static FileTypeVO toFileTypeVO(FileTypeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileTypeVO(entity.getInstanceId(), entity.isAlive(), entity.getPath(), entity.getName(), entity.getType(), entity.getSize(), entity.getCreateTime(), entity.getModifyTime(), entity.getHashValue());
    }

    public static SessionRecordManagerVO toSessionRecordManagerVO(
            SessionRecordManagerEntity entity) {
        if (entity == null) {
            return null;
        }
        return new SessionRecordManagerVO(entity.getInstanceId(), entity.isAlive(), entity.getSessionRecordList() == null ? null : entity.getSessionRecordList().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getHuiHuaShuJu());
    }

    public static GeoRegionVO toGeoRegionVO(GeoRegionEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRegionVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static FileServiceVO toFileServiceVO(FileServiceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileServiceVO(entity.getInstanceId(), entity.isAlive());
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

    public static ZuoYeTaskVO toZuoYeTaskVO(ZuoYeTaskEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZuoYeTaskVO(entity.getInstanceId(), entity.isAlive(), entity.getTiMian(), entity.getChuShiTaiShi(), entity.getZuoYeYaoQiu(), entity.getDaoDiao(), entity.getBaoGaoMoBan());
    }

    public static FileInfoVO toFileInfoVO(FileInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getSize(), entity.getType(), entity.getCreateTime(), entity.getName(), entity.getModifyTime(), entity.getHashValue());
    }

    public static Scene1VO toScene1VO(Scene1Entity entity) {
        if (entity == null) {
            return null;
        }
        return new Scene1VO(entity.getInstanceId(), entity.isAlive(), entity.getZuoYe() == null ? null : entity.getZuoYe() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getZuoYe()), entity.getXueShengBuChong(), entity.getAnalyzeProcedure(), entity.getAlreadyTiJiaoZuoYeSet() == null ? null : entity.getAlreadyTiJiaoZuoYeSet().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList(), entity.getThisTimePiGaiZuoYe() == null ? null : entity.getThisTimePiGaiZuoYe() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getThisTimePiGaiZuoYe()), entity.getXueShengBuChong2(), entity.getAnalyzeProcedure2(), entity.getXueShengBuChong3(), entity.getAnalyzeProcedure3());
    }
}
