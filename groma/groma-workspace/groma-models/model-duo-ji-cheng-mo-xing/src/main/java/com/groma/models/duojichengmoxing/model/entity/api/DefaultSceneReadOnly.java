package com.groma.models.duojichengmoxing.model.entity.api;

import com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取默认场景，编译期禁止误调写 Setter
 */
public interface DefaultSceneReadOnly {
    String getInstanceId();

    /**
     * 子类1
     */
    ZiLeiEntity getZiLei1();

    /**
     * 文本1
     */
    String getText1();
}
