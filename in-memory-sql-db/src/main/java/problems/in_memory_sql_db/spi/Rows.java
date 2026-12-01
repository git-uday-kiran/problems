package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.exception.InMemorySqlException;
import problems.in_memory_sql_db.model.RowValue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;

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

    void updateRow(String id, Map<String, Object> valuesByColumnName) {
        if (id == null) {
            throw new InMemorySqlException("Row id can not be null while updating");
        }

        if (rowValueByIdentifier.get(id) == null) {
            throw new InMemorySqlException("No existing record found for: " + id);
        }
        rowValueByIdentifier.computeIfPresent(id, mergeWith(valuesByColumnName));
    }

    void remove(Row row) {
        rowValueByIdentifier.remove(row.id());
    }

    List<Row> selectAll() {
        return rowValueByIdentifier.keySet().stream().sorted()
                .map(rowValueByIdentifier::get)
                .toList();
    }

    private static BiFunction<String, Row, Row> mergeWith(Map<String, Object> valuesByColumnName) {
        return (id, existingRow) -> merge(existingRow, valuesByColumnName);
    }

    private static Row merge(Row r1, Map<String, Object> r2ValuesByColumnName) {
        List<RowValue> mergedRowValues = new ArrayList<>();

        Map<String, Object> r1ValuesByColumnName = r1.valuesByColumnName();

        Map<String, Object> valuesByColumnNames = new HashMap<>(r1ValuesByColumnName);
        valuesByColumnNames.putAll(r2ValuesByColumnName);

        for (Map.Entry<String, Object> entry : valuesByColumnNames.entrySet()) {
            mergedRowValues.add(new RowValue(entry.getKey(), entry.getValue()));
        }

        return new Row(r1.id(), mergedRowValues);
    }
}
