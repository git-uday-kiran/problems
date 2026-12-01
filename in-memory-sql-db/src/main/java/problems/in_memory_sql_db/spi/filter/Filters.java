package problems.in_memory_sql_db.spi.filter;

import java.util.Arrays;
import java.util.Objects;

public final class Filters {

    public static Filter eq(String columnName, Object value) {
        return row -> {
            Object rowColumnValue = row.valuesByColumnName().get(columnName);
            return Objects.equals(rowColumnValue, value);
        };
    }

    public static Filter all() {
        return row -> true;
    }

    public static Filter and(Filter... filters) {
        return row -> Arrays.stream(filters).allMatch(filter -> filter.matches(row));
    }

    private Filters() {
    }
}
