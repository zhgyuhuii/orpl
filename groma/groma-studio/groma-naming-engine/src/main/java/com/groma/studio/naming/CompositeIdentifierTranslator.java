package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;
import com.groma.studio.naming.IdentifierTranslator.TranslationItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class CompositeIdentifierTranslator implements IdentifierTranslator {

    private static final Logger LOG = Logger.getLogger(CompositeIdentifierTranslator.class.getName());

    private final List<IdentifierTranslator> translators;

    public CompositeIdentifierTranslator(List<IdentifierTranslator> translators) {
        this.translators = translators == null ? List.of() : List.copyOf(translators);
    }

    @Override
    public boolean isAvailable() {
        return translators.stream().anyMatch(IdentifierTranslator::isAvailable);
    }

    @Override
    public String providerName() {
        return "composite:" + translators.stream().map(IdentifierTranslator::providerName).reduce((a, b) -> a + "," + b).orElse("empty");
    }

    @Override
    public String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint) {
        for (IdentifierTranslator translator : translators) {
            if (!translator.isAvailable()) {
                continue;
            }
            try {
                String phrase = translator.translateToEnglishPhrase(chineseText, kind, domainHint);
                if (phrase != null && !phrase.isBlank()) {
                    return normalize(phrase, kind);
                }
            } catch (RuntimeException ex) {
                LOG.log(Level.WARNING, "翻译器 " + translator.providerName() + " 处理失败: " + ex.getMessage());
            }
        }
        return "";
    }

    @Override
    public Map<String, String> translateBatch(List<TranslationItem> items) {
        Map<String, String> translated = new LinkedHashMap<>();
        if (items == null || items.isEmpty()) {
            return translated;
        }
        List<TranslationItem> remaining = new ArrayList<>(items);
        for (IdentifierTranslator translator : translators) {
            if (remaining.isEmpty()) {
                break;
            }
            if (!translator.isAvailable()) {
                continue;
            }
            Map<String, String> batch;
            try {
                batch = translator.translateBatch(List.copyOf(remaining));
            } catch (RuntimeException ex) {
                LOG.log(Level.WARNING, "翻译器 " + translator.providerName() + " 批量处理失败: " + ex.getMessage());
                continue;
            }
            List<TranslationItem> unresolved = new ArrayList<>();
            if (batch == null) {
                continue;
            }
            for (TranslationItem item : remaining) {
                String phrase = batch.get(item.key());
                if (phrase == null || phrase.isBlank()) {
                    unresolved.add(item);
                    continue;
                }
                try {
                    translated.put(item.key(), normalize(phrase, item.targetKind()));
                } catch (IllegalArgumentException ex) {
                    unresolved.add(item);
                }
            }
            remaining = unresolved;
        }
        return Collections.unmodifiableMap(new LinkedHashMap<>(translated));
    }

    @Override
    public void close() {
        for (IdentifierTranslator translator : translators) {
            try {
                translator.close();
            } catch (RuntimeException ex) {
                LOG.log(Level.WARNING, "关闭翻译器 " + translator.providerName() + " 失败: " + ex.getMessage());
            }
        }
    }

    private static String normalize(String phrase, NamingTargetKind kind) {
        return String.join(" ", EnglishIdentifierPostProcessor.toWords(phrase, kind));
    }
}
