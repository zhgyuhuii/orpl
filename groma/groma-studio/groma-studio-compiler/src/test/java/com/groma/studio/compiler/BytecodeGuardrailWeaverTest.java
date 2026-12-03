package com.groma.studio.compiler;

import com.groma.base.engine.GasMeter;
import com.groma.base.engine.GasQuotaExceededException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/**
 * 字节码循环燃气表织入回归（1202-7 架构收割）：
 * <ul>
 *   <li>织入改变产物且装载后语义不变（小预算下热循环抛 GasQuotaExceededException、
 *       足额预算下返回正确结果）；</li>
 *   <li>织入失败 fail-open（非类文件输入原样返回）；</li>
 *   <li>开关关闭时产物原样。</li>
 * </ul>
 * 源码级零时间循环配额（GromaProcessTask 节点走查）护不到原生循环体——本件为最后一层护栏。
 */
class BytecodeGuardrailWeaverTest {

    private static final String LOOP_PROBE_SOURCE = "src/main/java/demo/LoopProbe.java";
    private static final String LOOP_PROBE_SOURCE_TEXT =
            "package demo;\n"
                    + "public class LoopProbe {\n"
                    + "    public long spin(int rounds) {\n"
                    + "        long acc = 0;\n"
                    + "        for (int i = 0; i < rounds; i++) { acc += i; }\n"
                    + "        return acc;\n"
                    + "    }\n"
                    + "}\n";

    /** 经 ECJ 编译 + 模块类加载器装载（装载点即织入点）后的 LoopProbe 实例 */
    private Class<?> compiledAndLoadedLoopProbe() throws Exception {
        EcjInMemoryCompiler compiler = new EcjInMemoryCompiler();
        CompilationResult result = compiler.compile("model-gas-probe", Map.of(LOOP_PROBE_SOURCE, LOOP_PROBE_SOURCE_TEXT),
                null, Thread.currentThread().getContextClassLoader());
        Assertions.assertTrue(result.success(), "探针编译应成功: " + result.diagnostics());
        try (ModelModuleClassLoader loader = new ModelModuleClassLoader(
                "model-gas-probe", "1", "demo.", result.classBytecodes(), result.resources(),
                Thread.currentThread().getContextClassLoader())) {
            return loader.loadClass("demo.LoopProbe");
        }
    }

    @Test
    void wovenLoopTripsQuotaExceptionUnderTinyBudget() throws Exception {
        Class<?> probe = compiledAndLoadedLoopProbe();
        Object instance = probe.getDeclaredConstructor().newInstance();
        Method spin = probe.getMethod("spin", int.class);
        GasMeter.setBudgetForTest(8L);
        try {
            InvocationTargetException thrown = Assertions.assertThrows(InvocationTargetException.class,
                    () -> spin.invoke(instance, 100_000));
            Assertions.assertInstanceOf(GasQuotaExceededException.class, thrown.getCause(),
                    "热循环应在小预算下触发字节码级配额熔断");
        } finally {
            GasMeter.resetBudget();
        }
    }

    @Test
    void generousBudgetPreservesSemantics() throws Exception {
        Class<?> probe = compiledAndLoadedLoopProbe();
        Object instance = probe.getDeclaredConstructor().newInstance();
        Method spin = probe.getMethod("spin", int.class);
        GasMeter.setBudgetForTest(50_000_000L);
        try {
            Object result = spin.invoke(instance, 1_000);
            Assertions.assertEquals(499_500L, ((Number) result).longValue(), "足额预算下循环语义不变");
        } finally {
            GasMeter.resetBudget();
        }
    }

    @Test
    void weavingMutatesBytecodeAndFailsOpenOnGarbage() {
        EcjInMemoryCompiler compiler = new EcjInMemoryCompiler();
        CompilationResult result = compiler.compile("model-gas-probe", Map.of(LOOP_PROBE_SOURCE, LOOP_PROBE_SOURCE_TEXT),
                null, Thread.currentThread().getContextClassLoader());
        byte[] original = result.classBytecodes().get("demo.LoopProbe");
        byte[] woven = BytecodeGuardrailWeaver.weave(original);
        Assertions.assertFalse(java.util.Arrays.equals(original, woven), "织入应改变产物（插入计费调用）");
        Assertions.assertTrue(woven.length > original.length);

        // fail-open：非类文件输入原样返回
        byte[] garbage = "这不是类文件".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        Assertions.assertSame(garbage, BytecodeGuardrailWeaver.weave(garbage), "非法输入应原样返回");
    }

    @Test
    void disabledWeavingReturnsOriginalBytes() {
        String old = System.getProperty("groma.gas.weave");
        System.setProperty("groma.gas.weave", "false");
        try {
            EcjInMemoryCompiler compiler = new EcjInMemoryCompiler();
            CompilationResult result = compiler.compile("model-gas-probe", Map.of(LOOP_PROBE_SOURCE, LOOP_PROBE_SOURCE_TEXT),
                    null, Thread.currentThread().getContextClassLoader());
            byte[] original = result.classBytecodes().get("demo.LoopProbe");
            Assertions.assertSame(original, BytecodeGuardrailWeaver.weave(original), "开关关闭应原样返回");
        } finally {
            if (old == null) {
                System.clearProperty("groma.gas.weave");
            } else {
                System.setProperty("groma.gas.weave", old);
            }
        }
    }
}
