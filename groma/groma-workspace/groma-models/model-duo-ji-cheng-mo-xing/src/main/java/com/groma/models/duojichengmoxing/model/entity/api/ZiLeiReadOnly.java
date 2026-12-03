package com.groma.models.duojichengmoxing.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取子类，编译期禁止误调写 Setter
 */
public interface ZiLeiReadOnly extends FuLei1ReadOnly {
    /**
     * 成员
     */
    String getMember();

    /**
     * 父类3成员
     */
    long getFuLei3Member();
}
