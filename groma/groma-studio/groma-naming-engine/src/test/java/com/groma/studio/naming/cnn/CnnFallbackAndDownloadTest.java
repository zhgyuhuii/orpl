package com.groma.studio.naming.cnn;

import com.groma.studio.naming.DeterministicNamingFacade;
import com.groma.studio.naming.DomainGlossaryTokenizer;
import com.groma.studio.naming.IdentifierTranslator;
import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;
import com.groma.studio.naming.SymbolLockTable;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

/**
 * 卷积翻译器容错链路单测（1201-1 收割 + 1201-2 NP-R01 收敛）：
 * 覆盖"无模型且未配下载源 → 放置指引 + 拼音兜底（零网络请求）"、
 * "模型损坏无法运行 → 熔断降级拼音"与"脏翻译残留中文不炸出码"三条红线。
 * 指引断言走 {@link JarSiblingModelLocator#lastNoticeForTest()}，
 * 不依赖标准输出（NP-R01）也不依赖日志 provider 是否存在。
 */
class CnnFallbackAndDownloadTest {

    @TempDir
    Path tempDir;

    @Test
    void printsGuidanceAndFallsBackToPinyinWhenOfflineAndModelMissing() {
        JarSiblingModelLocator.resetNoticeForTest();
        Path emptyModelDir = tempDir.resolve("models/cnn-zh2en");
        // 模拟无本地模型、无 resources 模型且未配置下载源（零网络请求路径）
        CnnModelConfig offlineConfig = new CnnModelConfig(
                "",
                "models/cnn-zh2en",
                "/non-existent-classpath-model",
                emptyModelDir,
                Duration.ofMillis(200),
                Duration.ofMillis(300),
                true
        );
        try (DeterministicNamingFacade naming = new DeterministicNamingFacade(
                new SymbolLockTable(),
                new DomainGlossaryTokenizer(),
                List.of(new CnnConvS2SeqTranslator(offlineConfig)),
                false)) {
            // 未登录生僻词：无模型时应自动退化为完整拼音音节，绝不抛异常崩溃
            String entityName = naming.resolveEntityClassName("e_01", "", "涡流耦合器", "Entity");
            String serviceName = naming.resolveServiceInterfaceName("s_01", "", "涡流耦合器");
            String fieldName = naming.resolveFieldName("e_01", "f_01", "", "是否超温", null, true);
            Assertions.assertEquals("WoLiuOuHeQiEntity", entityName);
            Assertions.assertEquals("IWoLiuOuHeQiService", serviceName);
            Assertions.assertEquals("chaoWen", fieldName);
        }
        String notice = JarSiblingModelLocator.lastNoticeForTest();
        Assertions.assertTrue(notice.contains("没有翻译模型 请到"), notice);
        Assertions.assertTrue(notice.contains("下载 放在 " + emptyModelDir.toAbsolutePath().normalize() + " 地方"), notice);
        Assertions.assertTrue(notice.contains("未配置 -Dgroma.naming.cnn.download-url"), notice);
    }

    @Test
    void fallsBackToPinyinWhenCorruptedModelCannotRun() throws Exception {
        JarSiblingModelLocator.resetNoticeForTest();
        Path brokenModelDir = tempDir.resolve("broken-cnn");
        Files.createDirectories(brokenModelDir);
        // 写入损坏的非合法 ONNX 模型字节，验证"模型无法运行"时的容错降级
        Files.writeString(brokenModelDir.resolve("encoder.onnx"), "INVALID_ONNX_BINARY_CONTENT_1234567890");
        Files.writeString(brokenModelDir.resolve("decoder.onnx"), "INVALID_ONNX_BINARY_CONTENT_1234567890");
        Files.writeString(brokenModelDir.resolve("vocab.json"),
                "{\"src_vocab\":{\"涡\":4},\"tgt_vocab\":{\"vortex\":4},\"pad_id\":0,\"unk_id\":1,\"bos_id\":2,\"eos_id\":3}");
        CnnModelConfig brokenConfig = new CnnModelConfig(
                "https://models.example-intranet.invalid/nlp/cnn-zh2en-ident-v1",
                "models/cnn-zh2en",
                "/non-existent",
                brokenModelDir,
                Duration.ofSeconds(1),
                Duration.ofSeconds(1),
                false
        );
        try (DeterministicNamingFacade naming = new DeterministicNamingFacade(
                new SymbolLockTable(),
                new DomainGlossaryTokenizer(),
                List.of(new CnnConvS2SeqTranslator(brokenConfig)),
                false)) {
            Assertions.assertEquals("WoLiuOuHeQiEntity",
                    naming.resolveEntityClassName("e_02", "", "涡流耦合器", "Entity"));
        }
        Assertions.assertTrue(JarSiblingModelLocator.lastNoticeForTest()
                .contains("卷积翻译模型加载或运行环境初始化失败"), JarSiblingModelLocator.lastNoticeForTest());
    }

    @Test
    void translatorOutputWithResidualChineseFallsToPinyinInsteadOfCrashing() {
        JarSiblingModelLocator.resetNoticeForTest();
        // 翻译器输出残留中文（模型幻觉场景）：门面不得抛 IllegalArgumentException 中断出码
        IdentifierTranslator dirty = new IdentifierTranslator() {
            @Override
            public boolean isAvailable() {
                return true;
            }

            @Override
            public String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint) {
                return "涡流清洗".equals(chineseText) ? "涡流 hub" : "";
            }
        };
        try (DeterministicNamingFacade naming = new DeterministicNamingFacade(
                new SymbolLockTable(),
                new DomainGlossaryTokenizer(),
                List.of(dirty),
                false)) {
            Assertions.assertEquals("WoLiuQingXiEntity",
                    naming.resolveEntityClassName("d_01", "", "涡流清洗", "Entity"));
        }
    }
}
