package com.groma.models.calculatoraigoujianmoxing.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorZongHeCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.ChengFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.ChuFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileServiceEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileTypeEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoPointEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoRegionEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoRouteEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JiaFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JianFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.ChengFaCeShiVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.ChuFaCeShiVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.FileInfoVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.FileServiceVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.FileTypeVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.GeoPointVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.GeoRegionVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.GeoRouteVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.JiaFaCeShiVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.JianFaCeShiVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.YunSuanBianLiangVO;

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

    public static CalculatorVO toCalculatorVO(CalculatorEntity entity) {
        if (entity == null) {
            return null;
        }
        return new CalculatorVO(entity.getInstanceId(), entity.isAlive(), entity.getZuiNewResult());
    }

    public static YunSuanBianLiangVO toYunSuanBianLiangVO(YunSuanBianLiangEntity entity) {
        if (entity == null) {
            return null;
        }
        return new YunSuanBianLiangVO(entity.getInstanceId(), entity.isAlive(), entity.getBianLiangB(), entity.getBianLiangA());
    }

    public static FileInfoVO toFileInfoVO(FileInfoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new FileInfoVO(entity.getInstanceId(), entity.isAlive(), entity.getSize(), entity.getType(), entity.getCreateTime(), entity.getName(), entity.getModifyTime(), entity.getHashValue());
    }

    public static CalculatorZongHeCeShiVO toCalculatorZongHeCeShiVO(
            CalculatorZongHeCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new CalculatorZongHeCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getCalculatorShiLi() == null ? null : entity.getCalculatorShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCalculatorShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static JiaFaCeShiVO toJiaFaCeShiVO(JiaFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new JiaFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getCalculatorShiLi() == null ? null : entity.getCalculatorShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCalculatorShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static JianFaCeShiVO toJianFaCeShiVO(JianFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new JianFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getCalculatorShiLi() == null ? null : entity.getCalculatorShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCalculatorShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static ChengFaCeShiVO toChengFaCeShiVO(ChengFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ChengFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getCalculatorShiLi() == null ? null : entity.getCalculatorShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCalculatorShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }

    public static ChuFaCeShiVO toChuFaCeShiVO(ChuFaCeShiEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ChuFaCeShiVO(entity.getInstanceId(), entity.isAlive(), entity.getCalculatorShiLi() == null ? null : entity.getCalculatorShiLi() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCalculatorShiLi()), entity.getCeShiBianLiang() == null ? null : entity.getCeShiBianLiang() instanceof BaseSimEntity ref ? ref.getInstanceId() : String.valueOf(entity.getCeShiBianLiang()));
    }
}
