package problems.in_memory_sql_db.model;

import problems.in_memory_sql_db.spi.constraints.Constraint;

import java.util.List;
import java.util.Objects;

public record ColumnMetadata(String columnName, DataType dataType, List<Constraint> constraints) {
    public ColumnMetadata {
        Objects.requireNonNull(columnName);
        Objects.requireNonNull(dataType);
        Objects.requireNonNull(constraints);
    }
}
