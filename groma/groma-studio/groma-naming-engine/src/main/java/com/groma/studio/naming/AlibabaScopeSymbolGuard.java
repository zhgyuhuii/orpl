package com.groma.studio.naming;

import javax.lang.model.SourceVersion;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * 阿里巴巴 Java 开发手册标识符格式化与作用域冲突守卫（规避 67 个关键字、Object 方法及 POJO 布尔 is 前缀陷阱）
 */
public final class AlibabaScopeSymbolGuard {

    private static final Set<String> OBJECT_METHOD_NAMES = Set.of(
            "getclass", "hashcode", "equals", "clone", "tostring", "notify", "notifyall", "wait", "finalize"
    );

    private AlibabaScopeSymbolGuard() {
    }

    public static String formatUpperCamelClass(List<String> words, String trailingNum, String requiredSuffix) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0)))
                  .append(w.substring(1).toLowerCase(Locale.ROOT));
            }
        }
        if (trailingNum != null && !trailingNum.isEmpty()) {
            sb.append(trailingNum);
        }
        if (sb.isEmpty() || Character.isDigit(sb.charAt(0))) {
            sb.insert(0, "Groma");
        }
        String suffix = requiredSuffix == null ? "" : requiredSuffix;
        if (!suffix.isEmpty() && !sb.toString().endsWith(suffix)) {
            sb.append(suffix);
        }
        return guardKeyword(sb.toString(), "Model");
    }

    /**
     * 词尾重复消除（1202-1 收割，znchyy 真机实证"智能筹划应用场景"→SmartPlanningAppSceneSceneController）：
     * 传入**不含后缀**的纯基础名——基础名尾词与后缀首词重复（"场景"被词典译为 Scene 进基础名，
     * 后缀 SceneController 又自带 Scene）时删除基础名尾词再拼接：
     * {@code DefaultScene + SceneController → DefaultSceneController}、
     * {@code SmartPlanningAppScene + SceneController → SmartPlanningAppSceneController}。
     * Scene+WorldContext 等无重复形态与 Scene1+SceneController（尾词为数字）不受影响。
     */
    public static String mergeTailOverlap(String pascalBase, String suffix) {
        if (suffix == null || suffix.isEmpty()) {
            return pascalBase;
        }
        String[] baseWords = splitCamelWords(pascalBase);
        String[] suffixWords = splitCamelWords(suffix);
        if (baseWords.length >= 1 && suffixWords.length >= 1
                && baseWords[baseWords.length - 1].equalsIgnoreCase(suffixWords[0])) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < baseWords.length - 1; i++) {
                sb.append(baseWords[i]);
            }
            for (String w : suffixWords) {
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1).toLowerCase(Locale.ROOT));
            }
            return sb.toString();
        }
        return pascalBase + suffix;
    }

    private static String[] splitCamelWords(String pascal) {
        return pascal.replaceAll("([a-z0-9])([A-Z])", "$1 $2").split(" ");
    }

    public static String formatLowerCamelMember(List<String> rawWords, String trailingNum, boolean isPojoBooleanField) {
        List<String> words = new ArrayList<>(rawWords);
        // 阿里巴巴 Java 手册强制规定：POJO 布尔类型变量严禁加 is 前缀！
        if (isPojoBooleanField && words.size() > 1 && "is".equalsIgnoreCase(words.get(0))) {
            words.remove(0);
        }
        if (words.isEmpty()) {
            words.add("value");
        }
        StringBuilder sb = new StringBuilder(words.get(0).toLowerCase(Locale.ROOT));
        for (int i = 1; i < words.size(); i++) {
            String w = words.get(i);
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0)))
                  .append(w.substring(1).toLowerCase(Locale.ROOT));
            }
        }
        if (trailingNum != null && !trailingNum.isEmpty()) {
            sb.append(trailingNum);
        }
        if (Character.isDigit(sb.charAt(0))) {
            sb.insert(0, "field");
        }
        return guardKeyword(sb.toString(), "Val");
    }

    public static String formatUpperSnakeConstant(List<String> words, String trailingNum) {
        String joined = String.join("_", words).toUpperCase(Locale.ROOT);
        if (trailingNum != null && !trailingNum.isEmpty()) {
            joined = joined + "_" + trailingNum;
        }
        if (joined.isEmpty() || Character.isDigit(joined.charAt(0))) {
            joined = "CONST_" + joined;
        }
        return guardKeyword(joined, "_CONST");
    }

    private static String guardKeyword(String candidate, String safeSuffix) {
        if (!SourceVersion.isIdentifier(candidate)
                || SourceVersion.isKeyword(candidate)
                || OBJECT_METHOD_NAMES.contains(candidate.toLowerCase(Locale.ROOT))) {
            return candidate + safeSuffix;
        }
        return candidate;
    }
}
