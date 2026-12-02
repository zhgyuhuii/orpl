package com.groma.models.smartplanningapplication.config;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.models.smartplanningapplication.engine.runtime.SmartPlanningApplicationModuleRuntime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 模型「智能筹划应用」装配：登记运行时入口单例（Bean 名由宿主的全限定名生成器隔离，多模型零冲突）
 */
@Configuration
public class SmartPlanningApplicationModuleConfiguration {
    @Bean
    public GromaModuleRuntime smartPlanningApplicationModuleRuntime() {
        return new SmartPlanningApplicationModuleRuntime();
    }
}
