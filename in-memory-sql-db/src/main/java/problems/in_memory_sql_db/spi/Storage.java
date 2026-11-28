package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.exception.InMemorySqlException;
import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.TableMetadata;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public final class Storage {

    private final Map<String, TableStorage> tableStorages;

    public Storage() {
        this.tableStorages = new HashMap<>();
    }

    public synchronized void addTable(String tableName, LinkedList<ColumnMetadata> columnsMetadata) {
        if (tableStorages.containsKey(tableName)) {
            throw new InMemorySqlException("Table " + tableName + " already exists");
        }

        TableMetadata tableMetadata = new TableMetadata(tableName, columnsMetadata);
        RowStorage rowStorage = new RowStorage();
        TableStorage tableStorage = new TableStorage(tableMetadata, rowStorage);
        tableStorages.put(tableName, tableStorage);
    }
}
