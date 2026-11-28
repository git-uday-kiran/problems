package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.RowValue;

import java.util.LinkedList;
import java.util.Objects;

public record Row(LinkedList<RowValue> rowValues) {
    public Row {
        Objects.requireNonNull(rowValues);
    }
}
