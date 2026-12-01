package com.groma.studio.naming.cnn;

import com.groma.studio.naming.DeterministicNamingFacade;
import com.groma.studio.naming.DomainGlossaryTokenizer;
import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;
import com.groma.studio.naming.SymbolLockTable;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

/**
 * ConvS2Seq 卷积翻译器 ONNX 真实推理冒烟测试（1201-1.html 收割验证）。
 * <p>
 * 夹具为本目录 mock 模型（encoder/decoder.onnx + vocab.json，由同目录
 * generate_mock_convs2seq.py 生成，合计约 1.9KB）：权重为常量位置表，贪婪解码
 * 按步确定输出 vortex -> coupler -> eos。夹具不覆盖翻译质量（真实权重待接入），
 * 只钉死 Java 侧全链路：模型寻址加载 -> ORT 会话 -> 编码/解码张量流 -> argMax
 * 贪婪解码 -> 词表反解 -> 命名后处理 -> 门面出标识符。
 */
class CnnInferenceMockModelTest {

    private static final Path MOCK_MODEL_DIR =
            Path.of("src", "test", "resources", "models-mock-cnn").toAbsolutePath().normalize();

    private static CnnModelConfig mockConfig() {
        return new CnnModelConfig("unused://mock", "models/cnn-zh2en", "/unused-classpath",
                MOCK_MODEL_DIR, Duration.ofSeconds(1), Duration.ofSeconds(1), false);
    }

    @Test
    void runsRealOnnxInferenceAndDecodesDeterministically() {
        CnnModelConfig config = mockConfig();
        try (CnnConvS2SeqTranslator translator = new CnnConvS2SeqTranslator(config)) {
            // 1. ORT 会话加载成功（模型寻址 + vocab + createSession 全链路就绪）
            Assertions.assertTrue(translator.isAvailable(), "mock 模型应可加载，ONNX 推理环境应可用");
            Assertions.assertEquals("cnn-convs2seq-onnx", translator.providerName());

            // 2. 真实前向传播：中文 -> 张量 -> 贪婪解码 -> 英文词组
            String first = translator.translateToEnglishPhrase("涡流耦合器", NamingTargetKind.CLASS_ENTITY, null);
            Assertions.assertEquals("vortex coupler", first);

            // 3. 确定性：同输入同角色两次推理逐字节一致（命名稳定性红线）
            String second = translator.translateToEnglishPhrase("涡流耦合器", NamingTargetKind.CLASS_ENTITY, null);
            Assertions.assertSame(first, second, "命中推理缓存的同输入应返回同一实例");
        }
    }

    @Test
    void facadeTurnsInferencePhraseIntoCompliantIdentifiers() {
        CnnModelConfig config = mockConfig();
        try (DeterministicNamingFacade naming = new DeterministicNamingFacade(
                new SymbolLockTable(), new DomainGlossaryTokenizer(),
                List.of(new CnnConvS2SeqTranslator(config)), false)) {
            // 实体名：翻译词组 -> 大驼峰 + 后缀
            Assertions.assertEquals("VortexCouplerEntity",
                    naming.resolveEntityClassName("e_01", "", "涡流耦合器", "Entity"));
            // 方法名：METHOD_NAME 角色进 Tier 3，不做任何前缀篡改（动宾前缀由生成器侧 SceneDirectApiEmitter 负责）
            Assertions.assertEquals("vortexCoupler",
                    naming.resolveMethodName("owner", "p_01", "", "涡流耦合器"));
            // REST 子路径：kebab-case
            Assertions.assertEquals("/vortex-coupler",
                    naming.resolveRestEndpointPath("r_01", "", "涡流耦合器"));
        }
    }
}
