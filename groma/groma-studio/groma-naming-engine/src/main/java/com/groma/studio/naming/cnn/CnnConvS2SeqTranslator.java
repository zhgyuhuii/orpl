package com.groma.studio.naming.cnn;

import com.groma.studio.naming.IdentifierTranslator;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;

import java.nio.LongBuffer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 基于一维门控卷积序列到序列网络（ConvS2Seq: 1D-CNN + GLU + 多步注意力）的本地命名翻译器
 * （1201-1.html 收割，实现现网 {@link IdentifierTranslator} 接口）。
 * <ul>
 *   <li>自动寻址 JAR 同级目录与 resources，缺失时自动联网下载（进程内一轮）；</li>
 *   <li>确定性贪婪解码（Greedy Decoding），相同中文 + 相同角色产出恒定英文词组；</li>
 *   <li>加载失败（无模型断网、信创异构环境无原生库）或运行期推理异常均自动熔断，
 *       绝不向上抛异常中断代码生成，返回空串交由下游完整拼音兜底。</li>
 * </ul>
 */
public final class CnnConvS2SeqTranslator implements IdentifierTranslator {

    private final CnnModelConfig config;
    private final JarSiblingModelLocator locator;
    private final Map<String, String> inferenceCache = new ConcurrentHashMap<>(512);
    private final AtomicBoolean circuitBroken = new AtomicBoolean(false);
    /** 显式 ReentrantLock 而非监视器锁：虚拟线程载体不被钉死（NP-R05 工程对齐） */
    private final ReentrantLock initLock = new ReentrantLock();
    private volatile boolean initialized = false;
    private OrtEnvironment env;
    private OrtSession encoderSession;
    private OrtSession decoderSession;
    private CnnVocabTokenizer vocab;

    public CnnConvS2SeqTranslator() {
        this(CnnModelConfig.defaults());
    }

    public CnnConvS2SeqTranslator(CnnModelConfig config) {
        this.config = config;
        this.locator = new JarSiblingModelLocator(config);
    }

