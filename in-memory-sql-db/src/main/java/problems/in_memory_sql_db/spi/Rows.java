package problems.in_memory_sql_db.spi;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class Rows {

    private static final String ID_PREFIX = "R-";
    private final ConcurrentHashMap<String, Row> rowValueByIdentifier;

    public Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }

    public void add(Long id, Row row) {
        rowValueByIdentifier.put(ID_PREFIX + id, row);
    }

    public List<Row> selectAll() {
        return rowValueByIdentifier.values().stream().toList();
    }
}
