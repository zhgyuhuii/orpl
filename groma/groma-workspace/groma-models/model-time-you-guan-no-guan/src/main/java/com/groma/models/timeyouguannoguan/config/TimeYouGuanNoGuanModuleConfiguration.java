package com.groma.models.timeyouguannoguan.config;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.models.timeyouguannoguan.engine.runtime.TimeYouGuanNoGuanModuleRuntime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 模型「时间有关无关」装配：登记运行时入口单例（Bean 名由宿主的全限定名生成器隔离，多模型零冲突）
 */
@Configuration
public class TimeYouGuanNoGuanModuleConfiguration {
    @Bean
    public GromaModuleRuntime timeYouGuanNoGuanModuleRuntime() {
        return new TimeYouGuanNoGuanModuleRuntime();
    }
}
