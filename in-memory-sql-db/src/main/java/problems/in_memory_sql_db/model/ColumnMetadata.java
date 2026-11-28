package problems.in_memory_sql_db.model;

import java.util.Objects;

public record ColumnMetadata(String columnName, DataType dataType) {
    public ColumnMetadata {
        Objects.requireNonNull(columnName);
        Objects.requireNonNull(dataType);
    }
}
