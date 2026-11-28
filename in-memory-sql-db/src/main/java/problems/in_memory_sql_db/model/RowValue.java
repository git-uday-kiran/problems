package problems.in_memory_sql_db.model;

import java.util.Objects;

public record RowValue(String columnName, Object value) {

    public RowValue {
        Objects.requireNonNull(columnName);
    }

    public static RowValue create(String columnName, Object value) {
        return new RowValue(columnName, value);
    }
}
