package com.groma.runtime.mount;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.runtime.RuntimeMountSource.ModelLease;
import com.groma.runtime.RuntimeProperties;
import com.groma.runtime.mount.JarModelMounter.UnmountResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JAR 挂载与会话租约排空测试（收割 1030-4）：验证动态编译/打包模型 JAR 挂载、活跃租约期间
 * 延迟关闭 ClassLoader（RETIRING_DRAINING）、会话归还租约后自动关闭回收。
 * 引擎对齐语义与 VersionPinnedHotSwapManager 一致——运行中会话绝不因热替换被打断。
 */
class JarModelMounterLeaseTest {

    @TempDir
    Path tempDir;

    @Test
    void activeLeasePinsClassLoaderUntilSessionCloses() throws Exception {
        Path pluginsDir = tempDir.resolve("plugins");
        Files.createDirectories(pluginsDir);
        RuntimeProperties props = new RuntimeProperties();
        props.setPluginsDir(pluginsDir.toString());
        props.setAutoScanOnStartup(false);
        JarModelMounter mounter = new JarModelMounter(props);
        Map<String, String> registeredJars = new ConcurrentHashMap<>();
        mounter.bindRegistry(
                new JarModelMounter.GromaModelRegistryHolder() {
                    @Override
                    public void registerJarMounted(String modelCode, GromaModuleRuntime runtime, String jarPath) {
                        registeredJars.put(modelCode, jarPath);
                    }

                    @Override
                    public boolean unmountJar(String modelCode) {
                        return registeredJars.remove(modelCode) != null;
                    }
                },
                (modelCode, cl) -> { },
                modelCode -> { });
        Path jarV1 = buildSyntheticSpiJar(pluginsDir.resolve("model-demo-1.0.0.jar"));
        List<JarModelMounter.MountResult> mounted = mounter.mountJarFile(jarV1);
        assertEquals(1, mounted.size());
        assertEquals("MOUNTED", mounted.get(0).status());
        assertEquals(1, registeredJars.size());

        // 模拟会话获取租约（版本钉死）
        Optional<ModelLease> leaseOpt = mounter.lease("demo-model");
        assertTrue(leaseOpt.isPresent());
        ModelLease activeLease = leaseOpt.get();
        assertEquals("demo-model", activeLease.modelCode());
        assertEquals("jar", activeLease.kind());

        // 在会话活跃期间触发卸载：新会话不可再接入，但旧会话 ClassLoader 处于 RETIRING_DRAINING 不立即关闭
        UnmountResult unmountRes = mounter.unloadModel("demo-model");
        assertTrue(unmountRes.unmounted());
        assertEquals("RETIRING_DRAINING", unmountRes.state());
        assertEquals(1, unmountRes.remainingLeases());
        assertTrue(registeredJars.isEmpty());
        assertFalse(mounter.lease("demo-model").isPresent());
        assertNull(mounter.peek("demo-model").orElse(null));

        // 活跃会话在排空期依然能从自己钉死的 ClassLoader 读取 JAR 内模型专属资源
        assertNotNull(activeLease.classLoader().getResource("scripts/ping.txt"));

        // 会话结束归还租约 → 引用归零 → ClassLoader 自动关闭
        activeLease.close();
        mounter.stop();
    }

    @Test
    void idleUnmountClosesClassLoaderImmediately() throws Exception {
        Path pluginsDir = tempDir.resolve("plugins2");
        Files.createDirectories(pluginsDir);
        RuntimeProperties props = new RuntimeProperties();
        props.setPluginsDir(pluginsDir.toString());
        props.setAutoScanOnStartup(false);
        JarModelMounter mounter = new JarModelMounter(props);
        mounter.bindRegistry(new JarModelMounter.GromaModelRegistryHolder() {
            @Override
            public void registerJarMounted(String modelCode, GromaModuleRuntime runtime, String jarPath) {
            }

            @Override
            public boolean unmountJar(String modelCode) {
                return true;
            }
        }, null, null);
        Path jar = buildSyntheticSpiJar(pluginsDir.resolve("model-idle-1.0.0.jar"));
        mounter.mountJarFile(jar);
        // 无活跃租约时卸载：立即关闭（无排空期）
        UnmountResult res = mounter.unloadModel("demo-model");
        assertTrue(res.unmounted());
        assertEquals("CLOSED", res.state());
        assertEquals(0, res.remainingLeases());
        mounter.stop();
    }

