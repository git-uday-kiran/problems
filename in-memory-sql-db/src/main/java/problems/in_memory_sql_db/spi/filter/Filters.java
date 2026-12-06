package problems.in_memory_sql_db.spi.filter;

import problems.in_memory_sql_db.spi.Row;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.Predicate;

public final class Filters {

    public static Filter all() {
        return row -> true;
    }

    public static Filter eq(String columnName, Object value) {
        return row -> {
            Object rowColumnValue = row.valuesByColumnName().get(columnName);
            return Objects.equals(rowColumnValue, value);
        };
    }

    public static Filter and(Filter... filters) {
        return row -> Arrays.stream(filters).allMatch(isMatches(row));
    }

    public static Filter or(Filter... filters) {
        return row -> Arrays.stream(filters).anyMatch(isMatches(row));
    }

    private static Predicate<Filter> isMatches(Row row) {
        return filter -> filter.matches(row);
    }

    private Filters() {
    }
}
