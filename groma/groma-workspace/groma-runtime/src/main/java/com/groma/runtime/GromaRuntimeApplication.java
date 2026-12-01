package com.groma.runtime;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;

/**
 * Groma 纯运行宿主（收割 1030-4，缺陷一收口）：零 groma-studio 依赖，一个服务运行多个模型。
 * <p>
 * 严格对齐 NP-HOST-001（注解声明 + SpringApplicationBuilder 双重绑定
 * FullyQualifiedAnnotationBeanNameGenerator，确保 main() 启动与 @SpringBootTest 行为一致；
 * 多模型同名 Controller Bean 经全限定名隔离，杜绝 {@code Scene1SceneController} 同名冲突）。
 * 模型包不参与组件扫描，由注册中心统一发现并经插件注册器绑定各自运行时，避免多模型 Bean 注入歧义。
 * </p>
 */
@SpringBootApplication(
        scanBasePackages = {
                "com.groma.runtime",
                "com.groma.base"
        },
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class
)
@EnableConfigurationProperties(RuntimeProperties.class)
public class GromaRuntimeApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(GromaRuntimeApplication.class)
                .beanNameGenerator(FullyQualifiedAnnotationBeanNameGenerator.INSTANCE)
                .run(args);
    }
}
