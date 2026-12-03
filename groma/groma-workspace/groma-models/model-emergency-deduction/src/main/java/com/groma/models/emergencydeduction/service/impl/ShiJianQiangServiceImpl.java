package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ShiJianQiangZhuanHuanJsonOutBO;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.service.IShiJianQiangService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 事件墙 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class ShiJianQiangServiceImpl implements IShiJianQiangService {
    @Override
    public ShiJianQiangZhuanHuanJsonOutBO zhuanHuanJson(GromaWorldContext ctx,
            ShiJianQiangEntity self, List<ShiJianEntity> shiJianList, String text) {
        // @GromaUserCode-START ["WgK8PvOdlWTIEGBJmhY"]
        // 过程「转换JSON」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["WgK8PvOdlWTIEGBJmhY"]

        // --- 编译转译自画布过程代码 (原始行数: 1) ---
        text = String.valueOf(com.groma.base.engine.BuiltinTools.itemsToNJson(self.getShiJianList()));
        return new ShiJianQiangZhuanHuanJsonOutBO(true, text);
    }
}
