package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.exception.InMemorySqlException;
import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.TableMetadata;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public final class Storage {

    private final Map<String, Table> tableStorages;

    public Storage() {
        this.tableStorages = new HashMap<>();
    }

    public synchronized Table createTable(String tableName, LinkedList<ColumnMetadata> columnsMetadata) {
        if (tableStorages.containsKey(tableName)) {
            throw new InMemorySqlException("Table " + tableName + " already exists");
        }

        TableMetadata tableMetadata = new TableMetadata(tableName, columnsMetadata);
        Rows rows = new Rows();
        Table table = new Table(tableMetadata, rows);
        tableStorages.put(tableName, table);
        return table;
    }
}
