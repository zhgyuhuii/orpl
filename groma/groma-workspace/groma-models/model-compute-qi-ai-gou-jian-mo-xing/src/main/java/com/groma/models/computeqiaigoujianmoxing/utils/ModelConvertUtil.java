package com.groma.models.computeqiaigoujianmoxing.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ChengFaCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ChuFaCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeQiZongHeCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeRainfallEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.FileInfoEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.FileServiceEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.FileTypeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.GeoPointEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.GeoRegionEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.GeoRouteEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.JiaFaCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.JianFaCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ChengFaCeShiVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ChuFaCeShiVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeRainfallVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.FileInfoVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.FileServiceVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.FileTypeVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.GeoPointVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.GeoRegionVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.GeoRouteVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.JiaFaCeShiVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.JianFaCeShiVO;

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

    public static ComputeVO toComputeVO(ComputeEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ComputeVO(entity.getInstanceId(), entity.isAlive(), entity.getUpdateResult());
    }

    public static ComputeRainfallVO toComputeRainfallVO(ComputeRainfallEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ComputeRainfallVO(entity.getInstanceId(), entity.isAlive(), entity.getBianLiangB(), entity.getBianLiangA());
    }

    public static FileInfoVO toFileInfoVO(FileInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getSize(), entity.getType(), entity.getCreateTime(), entity.getName(), entity.getModifyTime(), entity.getHashValue());
    }

    public static ComputeQiZongHeCeShiVO toComputeQiZongHeCeShiVO(
            ComputeQiZongHeCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ComputeQiZongHeCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getComputeQiShiLi() == null ? null : entity.getComputeQiShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getComputeQiShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static JiaFaCeShiVO toJiaFaCeShiVO(JiaFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new JiaFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getComputeQiShiLi() == null ? null : entity.getComputeQiShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getComputeQiShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static JianFaCeShiVO toJianFaCeShiVO(JianFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new JianFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getComputeQiShiLi() == null ? null : entity.getComputeQiShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getComputeQiShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static ChengFaCeShiVO toChengFaCeShiVO(ChengFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ChengFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getComputeQiShiLi() == null ? null : entity.getComputeQiShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getComputeQiShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static ChuFaCeShiVO toChuFaCeShiVO(ChuFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ChuFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getComputeQiShiLi() == null ? null : entity.getComputeQiShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getComputeQiShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }
}
