package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity;
import java.lang.String;
import java.util.List;

/**
 * 事件墙 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IShiJianQiangService {
    /**
     * 事件墙（方圆过程原名：转换JSON）—— 瞬时算子：同步执行完毕
     */
    boolean zhuanHuanJson(GromaWorldContext ctx, ShiJianQiangEntity self,
            List<ShiJianEntity> shiJianList, String text);
}
