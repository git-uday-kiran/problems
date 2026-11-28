package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.exception.InMemorySqlException;
import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.RowValue;
import problems.in_memory_sql_db.model.TableMetadata;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

public final class Table {

    private final Rows rows;
    private final Map<String, ColumnMetadata> columnsMetadata;

    public Table(TableMetadata tableMetadata) {
        Objects.requireNonNull(tableMetadata, "tableMetadata cannot be null");
        if (tableMetadata.columnsMetadata().isEmpty()) {
            throw new InMemorySqlException("At least one column is required");
        }

        this.rows = new Rows();
        this.columnsMetadata = tableMetadata.columnsMetadata()
                .stream()
                .collect(toMap(ColumnMetadata::columnName, identity()));
    }

    public void insert(Row row) {
        for (RowValue rowValue : row.rowValues()) {
            ColumnMetadata columnMetadata = getColumnMetadata(rowValue);
            assertRowValueAgainstColumnMetadata(columnMetadata, rowValue.value());
        }
        rows.add(row);
    }

    public List<Row> selectAll() {
        return rows.selectAll();
    }

    private ColumnMetadata getColumnMetadata(RowValue rowValue) {
        String columnName = rowValue.columnName();
        return Objects.requireNonNull(columnsMetadata.get(columnName), "Column metadata not found for: " + columnName);
    }

    private static void assertRowValueAgainstColumnMetadata(ColumnMetadata columnMetadata, Object value) {
        switch (columnMetadata.dataType()) {
            case NUMBER -> {
                if (!(value instanceof Number)) {
                    throw new InMemorySqlException("Row value is not a number");
                }
            }
            case STRING -> {
                if (!(value instanceof String)) {
                    throw new InMemorySqlException("Row value is not a string");
                }
            }
        }
    }
}
