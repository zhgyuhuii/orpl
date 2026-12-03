package com.groma.models.duojichengmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity;
import java.lang.String;

/**
 * 子类 业务过程服务接口
 */
public interface IZiLeiService {
    /**
     * 过程「父类3过程」
     */
    boolean fuLei3Procedure(GromaWorldContext ctx, ZiLeiEntity self, String text1);

    /**
     * 过程「过程」
     */
    boolean procedure(GromaWorldContext ctx, ZiLeiEntity self);
}
