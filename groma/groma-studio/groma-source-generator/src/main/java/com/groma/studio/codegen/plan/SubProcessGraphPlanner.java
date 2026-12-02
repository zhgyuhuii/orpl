package com.groma.studio.codegen.plan;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * 子过程编排图拓扑与锚点门控编译器（1202-6 P07/P09 收割）：
 * <ul>
 *   <li>同时纳入显式调用边（edge-invocation）与隐式数据流依赖
 *       （P1 --out-influence→ Obj --in-influence→ P2），消除无显式 firstStart 时
 *       把下游读取节点误判为零入度并行入口的乱序隐患（VAL-004）；</li>
 *   <li>纯环图（如 A→B→A 全部节点入度 ≥ 1）兜底取画布首节点作为唯一循环头，
 *       与 {@link CfgMethodBodyEmitter} 的过程内回边识别互补（过程间 vs 过程内）；</li>
 *   <li>{@link EdgeSpec#sourcePortId} 非空表示《标准-1117》表40第6行：
 *       从输出锚点引出的条件调用，生成端据此产出锚点输出条件门控判断。</li>
 * </ul>
 */
public final class SubProcessGraphPlanner {

    private SubProcessGraphPlanner() {
    }

    /**
     * 编排边规格。
     *
     * @param edgeId           画布连线 id
     * @param sourceProcessId  源子过程 id
     * @param sourcePortId     非空 = 锚点端口（条件调用）；null/空 = 普通调用边
     * @param targetProcessId  目标子过程 id
     * @param conditionExpr    线上逻辑判断表达式（如 "== true"、"> 0"），可空
     */
    public record EdgeSpec(String edgeId, String sourceProcessId, String sourcePortId,
                           String targetProcessId, String conditionExpr) {
    }

    /**
     * 入口节点推断：显式 firstStart 优先；否则按「调用前驱 + 同作用域数据流前驱」统计入度，
     * 零入度者为入口；纯环图兜底取画布首节点。
     *
     * @param processIds         全部子过程 id（画布顺序，LinkedHashMap 语义依赖此序）
     * @param invocationEdges    显式调用边集合
     * @param objectWriters      objectCellId → 写入该对象的子过程集合
     * @param objectReaders      objectCellId → 读取该对象的子过程集合
     * @param explicitFirstStarts 画布显式 firstStart 集合
     * @return 入口节点列表（画布顺序）
     */
    public static List<String> inferEntryNodesWithDataflow(
            Set<String> processIds,
            List<EdgeSpec> invocationEdges,
            Map<String, Set<String>> objectWriters,
            Map<String, Set<String>> objectReaders,
            Set<String> explicitFirstStarts) {
        if (explicitFirstStarts != null && !explicitFirstStarts.isEmpty()) {
            return new ArrayList<>(explicitFirstStarts);
        }
        Map<String, Integer> inDegree = new LinkedHashMap<>();
        for (String id : processIds) {
            inDegree.put(id, 0);
        }
        // 1. 显式调用边：自环（回边重入）不计入前驱入度
        if (invocationEdges != null) {
            for (EdgeSpec inv : invocationEdges) {
                if (!Objects.equals(inv.sourceProcessId(), inv.targetProcessId())) {
                    inDegree.computeIfPresent(inv.targetProcessId(), (k, v) -> v + 1);
                }
            }
        }
        // 2. 隐式数据流依赖：同一对象的 writer → reader 连边（消除下游读取节点的假零入度）
        if (objectWriters != null && objectReaders != null) {
            for (var entry : objectWriters.entrySet()) {
                Set<String> readers = objectReaders.getOrDefault(entry.getKey(), Set.of());
                for (String w : entry.getValue()) {
                    for (String r : readers) {
                        if (!Objects.equals(w, r)) {
                            inDegree.computeIfPresent(r, (k, v) -> v + 1);
                        }
                    }
                }
            }
        }
        List<String> entries = new ArrayList<>();
        for (var e : inDegree.entrySet()) {
            if (e.getValue() == 0) {
                entries.add(e.getKey());
            }
        }
        // 3. 纯环图兜底：全部节点入度 ≥ 1 时取画布首节点作为唯一循环头
        if (entries.isEmpty() && !processIds.isEmpty()) {
            entries.add(processIds.iterator().next());
        }
        return entries;
    }

    /** 锚点门控判定：source.port 非空的边是条件调用，生成端须产出门控 if */
    public static boolean isAnchorGatedInvocation(EdgeSpec edge) {
        return edge != null && edge.sourcePortId() != null && !edge.sourcePortId().isBlank();
    }
}
