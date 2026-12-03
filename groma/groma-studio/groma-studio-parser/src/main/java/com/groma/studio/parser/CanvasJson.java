package com.groma.studio.parser;

import tools.jackson.databind.JsonNode;

import java.security.MessageDigest;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.Set;

/**
 * 画布 JSON 访问与画布常量层（1202-7 架构收割：parser 拆分阶段 1）——
 * 语料双流合并解析的全部低层 JSON 访问器与画布语义常量从解析编排类中剥离，
 * 供解析编排器（AbModelWorker）与各职责协作类共用；行为与拆分前逐字节一致。
 */
final class CanvasJson {

    private CanvasJson() {
    }

    static final Set<String> PROCESS_CELL_TYPES = Set.of("PROCESS", "TEMPLATE-PROCESS", "INDEPENDENT-PROCESS");
    /** 画布默认占位过程名（类过程3 / 过程成员1 / 关联对象2 等，允许夹空格）；命名回退 purpose 见 effectiveProcessLabel */
    /** 画布端口装饰文案黑名单（portName 回退 args.text 的产物；同名互相覆盖 → 按端口序回退 a/b/c） */
    static final java.util.Set<String> ARG_NAME_BLOCKLIST =
            java.util.Set.of("非空输入影响", "非空输出影响", "输入影响", "输出影响",
                    "非空双向影响关系", "双向影响关系");
    static final java.util.regex.Pattern PLACEHOLDER_PROCESS_LABEL =
            java.util.regex.Pattern.compile("^(过程|类过程|过程成员|独立过程|对象|关联对象)\\s*\\d*$");
    /** 画布内置工具库目录（这些目录下的 TYPE / PROCESS 不进入业务模型） */
    static final Set<String> BUILTIN_TOOL_TOPS = Set.of("工具过程", "集合内置过程", "展示视图组件", "工具对象");
    static final String SCENES_TOP = "运行场景";
    static final String TYPE_KIND = "TYPE";
    static final String SCENE_KIND = "SCENE";
    static final String ASSOCIATION_KIND = "ASSOCIATION";
    static final long DEFAULT_STEP_MS = 1000L;

    /** 画布节点排序：先行后列（行按 40px 网格取整），最后按 cell id，保证与文件内顺序无关的稳定排序 */
    static final Comparator<JsonNode> CELL_ORDER = Comparator
            .comparingDouble((JsonNode c) -> Math.round(doubleOf(c, "y", 0.0D) / 40.0D))
            .thenComparingDouble(c -> doubleOf(c, "x", 0.0D))
            .thenComparing(c -> text(c, "id"));

    /** 集合元素按元素序号（单元格 defaultValue）升序；没有序号时退回画布阅读顺序 */
    static final Comparator<JsonNode> ELEMENT_ORDER = Comparator
            .comparingDouble((JsonNode c) -> indexOfElement(c))
            .thenComparing(CELL_ORDER);

    static JsonNode field(JsonNode node, String name) {
        if (node == null || !node.isObject()) {
            return null;
        }
        JsonNode value = node.get(name);
        return (value == null || value.isMissingNode()) ? null : value;
    }

    static String text(JsonNode node, String name) {
        JsonNode value = field(node, name);
        if (value == null || value.isNull()) {
            return "";
        }
        if (value.isString()) {
            return value.stringValue().trim();
        }
        if (value.isNumber() || value.isBoolean()) {
            return value.asString().trim();
        }
        return "";
    }

    /** 主键为空时取回退键（跨组件 inherits 数组新版用 entityId、旧版用 id） */
    static String orFallback(String primary, String fallback) {
        return primary == null || primary.isBlank() ? (fallback == null ? "" : fallback) : primary;
    }

    static boolean flag(JsonNode node, String name) {
        JsonNode value = field(node, name);
        if (value == null || value.isNull()) {
            return false;
        }
        if (value.isBoolean()) {
            return value.booleanValue();
        }
        return "true".equalsIgnoreCase(value.asString().trim()) || "1".equals(value.asString().trim());
    }

    static double doubleOf(JsonNode node, String name, double fallback) {
        JsonNode value = field(node, name);
        if (value == null || value.isNull() || !value.isNumber()) {
            return fallback;
        }
        return value.doubleValue();
    }

    static long longOf(JsonNode node, String name, long fallback) {
        JsonNode value = field(node, name);
        if (value == null || value.isNull()) {
            return fallback;
        }
        if (value.isNumber()) {
            return value.longValue();
        }
        try {
            return Long.parseLong(value.asString().trim());
        } catch (RuntimeException ex) {
            return fallback;
        }
    }

    static Double nullableDouble(JsonNode node, String name) {
        JsonNode value = field(node, name);
        if (value == null || value.isNull()) {
            return null;
        }
        if (value.isNumber()) {
            return value.doubleValue();
        }
        try {
            return Double.parseDouble(value.asString().trim());
        } catch (RuntimeException ex) {
            return null;
        }
    }

    static String sha256Hex(byte[] data) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data));
        } catch (java.security.NoSuchAlgorithmException ex) {
            throw new IllegalStateException(ex);
        }
    }

    // ====================================================================================== 工作器

    /**
     * 单次解析的全部状态（保证解析器实例可重入、线程安全）

    /** 集合元素按单元格 defaultValue 里的元素序号（无数值时退回正无穷，交回画布阅读顺序兜底） */
    static double indexOfElement(JsonNode cell) {
        try {
            return Double.parseDouble(text(cell, "defaultValue").trim());
        } catch (RuntimeException ex) {
            return Double.POSITIVE_INFINITY;
        }
    }
}
