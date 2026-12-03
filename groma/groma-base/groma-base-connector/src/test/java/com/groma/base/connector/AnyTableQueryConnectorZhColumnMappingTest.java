package com.groma.base.connector;

import com.groma.base.common.annotation.GromaMeta;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 受控查询中文列名实体映射回归（1202-7 挂账收割）：结果行按 @GromaMeta(zhName) 与字段名
 * 双键映射进实体；类型不兼容列容错跳过；基类字段参与映射（继承链直到 Object）。
 */
class AnyTableQueryConnectorZhColumnMappingTest {

    /** 模拟生成实体形态：双语元数据字段 + 基类字段 */
    public static class TopicEntity {
        @GromaMeta(id = "col_id", zhName = "专题ID", kind = "FIELD")
        private String topicId = "";

        @GromaMeta(id = "col_name", zhName = "专题名称", kind = "FIELD")
        private String topicName = "";

        @GromaMeta(id = "col_order", zhName = "顺序", kind = "FIELD")
        private long displayOrder = 0L;

        private String plainEnglish = "";

        public String getTopicId() {
            return topicId;
        }

        public String getTopicName() {
            return topicName;
        }

        public long getDisplayOrder() {
            return displayOrder;
        }

        public String getPlainEnglish() {
            return plainEnglish;
        }
    }

    @Test
    void rowsMapByZhNameAndFieldNameKeys() {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("专题ID", "T-001");
        row.put("专题名称", "防汛专题");
        row.put("顺序", 3);
        row.put("plainEnglish", "raw-value");
        row.put("未知列", "ignore-me");

        TopicEntity entity = AnyTableQueryConnector.mapRowToEntity(row, TopicEntity.class);
        Assertions.assertEquals("T-001", entity.getTopicId(), "中文列名按 @GromaMeta zhName 命中");
        Assertions.assertEquals("防汛专题", entity.getTopicName());
        Assertions.assertEquals(3L, entity.getDisplayOrder(), "整型值收窄进 long 字段");
        Assertions.assertEquals("raw-value", entity.getPlainEnglish(), "英文字段名同样参与映射");
    }

    @Test
    void incompatibleColumnTypeIsSkippedSilently() {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("专题名称", "合法文本");
        row.put("顺序", "不是数字"); // long 字段绑定脏形 → 容错跳过，字段保持默认
        row.put("专题ID", null); // 空值跳过

        TopicEntity entity = AnyTableQueryConnector.mapRowToEntity(row, TopicEntity.class);
        Assertions.assertEquals("合法文本", entity.getTopicName());
        Assertions.assertEquals(0L, entity.getDisplayOrder(), "脏形列容错跳过不致命");
        Assertions.assertEquals("", entity.getTopicId(), "空值列跳过");
    }

    @Test
    void entityWithoutNoArgCtorIsRejected() {
        record NoCtor(String v) {
        }
        Assertions.assertThrows(IllegalStateException.class,
                () -> AnyTableQueryConnector.mapRowToEntity(Map.of(), (Class) NoCtor.class));
    }
}
