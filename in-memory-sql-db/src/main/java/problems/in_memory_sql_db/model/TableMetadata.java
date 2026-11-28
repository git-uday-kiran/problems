package problems.in_memory_sql_db.model;

import java.util.LinkedList;

public record TableMetadata(String tableName, LinkedList<ColumnMetadata> columnsMetadata) {
}
