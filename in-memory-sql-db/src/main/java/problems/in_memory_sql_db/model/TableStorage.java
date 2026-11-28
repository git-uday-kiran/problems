package problems.in_memory_sql_db.model;

public final class TableStorage {

    private final TableMetadata tableMetadata;
    private final RowStorage rowStorage;

    public TableStorage(TableMetadata tableMetadata, RowStorage rowStorage) {
        this.tableMetadata = tableMetadata;
        this.rowStorage = rowStorage;
    }
}
