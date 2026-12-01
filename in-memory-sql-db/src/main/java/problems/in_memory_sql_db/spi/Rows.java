package problems.in_memory_sql_db.spi;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

final class Rows {

    private final ConcurrentHashMap<Long, Row> rowValueByIdentifier;

    Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }

    void add(Long id, Row row) {
        rowValueByIdentifier.put(id, row);
    }

    void remove(Long id) {
        rowValueByIdentifier.remove(id);
    }

    List<Row> selectAll() {
        return rowValueByIdentifier.keySet().stream().sorted()
                .map(rowValueByIdentifier::get)
                .toList();
    }
}
