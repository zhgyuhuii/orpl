package com.groma.runtime;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 纯运行宿主配置（1030-4 收割）。
 */
@ConfigurationProperties(prefix = "groma.runtime")
public class RuntimeProperties {

    /**
     * 外部模型插件薄 JAR 扫描目录（默认 ./dist/plugins）。
     */
    private String pluginsDir = "./dist/plugins";

    /**
     * 服务启动完成后是否自动扫描 pluginsDir 并挂载模型 JAR。
     */
    private boolean autoScanOnStartup = true;

    public String getPluginsDir() {
        return pluginsDir;
    }

    public void setPluginsDir(String pluginsDir) {
        this.pluginsDir = pluginsDir;
    }

    public boolean isAutoScanOnStartup() {
        return autoScanOnStartup;
    }

    public void setAutoScanOnStartup(boolean autoScanOnStartup) {
        this.autoScanOnStartup = autoScanOnStartup;
    }
}
