package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;
import com.groma.studio.naming.cnn.CnnConvS2SeqTranslator;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 四级确定性命名总门面（Tier 1 显式英文 -> Tier 2 词典分词 -> Tier 3 可插拔英文翻译/异步预译 -> Tier 4 音节兜底）。
 * 配置翻译器时默认启用严格英文模式；旧两参数构造保持兼容。
 * <p>
 * Tier 3 生产标准入口 {@link #createDefaultWithCnn}：挂载本地 ConvS2Seq 卷积网络翻译器
 * （自动寻址 JAR 同级目录 / resources / 联网下载），并开启无模型或推理失败时的完整拼音自动降级。
 */
public final class DeterministicNamingFacade implements AutoCloseable {

    private static final Pattern CONTAINS_CJK = Pattern.compile("[\\u3400-\\u4DBF\\u4E00-\\u9FFF]");

    private final SymbolLockTable lockTable;
    private final DomainGlossaryTokenizer tokenizer;
    private final IdentifierTranslator translator;
    private final boolean strictEnglish;
    private final Map<String, List<String>> preTranslatedCache = new LinkedHashMap<>();

    public DeterministicNamingFacade(SymbolLockTable lockTable, DomainGlossaryTokenizer tokenizer) {
        this(lockTable, tokenizer, List.of(), false);
    }

    public DeterministicNamingFacade(SymbolLockTable lockTable, DomainGlossaryTokenizer tokenizer,
                                     List<IdentifierTranslator> translators) {
        this(lockTable, tokenizer, translators, true);
    }

    public DeterministicNamingFacade(SymbolLockTable lockTable, DomainGlossaryTokenizer tokenizer,
                                     List<IdentifierTranslator> translators, boolean strictEnglish) {
        this.lockTable = lockTable;
        this.tokenizer = tokenizer;
        this.translator = new CompositeIdentifierTranslator(translators);
        this.strictEnglish = strictEnglish;
    }

    /**
     * 生产标准入口（1201-1.html 收割）：默认挂载 ConvS2Seq 卷积网络翻译器，
     * 且无模型或推理失败时自动降级完整拼音（strictEnglish = false，不再阻断出码）。
     */
    public static DeterministicNamingFacade createDefaultWithCnn(
            SymbolLockTable lockTable, DomainGlossaryTokenizer tokenizer) {
        return new DeterministicNamingFacade(
                lockTable,
                tokenizer,
                List.of(new CnnConvS2SeqTranslator()),
                false
        );
    }

    @Override
    public void close() {
        translator.close();
    }

    public String resolveEntityClassName(String entityId, String explicitEncode, String zhLabel, String suffix) {
        String scope = "CLASS";
        String lockKey = scope + ":" + entityId + ":" + suffix;
        if (lockTable.isLocked(lockKey)) {
            return lockTable.getLocked(lockKey).orElseThrow();
        }
        SanitizedLabel sanitized = selectTierInput(entityId, explicitEncode, zhLabel, null);
        List<String> words = resolveWords(lockKey, NamingTargetKind.CLASS_ENTITY, sanitized.coreChineseOrEnText());
        // 词尾重复消除（1202-1 收割）：先产无后缀基础名，再消基础名尾词与后缀首词的重复
        String base = AlibabaScopeSymbolGuard.mergeTailOverlap(
                AlibabaScopeSymbolGuard.formatUpperCamelClass(words, sanitized.trailingNumberToken(), ""), suffix);
        String unique = deduplicateInScope(scope, base);
        lockTable.lockIfAbsent(lockKey, unique);
        return unique;
    }

    // ==================== 对象 / 接口 / 控制器 / 方法专属命名入口（1201-1.html 收割） ====================

    /** 解析纯对象基础大驼峰名（不带后缀，如 "飞机单元" -> "AircraftUnit"，无模型降级 -> "FeiJiDanYuan"） */
    public String resolveObjectName(String entityId, String explicitEncode, String zhLabel) {
        return resolveEntityClassName(entityId, explicitEncode, zhLabel, "");
    }

    /** 解析业务接口名（如 "讯汇agent服务" -> "IXunhuiAgentService"；已带大驼峰 I 前缀时不重复加） */
    public String resolveServiceInterfaceName(String ownerId, String explicitEncode, String zhLabel) {
        String scope = "INTERFACE";
        String lockKey = scope + ":" + ownerId + ":Service";
        if (lockTable.isLocked(lockKey)) {
            return lockTable.getLocked(lockKey).orElseThrow();
        }
        SanitizedLabel sanitized = selectTierInput(ownerId, explicitEncode, zhLabel, null);
        List<String> words = resolveWords(lockKey, NamingTargetKind.CLASS_ENTITY, sanitized.coreChineseOrEnText());
        String corePascal = AlibabaScopeSymbolGuard.formatUpperCamelClass(
                words, sanitized.trailingNumberToken(), "Service");
        String interfaceName = corePascal.startsWith("I") && corePascal.length() > 1
                && Character.isUpperCase(corePascal.charAt(1))
                ? corePascal
                : "I" + corePascal;
        String unique = deduplicateInScope(scope, interfaceName);
        lockTable.lockIfAbsent(lockKey, unique);
        return unique;
    }

    /** 解析场景 Controller 类名（如 "专题管理" -> "TopicManagementSceneController"） */
    public String resolveSceneControllerName(String sceneId, String explicitEncode, String zhLabel) {
        return resolveEntityClassName(sceneId + "#ctrl", explicitEncode, zhLabel, "SceneController");
    }

    /**
     * 解析接口与业务方法名（小驼峰）——锁键与现网 PlanModel:642 的
     * {@code resolveFieldName("method:" + ownerTypeId, "method:" + procEntityId, ...)} 100% 一致
     * （scope = {@code FIELD_method:<owner>}，lockKey = {@code FIELD_method:<owner>:method:<proc>}），
     * 词典命中与拼音兜底路径逐字节兼容存量 API 名；仅 Tier 3 翻译层携带 METHOD_NAME 角色，
     * 引导卷积网络产出动宾短语。绝不强插 execute/get 前缀破坏回归快照（1201-2 收敛）。
     */
    public String resolveMethodName(String ownerTypeId, String procEntityId, String explicitEncode, String zhLabel) {
        String scope = "FIELD_method:" + ownerTypeId;
        String lockKey = scope + ":method:" + procEntityId;
        if (lockTable.isLocked(lockKey)) {
            return lockTable.getLocked(lockKey).orElseThrow();
        }
        SanitizedLabel sanitized = selectTierInput(procEntityId, explicitEncode, zhLabel, null);
        List<String> words = resolveWords(lockKey, NamingTargetKind.METHOD_NAME, sanitized.coreChineseOrEnText());
        String base = AlibabaScopeSymbolGuard.formatLowerCamelMember(words, sanitized.trailingNumberToken(), false);
        String unique = deduplicateInScope(scope, base);
        lockTable.lockIfAbsent(lockKey, unique);
        return unique;
    }

    /** 解析 REST 接口子路径（kebab-case，如 "AI修改报告模板配置" -> "/ai-xiu-gai-bao-gao-mu-ban-pei-zhi"，CNN 可用时为纯英文） */
    public String resolveRestEndpointPath(String procEntityId, String explicitEncode, String zhLabel) {
        SanitizedLabel sanitized = selectTierInput(procEntityId, explicitEncode, zhLabel, null);
        List<String> words = resolveWords("REST:" + procEntityId, NamingTargetKind.MODEL_ARTIFACT,
                sanitized.coreChineseOrEnText());
        return "/" + String.join("-", words).toLowerCase(Locale.ROOT);
    }

    public String resolveFieldName(String ownerTypeId, String fieldEntityId, String explicitEncode,
                                   String zhLabel, String alias, boolean isBoolean) {
        String scope = "FIELD_" + ownerTypeId;
        String lockKey = scope + ":" + fieldEntityId;
        if (lockTable.isLocked(lockKey)) {
            return lockTable.getLocked(lockKey).orElseThrow();
        }
        String strippedZh = (isBoolean && zhLabel != null && zhLabel.startsWith("是否") && zhLabel.length() > 2)
                ? zhLabel.substring(2)
                : zhLabel;
        SanitizedLabel sanitized = selectTierInput(fieldEntityId, explicitEncode, strippedZh, alias);
        List<String> words = resolveWords(lockKey, isBoolean ? NamingTargetKind.FIELD_BOOLEAN : NamingTargetKind.FIELD_STANDARD,
                sanitized.coreChineseOrEnText());
        String base = AlibabaScopeSymbolGuard.formatLowerCamelMember(words, sanitized.trailingNumberToken(), isBoolean);
        String unique = deduplicateInScope(scope, base);
        lockTable.lockIfAbsent(lockKey, unique);
        return unique;
    }

    /**
     * Tier 3 大模型异步预译回填（严格遵守 NP-NAM-001 第 4 条：只作用于尚未写进锁文件的符号，已锁定符号绝不改名！）
     */
    public boolean backfillFromAsyncLlm(String entityId, String scope, String suffixOrEmpty, List<String> translatedEnglishWords) {
        String lockKey = suffixOrEmpty == null || suffixOrEmpty.isEmpty()
                ? scope + ":" + entityId
                : scope + ":" + entityId + ":" + suffixOrEmpty;
        if (lockTable.isLocked(lockKey)) {
            return false; // 已锁定符号拒绝覆盖，100% 保证稳定性
        }
        NamingTargetKind kind = scope.startsWith("FIELD_") ? NamingTargetKind.FIELD_STANDARD : NamingTargetKind.CLASS_ENTITY;
        List<String> words = EnglishIdentifierPostProcessor.toWords(String.join(" ", translatedEnglishWords), kind);
        preTranslatedCache.put(lockKey, words);
        return true;
    }

    /**
     * 枚举状态项 / 定值常量名解析（全大写下划线蛇形，非法时确定性回退并带序号消歧）
     */
    public String resolveEnumConstant(String zhLabel, int fallbackIdx) {
        SanitizedLabel sanitized = IdentifierSanitizer.sanitize(zhLabel, null);
        String cacheKey = "ENUM:" + zhLabel + ":" + fallbackIdx;
        List<String> words = resolveWords(cacheKey, NamingTargetKind.ENUM_CONSTANT, sanitized.coreChineseOrEnText());
        return AlibabaScopeSymbolGuard.formatUpperSnakeConstant(words, fallbackIdx > 0 ? String.valueOf(fallbackIdx + 1) : "");
    }

    private SanitizedLabel selectTierInput(String entityId, String explicitEncode, String zhLabel, String alias) {
        // Tier 1（code5.html 3.5 收割）：ExplicitEncodeClassifier 统一鉴别——手写规范英文放行，
        // 平台自动拼音缩写码（dxlx1/gccy1/znsczzjhznt1/wb12 等）全量回落 Tier 2~4 分词管线。
        // 替换原四前缀黑名单正则（挡不住 znsczzjhznt1 这类无前缀拼音串）。
        if (ExplicitEncodeClassifier.isGenuineUserEnglishEncode(explicitEncode)) {
            return IdentifierSanitizer.sanitize(explicitEncode, alias);
        }
        return IdentifierSanitizer.sanitize(zhLabel, alias);
    }

    private List<String> resolveWords(String cacheKey, NamingTargetKind kind, String cleanedText) {
        if (preTranslatedCache.containsKey(cacheKey)) {
            return preTranslatedCache.get(cacheKey);
        }
        List<String> glossaryWords = tokenizer.translateByGlossary(cleanedText).orElse(null);
        if (glossaryWords != null) {
            return glossaryWords;
        }
        if (translator.isAvailable()) {
            String phrase = translator.translateToEnglishPhrase(cleanedText, kind, null);
            if (phrase != null && !phrase.isBlank()) {
                try {
                    List<String> translatedWords = EnglishIdentifierPostProcessor.toWords(phrase, kind);
                    preTranslatedCache.put(cacheKey, translatedWords);
                    return translatedWords;
                } catch (IllegalArgumentException ignored) {
                    // 翻译输出含残留中文或非法词元：不抛异常中断出码，自动滑落 Tier 4 拼音兜底
                }
            }
        }
        if (strictEnglish && CONTAINS_CJK.matcher(cleanedText).find()) {
            throw new IllegalStateException("中文命名未完成英文翻译，严格模式禁止拼音回退: " + cleanedText);
        }
        return tokenizer.tokenize(cleanedText);
    }

    public record PrefetchItem(String lockKey, String sourceText, NamingTargetKind targetKind, String domainHint) {
    }

    public int prefetchTranslations(List<PrefetchItem> items) {
        Map<String, PrefetchItem> pending = new LinkedHashMap<>();
        for (PrefetchItem item : items) {
            if (lockTable.isLocked(item.lockKey()) || preTranslatedCache.containsKey(item.lockKey())
                    || tokenizer.translateByGlossary(item.sourceText()).isPresent()) {
                continue;
            }
            pending.putIfAbsent(item.lockKey(), item);
        }
        if (pending.isEmpty() || !translator.isAvailable()) {
            return 0;
        }
        List<IdentifierTranslator.TranslationItem> batch = pending.values().stream()
                .map(item -> new IdentifierTranslator.TranslationItem(
                        item.lockKey(), item.sourceText(), item.targetKind(), item.domainHint()))
                .toList();
        Map<String, String> translated = translator.translateBatch(batch);
        int added = 0;
        for (PrefetchItem item : pending.values()) {
            String phrase = translated.get(item.lockKey());
            if (phrase != null && !phrase.isBlank()) {
                preTranslatedCache.put(item.lockKey(),
                        EnglishIdentifierPostProcessor.toWords(phrase, item.targetKind()));
                added++;
            }
        }
        return added;
    }

    private String deduplicateInScope(String scope, String baseCandidate) {
        String candidate = baseCandidate;
        int seq = 2;
        while (lockTable.containsSymbolInScope(scope, candidate)) {
            candidate = baseCandidate + seq++;
        }
        return candidate;
    }
}
