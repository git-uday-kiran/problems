package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.exception.InMemorySqlException;
import problems.in_memory_sql_db.model.ColumnMetadata;
import problems.in_memory_sql_db.model.DataType;
import problems.in_memory_sql_db.model.RowValue;
import problems.in_memory_sql_db.model.TableMetadata;
import problems.in_memory_sql_db.spi.constraints.Constraint;
import problems.in_memory_sql_db.spi.filter.Filter;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

public final class Table {

    private final Rows rows;
    private final AtomicLong rowId;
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
        this.rowId = new AtomicLong(0);
    }

    public void tryInsert(Row row) {
        try {
            insert(row);
        } catch (InMemorySqlException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }
    }

    public void insert(Row row) {
        for (RowValue rowValue : row.rowValues()) {
            ColumnMetadata columnMetadata = getColumnMetadata(rowValue);
            checkExpectedRowValuesDataType(columnMetadata, rowValue.value());
        }
        checkConstraints(row);
        rows.add(resolveRowForInsertion(row));
    }

    public void delete(Filter filter) {
        select(filter).forEach(rows::remove);
    }

    public void update(Filter filter, Map<String, Object> updateValues) {
        if (updateValues == null) {
            throw new InMemorySqlException("Update values are null");
        }
        select(filter).stream()
                .map(Row::id)
                .forEach(id -> rows.updateRow(id, updateValues));
    }

    public List<Row> select(Filter filter) {
        return rows.selectAll().stream()
                .filter(filter::matches)
                .toList();
    }

    public List<Row> selectAll() {
        return rows.selectAll();
    }

    public void printAll() {
        List<Row> rows = selectAll();
        print(rows);
    }

    public void print(List<Row> rows) {
        StringJoiner output = new StringJoiner("\n");
        StringJoiner rowJoiner = new StringJoiner("\t");

        Set<String> columnNames = columnsMetadata.keySet();
        rowJoiner.add("ID");
        for (String columnName : columnNames) {
            rowJoiner.add(columnName);
        }

        output.merge(rowJoiner);
        for (Row row : rows) {
            rowJoiner = new StringJoiner("\t");
            rowJoiner.add(row.id());
            Map<String, Object> valuesByColumnName = row.valuesByColumnName();
            for (String columnName : columnNames) {
                rowJoiner.add(String.valueOf(valuesByColumnName.get(columnName)));
            }
            output.merge(rowJoiner);
        }

        System.out.println("----------------------------------");
        System.out.println(output);
        System.out.println();
    }

    private Row resolveRowForInsertion(Row row) {
        if (row.id() == null) {
            return new Row("R-" + rowId.incrementAndGet(), row.rowValues());
        }
        return row;
    }

    private ColumnMetadata getColumnMetadata(RowValue rowValue) {
        String columnName = rowValue.columnName();
        return Objects.requireNonNull(columnsMetadata.get(columnName), "Column metadata not found for: " + columnName);
    }

    private void checkConstraints(Row row) {
        Map<String, Object> givenColumnNameValue = row.valuesByColumnName();
        for (ColumnMetadata columnMetadata : columnsMetadata.values()) {
            checkConstraints(columnMetadata, givenColumnNameValue.get(columnMetadata.columnName()));
        }
    }

    private static void checkExpectedRowValuesDataType(ColumnMetadata columnMetadata, Object value) {
        DataType dataType = columnMetadata.dataType();
        String columnName = columnMetadata.columnName();

        if (value != null && !dataType.accepts(value)) {
            throw new InMemorySqlException(columnName + " value is not a type of " + dataType);
        }
    }

    private static void checkConstraints(ColumnMetadata columnMetadata, Object value) {
        List<Constraint> constraints = columnMetadata.constraints();
        for (Constraint constraint : constraints) {
            constraint.check(columnMetadata.columnName(), value);
        }
    }
}
