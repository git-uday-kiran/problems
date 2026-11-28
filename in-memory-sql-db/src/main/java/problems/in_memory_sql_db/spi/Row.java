package problems.in_memory_sql_db.spi;

import problems.in_memory_sql_db.model.RowValue;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

public record Row(Collection<RowValue> rowValues) {
    public Row {
        Objects.requireNonNull(rowValues);
    }

    public static Row with(RowValue... rowValues) {
        return new Row(Arrays.stream(rowValues).toList());
    }
}
