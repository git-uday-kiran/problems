package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.RowValue;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class RowStorage {
    private final Map<String, RowValue> rowValueByIdentifier;

    public RowStorage() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }
}
