package problems.in_memory_sql_db.model;

import java.util.Map;

public final class Storage {

    private final Map<String, TableStorage> tableStorages;

    public Storage(Map<String, TableStorage> tableStorages) {
        this.tableStorages = tableStorages;
    }
}
