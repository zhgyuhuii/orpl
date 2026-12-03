package com.groma.base.common.container;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * IndexedEntityGroup 语义件单测（1202-6 P10）：
 * 1-based 编号键、标签键、0-based 整数下标兜底、有序快照与未命中 null 语义。
 */
class IndexedEntityGroupTest {

    @Test
    void explicitSerialKeysHitOneBased() {
        IndexedEntityGroup<String> group = new IndexedEntityGroup<>();
        group.registerArrayElement(1, "1#区间", "甲");
        group.registerArrayElement(2, "2#区间", "乙");
        group.registerArrayElement(3, "3#区间", "丙");
        group.registerArrayElement(4, "4#区间", "丁");
        Assertions.assertEquals("甲", group.getByIdentifier("1"));
        Assertions.assertEquals("丁", group.getByIdentifier("4"));
        Assertions.assertEquals(4, group.getLength());
    }

    @Test
    void labelKeysHitDirectly() {
        IndexedEntityGroup<String> group = new IndexedEntityGroup<>();
        group.registerArrayElement(1, "西直门", "S1");
        group.registerArrayElement(2, "车公庄", "S2");
        Assertions.assertEquals("S1", group.getByIdentifier("西直门"));
        Assertions.assertEquals("S2", group.getByIdentifier("车公庄"));
    }

    @Test
    void zeroBasedIntegerIndexFallback() {
        IndexedEntityGroup<String> group = new IndexedEntityGroup<>();
        group.registerArrayElement(1, null, "A");
        group.registerArrayElement(2, null, "B");
        group.registerArrayElement(3, null, "C");
        // 编号键已登记（"1".."3"）时整数优先按编号键命中：2 → 编号"2" → B
        Assertions.assertEquals("B", group.getByIdentifier(2));
        // 编号键未命中的整数（0、越界 9）才走 0-based 下标兜底
        Assertions.assertEquals("A", group.getByIdentifier(0));
        Assertions.assertNull(group.getByIdentifier(9));
        // 非整数键未命中安全返回 null
        Assertions.assertNull(group.getByIdentifier("不存在"));
        Assertions.assertNull(group.getByIdentifier(null));
    }

    @Test
    void membersKeepSerialAscendingOrder() {
        IndexedEntityGroup<String> group = new IndexedEntityGroup<>();
        group.registerArrayElement(3, "三", "C");
        group.registerArrayElement(1, "一", "A");
        group.registerArrayElement(2, "二", "B");
        Assertions.assertEquals(java.util.List.of("A", "B", "C"), group.members());
    }

    @Test
    void emptyGroupReturnsNullSafely() {
        IndexedEntityGroup<String> group = new IndexedEntityGroup<>();
        Assertions.assertEquals(0, group.getLength());
        Assertions.assertNull(group.getByIdentifier("1"));
        Assertions.assertTrue(group.members().isEmpty());
    }
}
