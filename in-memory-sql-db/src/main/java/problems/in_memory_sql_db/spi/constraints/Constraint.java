package problems.in_memory_sql_db.spi.constraints;

public interface Constraint {
    void check(String columnName, Object value);
}
