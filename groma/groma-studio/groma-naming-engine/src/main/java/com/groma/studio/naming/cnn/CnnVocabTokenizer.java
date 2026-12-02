package com.groma.studio.naming.cnn;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * ConvS2Seq 卷积翻译模型双语词表与角色前缀编码器（适配 Jackson 3.x，1201-1.html 收割）。
 * <p>
 * 将命名目标类型（实体 / 接口 / 方法 / 普通属性 / 布尔属性 / 枚举）编码为源序列首部控制 Token，
 * 使同一中文词在不同代码元素上产出正确词性（如"巡航扫描"在实体上译为 cruise scan、
 * 在方法上译为 execute cruise scan、在布尔属性上译为 faulted）。
 */
public final class CnnVocabTokenizer {

    private final Map<String, Long> srcTokenToId;
    private final Map<Long, String> tgtIdToToken;
    private final long padId;
    private final long unkId;
    private final long bosId;
    private final long eosId;
    private final int maxSrcLen;
    private final int maxTgtLen;

    private CnnVocabTokenizer(
            Map<String, Long> srcTokenToId,
            Map<Long, String> tgtIdToToken,
            long padId, long unkId, long bosId, long eosId,
            int maxSrcLen, int maxTgtLen) {
        this.srcTokenToId = Map.copyOf(srcTokenToId);
        this.tgtIdToToken = Map.copyOf(tgtIdToToken);
        this.padId = padId;
        this.unkId = unkId;
        this.bosId = bosId;
        this.eosId = eosId;
        this.maxSrcLen = maxSrcLen;
        this.maxTgtLen = maxTgtLen;
    }

    public static CnnVocabTokenizer load(Path vocabJsonPath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(Files.readAllBytes(vocabJsonPath));
        Map<String, Long> srcMap = new HashMap<>();
        root.path("src_vocab").properties().forEach(e -> srcMap.put(e.getKey(), e.getValue().asLong()));
        Map<Long, String> tgtReverseMap = new HashMap<>();
        root.path("tgt_vocab").properties().forEach(e -> tgtReverseMap.put(e.getValue().asLong(), e.getKey()));
        if (srcMap.isEmpty() || tgtReverseMap.isEmpty()) {
            throw new IOException("vocab.json 词表为空或格式非法");
        }
        long pad = root.path("pad_id").asLong(0L);
        long unk = root.path("unk_id").asLong(1L);
        long bos = root.path("bos_id").asLong(2L);
        long eos = root.path("eos_id").asLong(3L);
        int maxSrc = root.path("max_src_len").asInt(32);
        int maxTgt = root.path("max_tgt_len").asInt(12);
        return new CnnVocabTokenizer(srcMap, tgtReverseMap, pad, unk, bos, eos, maxSrc, maxTgt);
    }

    /**
     * 将中文清洗标签编码为 [ROLE_TOKEN, token_1, ..., EOS] 张量行。
     * <p>
     * 1202-1 收割（CNN 跨领域幻觉熔断的数据面）：同时统计未登录（UNK）命中情况——
     * 源序列含任一 UNK 即说明本词超出了模型词表覆盖（如第四领域的军事筹划词），
     * 小样本卷积模型对 OOV 输入会强行输出训练集高频词根（跨领域幻觉类名），
     * 调用方须熔断回退词典/拼音。
     */
    public record EncodeResult(long[] tokenIds, int unkCount) {
        public boolean hasOutOfVocabulary() {
            return unkCount > 0;
        }
    }

    public EncodeResult encodeSourceWithStats(String chineseText, NamingTargetKind kind) {
        long[] ids = encodeSource(chineseText, kind);
        int unk = 0;
        for (long id : ids) {
            if (id == unkId) {
                unk++;
            }
        }
        return new EncodeResult(ids, unk);
    }

    /**
     * 将中文清洗标签编码为 [ROLE_TOKEN, token_1, ..., EOS] 张量行
     */
    public long[] encodeSource(String chineseText, NamingTargetKind kind) {
        List<Long> ids = new ArrayList<>(maxSrcLen);
        String roleToken = switch (kind) {
            case CLASS_ENTITY, MODEL_ARTIFACT, PACKAGE_SEGMENT -> "<role:entity>";
            case PROCESS_TASK, METHOD_NAME -> "<role:method>";
            case FIELD_BOOLEAN -> "<role:bool>";
            case FIELD_STANDARD -> "<role:field>";
            case ENUM_CONSTANT -> "<role:enum>";
        };
        ids.add(srcTokenToId.getOrDefault(roleToken, bosId));
        String trimmed = chineseText == null ? "" : chineseText.trim();
        int i = 0;
        while (i < trimmed.length() && ids.size() < maxSrcLen - 1) {
            char ch = trimmed.charAt(i);
            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }
            // 英文/数字连续子串整体查词表或小写保留，汉字逐字编码
            if (ch < 128 && Character.isLetterOrDigit(ch)) {
                int j = i + 1;
                while (j < trimmed.length() && trimmed.charAt(j) < 128
                        && Character.isLetterOrDigit(trimmed.charAt(j))) {
                    j++;
                }
                String word = trimmed.substring(i, j).toLowerCase(Locale.ROOT);
                ids.add(srcTokenToId.getOrDefault(word, unkId));
                i = j;
            } else {
                ids.add(srcTokenToId.getOrDefault(String.valueOf(ch), unkId));
                i++;
            }
        }
        ids.add(eosId);
        long[] arr = new long[ids.size()];
        for (int k = 0; k < ids.size(); k++) {
            arr[k] = ids.get(k);
        }
        return arr;
    }

    /**
     * 将解码器产出的英文词元 / BPE 子词序列拼接还原为标准英文短语
     */
    public String decodeTarget(List<Long> tokenIds) {
        StringBuilder sb = new StringBuilder();
        for (Long id : tokenIds) {
            if (id == bosId || id == padId) {
                continue;
            }
            if (id == eosId) {
                break;
            }
            String piece = tgtIdToToken.getOrDefault(id, "");
            if (piece.isEmpty() || piece.startsWith("<")) {
                continue;
            }
            // 兼容 ## / ▁ 子词拼接标记与整词空格拼接
            if (piece.startsWith("##")) {
                sb.append(piece.substring(2));
            } else {
                if (!sb.isEmpty()) {
                    sb.append(' ');
                }
                sb.append(piece.replace("▁", ""));
            }
        }
        return sb.toString().trim();
    }

    public long bosId() {
        return bosId;
    }

    public long eosId() {
        return eosId;
    }

    public int maxTgtLen() {
        return maxTgtLen;
    }
}
