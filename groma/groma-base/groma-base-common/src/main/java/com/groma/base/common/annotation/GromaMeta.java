package com.groma.base.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 字节码级双语元数据保留注解（RetentionPolicy.RUNTIME，落实 NP-GEN-004）
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
public @interface GromaMeta {
    String id();
    String zhName();
    String kind() default "";
    String essence() default "";
    String unit() default "";
    String min() default "";
    String max() default "";
    String initState() default "";
    String relations() default "";
    // —— 1203-3 定稿规范新增（全景树接口绑定；向后兼容，默认空串） ——
    /** 画布图元稳定 id（防改名绑定键；前端持久化绑定一律存此 id） */
    String paramId() default "";
    /** 形参方向：IN（输入影响）/ OUT（输出影响）/ IN_OUT（双向影响，两侧同 paramId） */
    String direction() default "";
    /** 关联或目标实体的类型英文编码（INSTANCE_SELECTOR 控件按此过滤同类型实例） */
    String refTypeCode() default "";
}
