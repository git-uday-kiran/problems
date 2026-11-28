package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.helper.IdGenerator;
import problems.in_memory_sql_db.model.RowValue;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Rows {

    private static final String ID_PREFIX = "R-";
    private final Map<String, RowValue> rowValueByIdentifier;

    public Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }

    public void add(RowValue rowValue) {
        String id = IdGenerator.generateId(ID_PREFIX);
        rowValueByIdentifier.put(id, rowValue);
    }
}
