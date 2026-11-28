package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.TableMetadata;

public final class TableStorage {

    private final TableMetadata tableMetadata;
    private final RowStorage rowStorage;

    public TableStorage(TableMetadata tableMetadata, RowStorage rowStorage) {
        this.tableMetadata = tableMetadata;
        this.rowStorage = rowStorage;
    }
}