    /** 动态编译一个实现 GromaModuleRuntime 的桩模型并打成含 SPI 登记与模型专属资源的薄 JAR */
    private Path buildSyntheticSpiJar(Path targetJar) throws Exception {
        Path srcDir = tempDir.resolve("src");
        Path classesDir = tempDir.resolve("classes");
        Path pkgDir = srcDir.resolve("com/groma/models/demo");
        Files.createDirectories(pkgDir);
        Files.createDirectories(classesDir);
        Path javaFile = pkgDir.resolve("DemoModuleRuntime.java");
        Files.writeString(javaFile, """
                package com.groma.models.demo;
                import com.groma.base.engine.BaseSimEntity;
                import com.groma.base.engine.GromaModuleRuntime;
                import com.groma.base.engine.GromaProcessTask;
                import com.groma.base.engine.GromaTriggerTable;
                import com.groma.base.engine.GromaWorldContext;
                import java.util.List;
                import java.util.Map;
                public class DemoModuleRuntime implements GromaModuleRuntime {
                    @Override public String modelCode() { return "demo-model"; }
                    @Override public String modelVersion() { return "1.0.0"; }
                    @Override public String modelLabel() { return "演示模型"; }
                    @Override public String modelId() { return "demo-source-id"; }
                    @Override public long defaultStepMs() { return 1000L; }
                    @Override public List<SceneDescriptor> scenes() { return List.of(); }
                    @Override public GromaTriggerTable triggerTable() { return null; }
                    @Override public GromaWorldContext createSession(String sceneCode, String sessionId,
                            long startEpochMs, long finalStepMs, long seed, Map<String, Object> initialOverrides) {
                        return null;
                    }
                    @Override public BaseSimEntity newEntity(String typeCode, String instanceId) { return null; }
                    @Override public GromaProcessTask newProcess(String defKey, GromaWorldContext ctx,
                            BaseSimEntity host, Map<String, Object> args) {
                        return null;
                    }
                    @Override public List<TypeDescriptor> types() { return List.of(); }
                    @Override public List<ProcessDescriptor> processes() { return List.of(); }
                    @Override public String indexMarkdown() { return "# demo"; }
                }
                """, StandardCharsets.UTF_8);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        int rc = compiler.run(null, null, null,
                "-classpath", System.getProperty("java.class.path"),
                "-d", classesDir.toString(),
                javaFile.toString());
        assertEquals(0, rc, "动态编译测试模型类失败");
        try (JarOutputStream jos = new JarOutputStream(Files.newOutputStream(targetJar))) {
            JarEntry classEntry = new JarEntry("com/groma/models/demo/DemoModuleRuntime.class");
            jos.putNextEntry(classEntry);
            Files.copy(classesDir.resolve("com/groma/models/demo/DemoModuleRuntime.class"), jos);
            jos.closeEntry();
            JarEntry spiEntry = new JarEntry("META-INF/services/" + GromaModuleRuntime.class.getName());
            jos.putNextEntry(spiEntry);
            jos.write("com.groma.models.demo.DemoModuleRuntime\n".getBytes(StandardCharsets.UTF_8));
            jos.closeEntry();
            JarEntry resEntry = new JarEntry("scripts/ping.txt");
            jos.putNextEntry(resEntry);
            jos.write("pong".getBytes(StandardCharsets.UTF_8));
            jos.closeEntry();
        }
        return targetJar;
    }
}
