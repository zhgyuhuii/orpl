package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ShiJianQiangZhuanHuanJsonOutBO;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import java.lang.String;
import java.util.List;

/**
 * 事件墙 业务过程服务接口
 */
public interface IShiJianQiangService {
    /**
     * 过程「转换JSON」
     */
    ShiJianQiangZhuanHuanJsonOutBO zhuanHuanJson(GromaWorldContext ctx, ShiJianQiangEntity self,
            List<ShiJianEntity> shiJianList, String text);
}
