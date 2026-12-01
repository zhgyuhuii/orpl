package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 四级确定性命名总门面（Tier 1 显式英文 -> Tier 2 词典分词 -> Tier 3 可插拔英文翻译/异步预译 -> Tier 4 音节兜底）。
 * 配置翻译器时默认启用严格英文模式；旧两参数构造保持兼容。
 */
public final class DeterministicNamingFacade {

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

    public String resolveEntityClassName(String entityId, String explicitEncode, String zhLabel, String suffix) {
        String scope = "CLASS";
        String lockKey = scope + ":" + entityId + ":" + suffix;
        if (lockTable.isLocked(lockKey)) {
            return lockTable.getLocked(lockKey).orElseThrow();
        }
        SanitizedLabel sanitized = selectTierInput(entityId, explicitEncode, zhLabel, null);
        List<String> words = resolveWords(lockKey, NamingTargetKind.CLASS_ENTITY, sanitized.coreChineseOrEnText());
        String base = AlibabaScopeSymbolGuard.formatUpperCamelClass(words, sanitized.trailingNumberToken(), suffix);
        String unique = deduplicateInScope(scope, base);
        lockTable.lockIfAbsent(lockKey, unique);
        return unique;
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
                List<String> translatedWords = EnglishIdentifierPostProcessor.toWords(phrase, kind);
                preTranslatedCache.put(cacheKey, translatedWords);
                return translatedWords;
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
