package problems.in_memory_sql_db.model;

import java.lang.reflect.Type;

public record ColumnMetadata(String columnName, Type dataType) {
}
