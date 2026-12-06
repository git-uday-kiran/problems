package problems.in_memory_sql_db.spi.filter;

import problems.in_memory_sql_db.spi.Row;

@FunctionalInterface
public interface Filter {
    boolean matches(Row row);
}
