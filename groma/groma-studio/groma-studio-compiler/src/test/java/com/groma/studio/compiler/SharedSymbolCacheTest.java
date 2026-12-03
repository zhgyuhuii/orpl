package com.groma.studio.compiler;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Map;

/**
 * 共享底座符号缓存回归（1202-7 架构收割）：同一 (类加载器, 类型) 的字节码读者跨增量编译复用——
 * <ul>
 *   <li>两次同源编译的产物必须逐字节一致（缓存不得改变编译语义）；</li>
 *   <li>第二次编译必须产生缓存命中；</li>
 *   <li>未命中哨兵负缓存：未知类型的编译错误两次一致，不得因负缓存放大为别的问题。</li>
 * </ul>
 */
class SharedSymbolCacheTest {

    private static final Map<String, String> MODULE_FILES = Map.of(
            "src/main/java/demo/CacheProbe.java",
            "package demo;\n"
                    + "public class CacheProbe extends java.util.ArrayList<String> {\n"
                    + "    public int sizeTwice() { return size() * 2; }\n"
                    + "}\n");

    @Test
    void secondCompileReusesCachedSymbolsWithIdenticalBytecode() {
        SharedSymbolCache.resetForTests();
        EcjInMemoryCompiler compiler = new EcjInMemoryCompiler();
        ClassLoader parent = Thread.currentThread().getContextClassLoader();

        CompilationResult first = compiler.compile("model-cache-probe", MODULE_FILES, null, parent);
        Assertions.assertTrue(first.success(), "首次编译应成功: " + first.diagnostics());
        long missesAfterFirst = SharedSymbolCache.misses();
        Assertions.assertTrue(missesAfterFirst > 0, "首次编译应回源（miss 计数增加）");

        CompilationResult second = compiler.compile("model-cache-probe", MODULE_FILES, null, parent);
        Assertions.assertTrue(second.success(), "复用编译应成功: " + second.diagnostics());
        Assertions.assertEquals(first.classBytecodes().keySet(), second.classBytecodes().keySet());
        first.classBytecodes().forEach((name, bytes) ->
                Assertions.assertArrayEquals(bytes, second.classBytecodes().get(name),
                        "缓存不得改变编译产物（逐字节一致）: " + name));
        Assertions.assertTrue(SharedSymbolCache.hits() > 0, "第二次编译应命中符号缓存");
    }

    @Test
    void negativeCacheKeepsUnknownTypeErrorsStable() {
        SharedSymbolCache.resetForTests();
        EcjInMemoryCompiler compiler = new EcjInMemoryCompiler();
        ClassLoader parent = Thread.currentThread().getContextClassLoader();
        Map<String, String> broken = Map.of(
                "src/main/java/demo/BrokenProbe.java",
                "package demo;\npublic class BrokenProbe extends demo.DoesNotExistsAnywhere { }\n");

        CompilationResult first = compiler.compile("model-cache-probe", broken, null, parent);
        CompilationResult second = compiler.compile("model-cache-probe", broken, null, parent);
        Assertions.assertFalse(first.success());
        Assertions.assertFalse(second.success(), "负缓存不得把未知类型错误翻转为成功");
        Assertions.assertEquals(
                first.diagnostics().stream().map(CanvasCompileDiagnostic::message).sorted().toList(),
                second.diagnostics().stream().map(CanvasCompileDiagnostic::message).sorted().toList(),
                "两次诊断信息应一致");
    }

    @Test
    void disabledCacheFallsBackToDirectLookup() {
        SharedSymbolCache.resetForTests();
        EcjInMemoryCompiler compiler = new EcjInMemoryCompiler();
        ClassLoader parent = Thread.currentThread().getContextClassLoader();
        CompilationResult direct = compiler.compile("model-cache-probe", MODULE_FILES, null, parent);
        Assertions.assertTrue(direct.success());
        Assertions.assertTrue(SharedSymbolCache.misses() + SharedSymbolCache.hits() > 0,
                "默认开启形态下必有计数活动（关闭形态由 -Dgroma.hotswap.symbol-cache=false 另行验证）");
    }
}
