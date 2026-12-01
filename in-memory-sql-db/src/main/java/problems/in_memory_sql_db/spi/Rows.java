package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.exception.InMemorySqlException;
import problems.in_memory_sql_db.spi.filter.Filter;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

final class Rows {

    private final ConcurrentHashMap<String, Row> rowValueByIdentifier;

    Rows() {
        rowValueByIdentifier = new ConcurrentHashMap<>();
    }

    void add(Row row) {
        if (row.id() == null) {
            throw new InMemorySqlException("Row id can not be null while inserting");
        }
        rowValueByIdentifier.put(row.id(), row);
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
