package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.spi.filter.Filter;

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

    void remove(Filter filter) {
        rowValueByIdentifier.values().removeIf(filter::matches);
    }

    List<Row> selectAll() {
        return rowValueByIdentifier.keySet().stream().sorted()
                .map(rowValueByIdentifier::get)
                .toList();
    }
}
