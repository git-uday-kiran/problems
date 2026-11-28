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

    public Table(TableMetadata tableMetadata, Rows rows) {
        this.rows = rows;
        this.columnsMetadata = tableMetadata.columnsMetadata()
                .stream()
                .collect(toMap(ColumnMetadata::columnName, identity()));
    }

    public void insert(RowValue rowValue) {
        ColumnMetadata columnMetadata = Objects.requireNonNull(columnsMetadata.get(rowValue.columnName()), "Column metadata not found");
        assertRowValueAgainstColumnMetadata(columnMetadata, rowValue);
        rows.add(rowValue);
    }

    public List<RowValue> selectAll() {
        return rows.selectAll();
    }

    private static void assertRowValueAgainstColumnMetadata(ColumnMetadata columnMetadata, RowValue rowValue) {
        switch (columnMetadata.dataType()) {
            case NUMBER -> {
                if (!(rowValue.value() instanceof Number)) {
                    throw new InMemorySqlException("Row value is not a number");
                }
            }
            case STRING -> {
                if (!(rowValue.value() instanceof String)) {
                    throw new InMemorySqlException("Row value is not a string");
                }
            }
        }
    }
}
