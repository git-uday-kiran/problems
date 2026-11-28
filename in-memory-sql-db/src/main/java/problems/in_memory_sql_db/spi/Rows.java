package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.helper.IdGenerator;
import problems.in_memory_sql_db.model.RowValue;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class Rows {

    private static final String ID_PREFIX = "R-";
    private final ConcurrentHashMap<String, Row> rowValueByIdentifier;

    public Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }

    public void add(Row row) {
        String id = IdGenerator.generateId(ID_PREFIX);
        rowValueByIdentifier.put(id, row);
    }

    public List<Row> selectAll() {
        return rowValueByIdentifier.values().stream().toList();
    }
}
