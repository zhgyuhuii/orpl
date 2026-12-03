package com.groma.studio.compiler;

import org.eclipse.jdt.internal.compiler.classfmt.ClassFileReader;
import org.eclipse.jdt.internal.compiler.env.NameEnvironmentAnswer;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 共享底座符号缓存（1202-7 架构收割：Ecj 重写版挂账的工程落地件）：
 * <p>
 * 每次热编译的 {@code MemoryAndLoaderNameEnvironment.findTypeByName} 都要经 parentClassLoader
 * 取底座/JDK 字节码并重新 parse {@link ClassFileReader}——同一类型在一次会话的多次增量编译间
 * 完全不变，按 (类加载器身份, 全限定名) 缓存 {@link NameEnvironmentAnswer}（内含不可变二进制读者，
 * 各次编译各自构建自己的绑定，跨编译共享读者是安全的）。
 * </p>
 * <p>
 * 无锁形态：全部 {@link ConcurrentHashMap}（NP-R05 禁阻塞监视器锁）；有界策略：总量超上限整体
 * 清空（热编译符号集收敛后重新预热代价毫秒级）；开关 {@code groma.hotswap.symbol-cache}
 * （默认开，置 false 即回到逐次直查形态）。
 * </p>
 */
final class SharedSymbolCache {

    /** 缓存条目上限（超过即整体清空重预热；单模型增量编译的热集远小于此） */
    static final int MAX_ENTRIES = 60_000;

    static final boolean ENABLED = Boolean.parseBoolean(System.getProperty("groma.hotswap.symbol-cache", "true"));

    private static final ConcurrentHashMap<String, NameEnvironmentAnswer> ANSWERS = new ConcurrentHashMap<>();
    /** 负缓存（ECJ 的 NameEnvironmentAnswer 不接受空二进制类型，未命中单独记键） */
    private static final ConcurrentHashMap<String, Boolean> NEGATIVE = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Boolean> CLASS_PATH_EXISTS = new ConcurrentHashMap<>();
    private static final AtomicLong HITS = new AtomicLong();
    private static final AtomicLong MISSES = new AtomicLong();

    private SharedSymbolCache() {
    }

    private static String key(Object loader, String name) {
        return System.identityHashCode(loader) + "|" + name;
    }

    /** 查缓存的类型答案；miss（含未命中哨兵）返回 null 并由调用方回源后回填 */
    static NameEnvironmentAnswer getAnswer(Object loader, String fqcn) {
        if (!ENABLED) {
            return null;
        }
        String k = key(loader, fqcn);
        NameEnvironmentAnswer hit = ANSWERS.get(k);
        if (hit != null) {
            HITS.incrementAndGet();
            return hit;
        }
        if (NEGATIVE.containsKey(k)) {
            HITS.incrementAndGet();
            return null;
        }
        MISSES.incrementAndGet();
        return null;
    }

    /** 回填类型答案；answer 为 null 记未命中哨兵（负缓存，避免重复穿透类加载器） */
    static void putAnswer(Object loader, String fqcn, NameEnvironmentAnswer answer) {
        if (!ENABLED) {
            return;
        }
        String k = key(loader, fqcn);
        if (answer == null) {
            if (NEGATIVE.size() > MAX_ENTRIES) {
                NEGATIVE.clear();
            }
            NEGATIVE.putIfAbsent(k, Boolean.TRUE);
            return;
        }
        if (ANSWERS.size() > MAX_ENTRIES) {
            ANSWERS.clear();
        }
        ANSWERS.putIfAbsent(k, answer);
    }

    /** 类路径资源存在性负/正缓存（isPackage 判定用） */
    static Boolean classPathExists(Object loader, String candidate) {
        if (!ENABLED) {
            return null;
        }
        return CLASS_PATH_EXISTS.get(key(loader, candidate));
    }

    static void putClassPathExists(Object loader, String candidate, boolean exists) {
        if (!ENABLED) {
            return;
        }
        if (CLASS_PATH_EXISTS.size() > MAX_ENTRIES) {
            CLASS_PATH_EXISTS.clear();
        }
        CLASS_PATH_EXISTS.putIfAbsent(key(loader, candidate), exists);
    }

    static long hits() {
        return HITS.get();
    }

    static long misses() {
        return MISSES.get();
    }

    /** 测试隔离用：清空全部缓存与计数（不触碰开关） */
    static void resetForTests() {
        ANSWERS.clear();
        NEGATIVE.clear();
        CLASS_PATH_EXISTS.clear();
        HITS.set(0);
        MISSES.set(0);
    }
}
