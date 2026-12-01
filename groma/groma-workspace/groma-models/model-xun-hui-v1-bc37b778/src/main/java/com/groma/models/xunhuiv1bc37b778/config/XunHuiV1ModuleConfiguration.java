package com.groma.models.xunhuiv1bc37b778.config;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.models.xunhuiv1bc37b778.engine.runtime.XunHuiV1ModuleRuntime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 模型「讯汇V1」装配：登记运行时入口单例（Bean 名由宿主的全限定名生成器隔离，多模型零冲突）
 */
@Configuration
public class XunHuiV1ModuleConfiguration {
    @Bean
    public GromaModuleRuntime xunHuiV1ModuleRuntime() {
        return new XunHuiV1ModuleRuntime();
    }
}
