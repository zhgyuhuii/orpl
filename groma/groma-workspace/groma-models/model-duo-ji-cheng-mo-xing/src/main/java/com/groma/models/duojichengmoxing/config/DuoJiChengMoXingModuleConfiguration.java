package com.groma.models.duojichengmoxing.config;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.models.duojichengmoxing.engine.runtime.DuoJiChengMoXingModuleRuntime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 模型「多继承模型」装配：登记运行时入口单例（Bean 名由宿主的全限定名生成器隔离，多模型零冲突）
 */
@Configuration
public class DuoJiChengMoXingModuleConfiguration {
    @Bean
    public GromaModuleRuntime duoJiChengMoXingModuleRuntime() {
        return new DuoJiChengMoXingModuleRuntime();
    }
}