    /**
     * 懒加载初始化：首次遇到词典未覆盖的新中文词汇时才加载或下载 CNN 模型，零冷启动拖累
     */
    private boolean ensureInitialized() {
        if (circuitBroken.get()) {
            return false;
        }
        if (initialized) {
            return encoderSession != null && decoderSession != null && vocab != null;
        }
        initLock.lock();
        try {
            if (circuitBroken.get()) {
                return false;
            }
            if (initialized) {
                return encoderSession != null && decoderSession != null && vocab != null;
            }
            initialized = true;
            Optional<Path> modelDirOpt = locator.locateOrDownloadModelDir();
            if (modelDirOpt.isEmpty()) {
                circuitBroken.set(true);
                return false;
            }
            Path modelDir = modelDirOpt.get();
            this.vocab = CnnVocabTokenizer.load(modelDir.resolve(CnnModelConfig.VOCAB_FILE));
            this.env = OrtEnvironment.getEnvironment();
            OrtSession.SessionOptions opts = new OrtSession.SessionOptions();
            opts.setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT);
            opts.setIntraOpNumThreads(Math.min(4, Runtime.getRuntime().availableProcessors()));
            this.encoderSession = env.createSession(
                    modelDir.resolve(CnnModelConfig.ENCODER_FILE).toString(), opts);
            this.decoderSession = env.createSession(
                    modelDir.resolve(CnnModelConfig.DECODER_FILE).toString(), opts);
            return true;
        } catch (Throwable ex) {
            // 捕获含 OrtException、IOException 及异构平台 UnsatisfiedLinkError 在内的所有异常，平滑降级拼音
            circuitBroken.set(true);
            locator.emitMissingNotice(locator.resolveTargetModelDir(),
                    "卷积翻译模型加载或运行环境初始化失败 (" + ex.getClass().getSimpleName() + ": " + ex.getMessage() + ")");
            closeQuietly();
            return false;
        } finally {
            initLock.unlock();
        }
    }

    @Override
    public boolean isAvailable() {
        return !circuitBroken.get() && ensureInitialized();
    }

    @Override
    public String providerName() {
        return "cnn-convs2seq-onnx";
    }

    @Override
    public String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint) {
        if (chineseText == null || chineseText.isBlank() || !isAvailable()) {
            return "";
        }
        String cacheKey = kind.name() + "|" + chineseText.trim();
        String cached = inferenceCache.get(cacheKey);
        if (cached != null) {
            return cached;
        }
        // OOV 严格熔断（1202-1 收割，真机实证）：znchyy 军事筹划语料（第四领域）出现
        // 大量词表未登录字，小样本卷积模型强行输出训练集高频词根（Train/Station/WaterLevel 等
        // 跨领域幻觉类名，引发 ProcessTask2..8 数字消歧链）。源序列含 UNK 即熔断返回空串，
        // 回退 Tier4 完整拼音——宁可拼音也绝不跨领域幻觉。
        if (vocab.encodeSourceWithStats(chineseText, kind).hasOutOfVocabulary()) {
            return "";
        }
        try {
            String phrase = runConvS2SeqInference(chineseText, kind);
            if (phrase != null && !phrase.isBlank()) {
                inferenceCache.put(cacheKey, phrase);
                return phrase;
            }
        } catch (Throwable ex) {
            // 单次或运行期张量推理异常：熔断并输出指引，后续自动走拼音兜底
            circuitBroken.set(true);
            locator.emitMissingNotice(locator.resolveTargetModelDir(),
                    "卷积翻译模型运行期推理失败，已切换至拼音模式: " + ex.getMessage());
        }
        return "";
    }

    @Override
    public Map<String, String> translateBatch(List<TranslationItem> items) {
        if (items == null || items.isEmpty() || !isAvailable()) {
            return Collections.emptyMap();
        }
        Map<String, String> results = new LinkedHashMap<>(items.size());
        for (TranslationItem item : items) {
            String phrase = translateToEnglishPhrase(item.sourceText(), item.targetKind(), item.domainHint());
            if (!phrase.isEmpty()) {
                results.put(item.key(), phrase);
            }
        }
        return Collections.unmodifiableMap(results);
    }

    /**
     * 执行 ConvS2Seq 编码器 + 因果卷积解码器前向传播（贪婪解码）
     * 张量契约：
     * <ul>
     *   <li>Encoder: src_ids [1, src_len] -&gt; enc_convs [1, src_len, D], enc_combined [1, src_len, D]</li>
     *   <li>Decoder: tgt_ids [1, step], enc_convs, enc_combined -&gt; logits [1, step, V_tgt]</li>
     * </ul>
     */
    private String runConvS2SeqInference(String chineseText, NamingTargetKind kind) throws OrtException {
        long[] srcIds = vocab.encodeSource(chineseText, kind);
        long[] srcShape = new long[]{1L, srcIds.length};
        try (OnnxTensor srcTensor = OnnxTensor.createTensor(env, LongBuffer.wrap(srcIds), srcShape);
             OrtSession.Result encResult = encoderSession.run(Map.of("src_ids", srcTensor))) {
            OnnxTensor encConvs = (OnnxTensor) encResult.get("enc_convs")
                    .orElseThrow(() -> new OrtException("Encoder 缺少输出张量 enc_convs"));
            OnnxTensor encCombined = (OnnxTensor) encResult.get("enc_combined")
                    .orElseThrow(() -> new OrtException("Encoder 缺少输出张量 enc_combined"));
            List<Long> generatedIds = new ArrayList<>(vocab.maxTgtLen());
            generatedIds.add(vocab.bosId());
            for (int step = 0; step < vocab.maxTgtLen(); step++) {
                long[] tgtArr = new long[generatedIds.size()];
                for (int i = 0; i < generatedIds.size(); i++) {
                    tgtArr[i] = generatedIds.get(i);
                }
                long[] tgtShape = new long[]{1L, tgtArr.length};
                try (OnnxTensor tgtTensor = OnnxTensor.createTensor(env, LongBuffer.wrap(tgtArr), tgtShape);
                     OrtSession.Result decResult = decoderSession.run(Map.of(
                             "tgt_ids", tgtTensor,
                             "enc_convs", encConvs,
                             "enc_combined", encCombined
                     ))) {
                    float[][][] logits = (float[][][]) decResult.get(0).getValue();
                    float[] lastStepLogits = logits[0][logits[0].length - 1];
                    long nextTokenId = argMax(lastStepLogits);
                    if (nextTokenId == vocab.eosId()) {
                        break;
                    }
                    generatedIds.add(nextTokenId);
                }
            }
            return vocab.decodeTarget(generatedIds);
        }
    }

    private static long argMax(float[] logits) {
        int bestIdx = 0;
        float bestVal = logits[0];
        for (int i = 1; i < logits.length; i++) {
            if (logits[i] > bestVal) {
                bestVal = logits[i];
                bestIdx = i;
            }
        }
        return bestIdx;
    }

    private void closeQuietly() {
        try {
            if (decoderSession != null) {
                decoderSession.close();
            }
        } catch (Exception ignored) {
        }
        try {
            if (encoderSession != null) {
                encoderSession.close();
            }
        } catch (Exception ignored) {
        }
        decoderSession = null;
        encoderSession = null;
    }

    @Override
    public void close() {
        closeQuietly();
    }
}
