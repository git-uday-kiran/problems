package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.RowValue;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Rows {
    private final Map<String, RowValue> rowValueByIdentifier;

    public Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }
}
