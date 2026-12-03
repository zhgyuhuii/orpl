package com.groma.models.duojichengmoxing.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.duojichengmoxing.model.entity.DefaultSceneEntity;
import com.groma.models.duojichengmoxing.model.entity.FileInfoEntity;
import com.groma.models.duojichengmoxing.model.entity.FileServiceEntity;
import com.groma.models.duojichengmoxing.model.entity.FileTypeEntity;
import com.groma.models.duojichengmoxing.model.entity.FuLei1Entity;
import com.groma.models.duojichengmoxing.model.entity.FuLei2Entity;
import com.groma.models.duojichengmoxing.model.entity.FuLei3Entity;
import com.groma.models.duojichengmoxing.model.entity.GeoPointEntity;
import com.groma.models.duojichengmoxing.model.entity.GeoRegionEntity;
import com.groma.models.duojichengmoxing.model.entity.GeoRouteEntity;
import com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity;
import com.groma.models.duojichengmoxing.model.vo.DefaultSceneVO;
import com.groma.models.duojichengmoxing.model.vo.FileInfoVO;
import com.groma.models.duojichengmoxing.model.vo.FileServiceVO;
import com.groma.models.duojichengmoxing.model.vo.FileTypeVO;
import com.groma.models.duojichengmoxing.model.vo.FuLei1VO;
import com.groma.models.duojichengmoxing.model.vo.FuLei2VO;
import com.groma.models.duojichengmoxing.model.vo.FuLei3VO;
import com.groma.models.duojichengmoxing.model.vo.GeoPointVO;
import com.groma.models.duojichengmoxing.model.vo.GeoRegionVO;
import com.groma.models.duojichengmoxing.model.vo.GeoRouteVO;
import com.groma.models.duojichengmoxing.model.vo.ZiLeiVO;

/**
 * 零反射 Entity -> VO 转换器
 */
public final class ModelConvertUtil {
    private ModelConvertUtil() {
    }

    public static GeoRouteVO toGeoRouteVO(GeoRouteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoRouteVO(entity.getInstanceId(), entity.isAlive(), entity.getCoordinateGroup() == null ? null : entity.getCoordinateGroup().stream().map(item -> item instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(item)).toList());
    }

    public static FileTypeVO toFileTypeVO(FileTypeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileTypeVO(entity.getInstanceId(), entity.isAlive(), entity.getPath(), entity.getName(), entity.getType(), entity.getSize(), entity.getCreateTime(), entity.getModifyTime(), entity.getHashValue());
    }

    public static FuLei1VO toFuLei1VO(FuLei1Entity entity) {
        if (entity == null) {
            return null;
        }
        return new FuLei1VO(entity.getInstanceId(), entity.isAlive(), entity.getMember());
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

    public static ZiLeiVO toZiLeiVO(ZiLeiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ZiLeiVO(entity.getInstanceId(), entity.isAlive(), entity.getMember(), entity.getMember(), entity.getFuLei3Member());
    }

    public static GeoPointVO toGeoPointVO(GeoPointEntity entity) {
        if (entity == null) {
            return null;
        }
        return new GeoPointVO(entity.getInstanceId(), entity.isAlive(), entity.getLongitude(), entity.getLatitude(), entity.getHeight());
    }

    public static FileInfoVO toFileInfoVO(FileInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getSize(), entity.getType(), entity.getCreateTime(), entity.getName(), entity.getModifyTime(), entity.getHashValue());
    }

    public static FuLei2VO toFuLei2VO(FuLei2Entity entity) {
        if (entity == null) {
            return null;
        }
        return new FuLei2VO(entity.getInstanceId(), entity.isAlive(), entity.getMember());
    }

    public static FuLei3VO toFuLei3VO(FuLei3Entity entity) {
        if (entity == null) {
            return null;
        }
        return new FuLei3VO(entity.getInstanceId(), entity.isAlive(), entity.getFuLei3Member());
    }

    public static DefaultSceneVO toDefaultSceneVO(DefaultSceneEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DefaultSceneVO(entity.getInstanceId(), entity.isAlive(), entity.getZiLei1() == null ? null : entity.getZiLei1() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getZiLei1()), entity.getText1());
    }
}
