package com.groma.models.computeqiaigoujianmoxing.config;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.models.computeqiaigoujianmoxing.engine.runtime.ComputeQiAiGouJianMoXingModuleRuntime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 模型「计算器AI构建模型」装配：登记运行时入口单例（Bean 名由宿主的全限定名生成器隔离，多模型零冲突）
 */
@Configuration
public class ComputeQiAiGouJianMoXingModuleConfiguration {
    @Bean
    public GromaModuleRuntime computeQiAiGouJianMoXingModuleRuntime() {
        return new ComputeQiAiGouJianMoXingModuleRuntime();
    }
}
