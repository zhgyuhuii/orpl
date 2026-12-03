package com.groma.base.connector;

import com.groma.base.common.annotation.GromaMeta;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/**
 * 受控外部数据库直连查询器（落实 BE-EXT-005：预配置数据源清单 + 标识符正则白名单 + 参数绑定 + 默认只读 + 行数与超时上限）
 */
public final class AnyTableQueryConnector {

    private static final Pattern SAFE_SQL_IDENTIFIER = Pattern.compile("^[A-Za-z0-9_]+$");

    public record DataSourceRegistration(
            String name,
            DataSource dataSource,
            boolean readOnly,
            int queryTimeoutSeconds,
            int maxRowsLimit
    ) {}

    private final ConcurrentHashMap<String, DataSourceRegistration> configuredSources = new ConcurrentHashMap<>();

    public void registerConfiguredDataSource(DataSourceRegistration reg) {
        configuredSources.put(reg.name(), reg);
    }

    public List<Map<String, Object>> selectSafely(
            String dataSourceName,
            String tableName,
            List<String> selectColumns,
            Map<String, Object> equalsFilters,
            String orderByColumn,
            boolean ascending,
            int requestedLimit) throws Exception {

        DataSourceRegistration reg = configuredSources.get(dataSourceName);
        if (reg == null) {
            throw new SecurityException("[EXT-DB-001] 未在管理员清单中配置的数据源名称: " + dataSourceName);
        }
        validateIdentifier("tableName", tableName);

        List<String> cols = (selectColumns == null || selectColumns.isEmpty()) ? List.of("*") : selectColumns;
        if (!List.of("*").equals(cols)) {
            cols.forEach(c -> validateIdentifier("column", c));
        }

        StringBuilder sql = new StringBuilder("SELECT ")
                .append(String.join(", ", cols))
                .append(" FROM ").append(tableName);

        List<Object> boundParams = new ArrayList<>();
        if (equalsFilters != null && !equalsFilters.isEmpty()) {
            sql.append(" WHERE ");
            int idx = 0;
            for (Map.Entry<String, Object> f : equalsFilters.entrySet()) {
                validateIdentifier("filterColumn", f.getKey());
                if (idx++ > 0) {
                    sql.append(" AND ");
                }
                sql.append(f.getKey()).append(" = ?");
                boundParams.add(f.getValue());
            }
        }

        if (orderByColumn != null && !orderByColumn.isBlank()) {
            validateIdentifier("orderBy", orderByColumn);
            sql.append(" ORDER BY ").append(orderByColumn).append(ascending ? " ASC" : " DESC");
        }

        int effectiveMaxRows = Math.min(
                requestedLimit <= 0 ? reg.maxRowsLimit() : requestedLimit,
                reg.maxRowsLimit()
        );

        try (Connection conn = reg.dataSource().getConnection()) {
            if (reg.readOnly()) {
                conn.setReadOnly(true);
            }
            try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                ps.setQueryTimeout(Math.max(1, reg.queryTimeoutSeconds()));
                ps.setMaxRows(Math.max(1, effectiveMaxRows));
                for (int i = 0; i < boundParams.size(); i++) {
                    ps.setObject(i + 1, boundParams.get(i));
                }
                try (ResultSet rs = ps.executeQuery()) {
                    ResultSetMetaData meta = rs.getMetaData();
                    int colCount = meta.getColumnCount();
                    List<Map<String, Object>> rows = new ArrayList<>();
                    while (rs.next() && rows.size() < effectiveMaxRows) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        for (int c = 1; c <= colCount; c++) {
                            row.put(meta.getColumnLabel(c), rs.getObject(c));
                        }
                        rows.add(row);
                    }
                    return rows;
                }
            }
        }
    }

    /**
     * 受控查询 + 中文列名实体映射（1202-7 挂账收割）：selectSafely 的强类型形态——
     * 结果行按 @GromaMeta(zhName)（本体库中文列名与生成实体双语元数据对齐）与字段名双键映射进实体实例。
     * 访问面不变：仍是预配置数据源 + 标识符白名单 + 参数绑定 + 只读门 + 行数上限。
     */
    public <T> List<T> selectSafelyIntoEntities(
            String dataSourceName,
            String tableName,
            List<String> selectColumns,
            Map<String, Object> equalsFilters,
            String orderByColumn,
            boolean ascending,
            int requestedLimit,
            Class<T> entityType) throws Exception {
        List<Map<String, Object>> rows = selectSafely(dataSourceName, tableName, selectColumns,
                equalsFilters, orderByColumn, ascending, requestedLimit);
        List<T> out = new ArrayList<>(rows.size());
        for (Map<String, Object> row : rows) {
            T instance = mapRowToEntity(row, entityType);
            if (instance != null) {
                out.add(instance);
            }
        }
        return out;
    }

    /** 单行 → 实体：按 @GromaMeta(zhName) 与字段名（均忽略大小写）匹配列标签；类型不兼容的列跳过不致命 */
    static <T> T mapRowToEntity(Map<String, Object> row, Class<T> entityType) {
        Map<String, java.lang.reflect.Field> byKey = zhColumnFields(entityType);
        T instance;
        try {
            instance = entityType.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("[EXT-DB-004] 实体映射需要无参构造器: " + entityType.getName(), ex);
        }
        for (Map.Entry<String, Object> col : row.entrySet()) {
            java.lang.reflect.Field field = byKey.get(col.getKey().toLowerCase(java.util.Locale.ROOT));
            if (field == null || col.getValue() == null) {
                continue;
            }
            bindFieldValue(instance, field, col.getValue());
        }
        return instance;
    }

    /** 类级列键缓存：字段名 + @GromaMeta zhName 双键（含基类字段，直到 Object 为止） */
    private static final ConcurrentHashMap<Class<?>, Map<String, java.lang.reflect.Field>> ZH_COLUMN_CACHE =
            new ConcurrentHashMap<>();

    private static Map<String, java.lang.reflect.Field> zhColumnFields(Class<?> type) {
        return ZH_COLUMN_CACHE.computeIfAbsent(type, c -> {
            Map<String, java.lang.reflect.Field> map = new LinkedHashMap<>();
            for (Class<?> cur = c; cur != null && cur != Object.class; cur = cur.getSuperclass()) {
                for (java.lang.reflect.Field f : cur.getDeclaredFields()) {
                    if (java.lang.reflect.Modifier.isStatic(f.getModifiers())) {
                        continue;
                    }
                    map.putIfAbsent(f.getName().toLowerCase(java.util.Locale.ROOT), f);
                    GromaMeta meta = f.getAnnotation(GromaMeta.class);
                    if (meta != null && !meta.zhName().isBlank()) {
                        map.putIfAbsent(meta.zhName().toLowerCase(java.util.Locale.ROOT), f);
                    }
                }
            }
            return Map.copyOf(map);
        });
    }

    /** 值绑定：按字段声明类型做基础类型收窄；不兼容形态静默跳过（外部库数据脏形不致命） */
    private static void bindFieldValue(Object target, java.lang.reflect.Field field, Object raw) {
        try {
            field.setAccessible(true);
            Class<?> t = field.getType();
            if (t == String.class) {
                field.set(target, String.valueOf(raw));
            } else if (t == double.class || t == Double.class) {
                field.set(target, raw instanceof Number n ? n.doubleValue() : Double.parseDouble(String.valueOf(raw)));
            } else if (t == long.class || t == Long.class) {
                field.set(target, raw instanceof Number n ? n.longValue() : Long.parseLong(String.valueOf(raw).trim()));
            } else if (t == int.class || t == Integer.class) {
                field.set(target, raw instanceof Number n ? n.intValue() : Integer.parseInt(String.valueOf(raw).trim()));
            } else if (t == boolean.class || t == Boolean.class) {
                field.set(target, raw instanceof Boolean b ? b : Boolean.parseBoolean(String.valueOf(raw)));
            } else if (t.isInstance(raw)) {
                field.set(target, raw);
            }
        } catch (RuntimeException | IllegalAccessException ignored) {
            // 单列映射失败不影响整行（外部数据源脏形容错）
        }
    }

    public int executeWriteIfPermitted(String dataSourceName, String tableName, Map<String, Object> insertValues) throws Exception {        DataSourceRegistration reg = configuredSources.get(dataSourceName);
        if (reg == null) {
            throw new SecurityException("[EXT-DB-001] 未配置的数据源: " + dataSourceName);
        }
        if (reg.readOnly()) {
            throw new SecurityException("[EXT-DB-003] 数据源 [" + dataSourceName + "] 为默认只读模式，禁止执行写入操作");
        }
        validateIdentifier("tableName", tableName);
        List<String> cols = new ArrayList<>();
        List<String> placeholders = new ArrayList<>();
        List<Object> params = new ArrayList<>();
        for (Map.Entry<String, Object> e : insertValues.entrySet()) {
            validateIdentifier("insertColumn", e.getKey());
            cols.add(e.getKey());
            placeholders.add("?");
            params.add(e.getValue());
        }
        String sql = "INSERT INTO " + tableName + " (" + String.join(", ", cols) + ") VALUES (" + String.join(", ", placeholders) + ")";
        try (Connection conn = reg.dataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setQueryTimeout(Math.max(1, reg.queryTimeoutSeconds()));
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            return ps.executeUpdate();
        }
    }

    private static void validateIdentifier(String label, String identifier) {
        if (identifier == null || !SAFE_SQL_IDENTIFIER.matcher(identifier).matches()) {
            throw new IllegalArgumentException("[EXT-DB-002] 非法的 SQL 标识符 (" + label + "): " + identifier);
        }
    }
}
