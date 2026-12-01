package com.groma.studio.naming;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public interface IdentifierTranslator extends AutoCloseable {

    enum NamingTargetKind {
        MODEL_ARTIFACT,
        PACKAGE_SEGMENT,
        CLASS_ENTITY,
        PROCESS_TASK,
        FIELD_STANDARD,
        FIELD_BOOLEAN,
        METHOD_NAME,
        ENUM_CONSTANT
    }

    record TranslationItem(String key, String sourceText, NamingTargetKind targetKind, String domainHint) {
    }

    default boolean isAvailable() {
        return true;
    }

    default String providerName() {
        return getClass().getSimpleName();
    }

    String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint);

    default Map<String, String> translateBatch(List<TranslationItem> items) {
        Map<String, String> translated = new LinkedHashMap<>();
        if (items == null) {
            return translated;
        }
        for (TranslationItem item : items) {
            String phrase = translateToEnglishPhrase(item.sourceText(), item.targetKind(), item.domainHint());
            if (phrase != null && !phrase.isBlank()) {
                translated.put(item.key(), phrase);
            }
        }
        return translated;
    }

    @Override
    default void close() {
    }
}
