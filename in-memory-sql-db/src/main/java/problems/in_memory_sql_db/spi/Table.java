package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.TableMetadata;

public final class Table {

    private final TableMetadata tableMetadata;
    private final Rows rows;

    public Table(TableMetadata tableMetadata, Rows rows) {
        this.tableMetadata = tableMetadata;
        this.rows = rows;
    }
}
