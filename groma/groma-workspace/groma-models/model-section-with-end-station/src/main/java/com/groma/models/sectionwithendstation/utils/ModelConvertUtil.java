package com.groma.models.sectionwithendstation.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.sectionwithendstation.model.entity.DefaultSceneEntity;
import com.groma.models.sectionwithendstation.model.entity.FileInfoEntity;
import com.groma.models.sectionwithendstation.model.entity.FileServiceEntity;
import com.groma.models.sectionwithendstation.model.entity.FileTypeEntity;
import com.groma.models.sectionwithendstation.model.entity.GeoPointEntity;
import com.groma.models.sectionwithendstation.model.entity.GeoRegionEntity;
import com.groma.models.sectionwithendstation.model.entity.GeoRouteEntity;
import com.groma.models.sectionwithendstation.model.vo.DefaultSceneVO;
import com.groma.models.sectionwithendstation.model.vo.FileInfoVO;
import com.groma.models.sectionwithendstation.model.vo.FileServiceVO;
import com.groma.models.sectionwithendstation.model.vo.FileTypeVO;
import com.groma.models.sectionwithendstation.model.vo.GeoPointVO;
import com.groma.models.sectionwithendstation.model.vo.GeoRegionVO;
import com.groma.models.sectionwithendstation.model.vo.GeoRouteVO;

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
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getSize(), entity.getModifyTime(), entity.getType(), entity.getHashValue(), entity.getCreateTime(), entity.getName());
    }

    public static DefaultSceneVO toDefaultSceneVO(DefaultSceneEntity entity) {
        if (entity == null) {
            return null;
        }
        return new DefaultSceneVO(entity.getInstanceId(), entity.isAlive(), entity.getText1());
    }
}
