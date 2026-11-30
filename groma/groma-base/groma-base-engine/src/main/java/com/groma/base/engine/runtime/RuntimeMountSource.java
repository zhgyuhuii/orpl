package com.groma.base.engine.runtime;

import com.groma.base.engine.GromaModuleRuntime;

import java.util.List;
import java.util.Optional;

/**
 * 动态模型挂载源窄接口（收割 1030-4 轮次四）：
 * 解耦 {@code GromaModelRegistry} 与具体的编译器热替换（groma-studio/compiler-hotswap）或
 * 磁盘 JAR 挂载（groma-runtime）实现——registry 只认本接口，一套会话编排服务两种挂载来源。
 * 实现方需保证线程安全，并遵守"活跃会话租约归零后才能释放 ClassLoader"的退役语义。
 */
public interface RuntimeMountSource {

    /**
     * 已挂载模型运行时只读视图（不占用活跃会话租约）。
     *
     * @param modelCode      模型编码（GromaModuleRuntime#modelCode）
     * @param version        模型版本（画布版本号）
     * @param kind           挂载来源标识（"hotswap" / "jar"）
     * @param sourceLocation 来源位置描述（内存版本号 / JAR 绝对路径）
     * @param runtime        运行时实例
     * @param classLoader    该模型类所在的隔离类加载器（读 manifest.json 等资源用）
     * @param activeLeases   当前活跃会话租约数
     * @param retiring       是否已进入退役排空状态（禁止新会话接入）
     */
    record MountedRuntimeView(
            String modelCode,
            String version,
            String kind,
            String sourceLocation,
            GromaModuleRuntime runtime,
            ClassLoader classLoader,
            int activeLeases,
            boolean retiring
    ) {
    }

    /**
     * 版本钉死租约句柄：由宿主在创建会话前获取，会话销毁时 {@link #close()} 归还租约；
     * 归还后若所属旧版本处于退役排空状态且租约归零，实现方负责释放 ClassLoader。
     */
    interface ModelLease extends AutoCloseable {

        String modelCode();

        String version();

        String kind();

        GromaModuleRuntime runtime();

        ClassLoader classLoader();

        @Override
        void close();
    }

    /**
     * 查看指定模型当前激活的挂载快照（不增加租约计数）；退役中的版本不返回。
     */
    Optional<MountedRuntimeView> peek(String modelCode);

    /**
     * 获取指定模型最新激活版本的运行时实例。
     */
    Optional<GromaModuleRuntime> latest(String modelCode);

    /**
     * 为新会话申请当前最新激活版本的租约（在 {@link ModelLease#close()} 前钉死该版本的
     * ClassLoader 不被卸载）；无激活版本时返回空。
     */
    Optional<ModelLease> lease(String modelCode);

    /**
     * 列出当前挂载源中所有激活的模型视图（退役中的不返回）。
     */
    default List<MountedRuntimeView> listMounted() {
        return List.of();
    }
}
