package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.RowValue;

import java.util.*;

public record Row(String id, Collection<RowValue> rowValues) {
    public Row {
        Objects.requireNonNull(rowValues);
    }

    public Map<String, Object> valuesByColumnName() {
        return rowValues.stream()
                .collect(HashMap::new, (map, rv) -> map.put(rv.columnName(), rv.value()), HashMap::putAll);
    }

    public static Row with(RowValue... rowValues) {
        return new Row(null, Arrays.stream(rowValues).toList());
    }
}
