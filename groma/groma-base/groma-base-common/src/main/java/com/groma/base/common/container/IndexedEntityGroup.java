package com.groma.base.common.container;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 有序实例组容器（1202-6 P10 收割）：画布 ARRAY-ELEMENT 成员的按标识取元素语义件。
 * <p>
 * 对应 yjjcty-b_2.json defineView_0148a727...「5号线途径区间」1#~4# 形态，同时兼容：
 * </p>
 * <ul>
 *   <li>按画布显式「编号」属性取元素（"1"、"2"、"3"、"4" —— 1-based 为主口径）；</li>
 *   <li>按画布「标签」文本取元素；</li>
 *   <li>「遍历集合 → 转为对象组 → 按标识取元素」中 0-based 整数下标兜底
 *       （建模循环标识从 0 递增至 length-1 时安全命中）。</li>
 * </ul>
 * 与内置工具过程「按标识取元素」（80d7de720aeb45a996cc056ffb88055c）对齐：
 * 显式编号键与标签键优先，整数下标兜底，未命中返回 null 而非抛错（与语言标准一致）。
 *
 * @param <T> 组成员类型（命名实例，由生成端强类型化）
 */
public final class IndexedEntityGroup<T> {

    /** 有序槽位：编号序号 + 画布标签 + 成员引用 */
    public record ArraySlot<T>(int serialNo, String label, T member) {
    }

    private final List<ArraySlot<T>> orderedSlots = new ArrayList<>(8);
    private final Map<String, T> byKeyMap = new LinkedHashMap<>(8);

    /** 登记一个 ARRAY-ELEMENT 成员（登记后按编号升序保持槽位有序） */
    public void registerArrayElement(int serialNo, String label, T member) {
        orderedSlots.add(new ArraySlot<>(serialNo, label, member));
        orderedSlots.sort(Comparator.comparingInt(ArraySlot::serialNo));
        byKeyMap.put(String.valueOf(serialNo), member);
        if (label != null && !label.isBlank()) {
            byKeyMap.put(label, member);
        }
    }

    /** 对应 SETTING-MEMBER「长度」（b57f2b51d19f4862953f64bf95d685c2） */
    public int getLength() {
        return orderedSlots.size();
    }

    /**
     * 按标识取元素：优先显式编号键（如 1#..4# 的 "1".."4"）与标签键，其次 0-based 下标兜底。
     *
     * @param identifier 编号字符串 / 标签 / 整数下标（String.valueOf 归一后查键）
     * @return 命中成员；未命中返回 null
     */
    public T getByIdentifier(Object identifier) {
        if (identifier == null || orderedSlots.isEmpty()) {
            return null;
        }
        String key = String.valueOf(identifier).trim();
        T direct = byKeyMap.get(key);
        if (direct != null) {
            return direct;
        }
        if (identifier instanceof Number num) {
            int idx = num.intValue();
            if (idx >= 0 && idx < orderedSlots.size()) {
                return orderedSlots.get(idx).member();
            }
        }
        return null;
    }

    /** 按编号升序返回全部成员快照 */
    public List<T> members() {
        List<T> list = new ArrayList<>(orderedSlots.size());
        for (ArraySlot<T> slot : orderedSlots) {
            list.add(slot.member());
        }
        return list;
    }
}
