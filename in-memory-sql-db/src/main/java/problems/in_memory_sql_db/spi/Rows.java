package problems.in_memory_sql_db.spi;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

final class Rows {

    private static final String ID_PREFIX = "R-";
    private final ConcurrentHashMap<String, Row> rowValueByIdentifier;

    Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }

    void add(Long id, Row row) {
        rowValueByIdentifier.put(ID_PREFIX + id, row);
    }

    List<Row> selectAll() {
        return rowValueByIdentifier.keySet().stream().sorted()
                .map(rowValueByIdentifier::get)
                .toList();
    }
}
