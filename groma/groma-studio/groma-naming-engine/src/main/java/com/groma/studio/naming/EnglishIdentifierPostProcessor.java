package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;

import javax.lang.model.SourceVersion;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class EnglishIdentifierPostProcessor {

    private static final Pattern CONTAINS_CJK = Pattern.compile("[\\u3400-\\u4DBF\\u4E00-\\u9FFF]");
    private static final Pattern TOKEN_SPLITTER = Pattern.compile("[A-Za-z]+|[0-9]+");
    private static final Set<String> STOP_WORDS = Set.of(
            "a", "an", "the", "of", "for", "in", "on", "at", "by", "as",
            "is", "are", "was", "were", "be", "been", "being",
            "do", "does", "did", "has", "have", "had",
            "whether", "if", "that", "this", "these", "those", "it", "its",
            "their", "our", "your", "my", "please", "theirs");
    private static final Map<String, String> CONCISE_REWRITES = Map.ofEntries(
            Map.entry("information", "info"),
            Map.entry("configuration", "config"),
            Map.entry("identification", "id"),
            Map.entry("identifier", "id"),
            Map.entry("number", "num"),
            Map.entry("maximum", "max"),
            Map.entry("minimum", "min"),
            Map.entry("average", "avg"),
            Map.entry("statistics", "stats"),
            Map.entry("calculate", "compute"),
            Map.entry("calculation", "computation"),
            Map.entry("judgement", "judge"),
            Map.entry("judgment", "judge"),
            Map.entry("repository", "repo"),
            Map.entry("synchronize", "sync"),
            Map.entry("synchronization", "sync"));
    private static final int MAX_IDENTIFIER_TOKENS = 6;

    private EnglishIdentifierPostProcessor() {
    }

    public static List<String> toWords(String rawEnglishPhrase, NamingTargetKind kind) {
        if (rawEnglishPhrase == null || rawEnglishPhrase.isBlank()) {
            throw new IllegalArgumentException("翻译结果为空，禁止回退拼音命名");
        }
        if (CONTAINS_CJK.matcher(rawEnglishPhrase).find()) {
            throw new IllegalArgumentException("翻译结果仍残留中文字符: " + rawEnglishPhrase);
        }
        String normalized = Normalizer.normalize(rawEnglishPhrase, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "");
        String expanded = normalized.replaceAll("([a-z0-9])([A-Z])", "$1 $2");
        Matcher matcher = TOKEN_SPLITTER.matcher(expanded);
        List<String> rawTokens = new ArrayList<>();
        while (matcher.find()) {
            rawTokens.add(matcher.group().toLowerCase(Locale.ROOT));
        }
        List<String> words = new ArrayList<>();
        for (int i = 0; i < rawTokens.size(); i++) {
            String token = rawTokens.get(i);
            if (i == 0 && kind == NamingTargetKind.METHOD_NAME
                    && ("is".equals(token) || "has".equals(token) || "can".equals(token))) {
                words.add(token);
                continue;
            }
            if (STOP_WORDS.contains(token)) {
                continue;
            }
            if ((i == 0 || i == rawTokens.size() - 1)
                    && ("to".equals(token) || "from".equals(token) || "with".equals(token) || "into".equals(token))) {
                continue;
            }
            String concise = CONCISE_REWRITES.getOrDefault(token, token);
            if (words.isEmpty() || !words.get(words.size() - 1).equals(concise)) {
                words.add(concise);
            }
        }
        if (kind == NamingTargetKind.FIELD_BOOLEAN && words.size() > 1 && "is".equals(words.get(0))) {
            words.remove(0);
        }
        if (words.isEmpty()) {
            throw new IllegalArgumentException("纯化后无有效英文词元: " + rawEnglishPhrase);
        }
        if (words.size() > MAX_IDENTIFIER_TOKENS) {
            return List.copyOf(words.subList(0, MAX_IDENTIFIER_TOKENS));
        }
        return List.copyOf(words);
    }

    public static String toJavaIdentifier(String rawEnglishPhrase, NamingTargetKind kind) {
        List<String> words = toWords(rawEnglishPhrase, kind);
        if (Character.isDigit(words.get(0).charAt(0))) {
            words = new ArrayList<>(words);
            words.add(0, switch (kind) {
                case PROCESS_TASK -> "step";
                case CLASS_ENTITY -> "scene";
                case ENUM_CONSTANT -> "code";
                default -> "item";
            });
        }
        String identifier = switch (kind) {
            case MODEL_ARTIFACT -> String.join("-", words);
            case PACKAGE_SEGMENT -> String.join("", words);
            case ENUM_CONSTANT -> String.join("_", words).toUpperCase(Locale.ROOT);
            case CLASS_ENTITY, PROCESS_TASK -> pascalCase(words);
            case FIELD_STANDARD, FIELD_BOOLEAN, METHOD_NAME -> camelCase(words);
        };
        if (kind != NamingTargetKind.MODEL_ARTIFACT && SourceVersion.isKeyword(identifier.toLowerCase(Locale.ROOT))) {
            identifier = switch (kind) {
                case CLASS_ENTITY, PROCESS_TASK -> capitalize(identifier) + "Model";
                case ENUM_CONSTANT -> identifier + "_CONST";
                default -> identifier + "Value";
            };
        }
        return identifier;
    }

    private static String pascalCase(List<String> words) {
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(capitalize(word));
        }
        return result.toString();
    }

    private static String camelCase(List<String> words) {
        StringBuilder result = new StringBuilder(words.get(0));
        for (int i = 1; i < words.size(); i++) {
            result.append(capitalize(words.get(i)));
        }
        return result.toString();
    }

    private static String capitalize(String value) {
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }
}
