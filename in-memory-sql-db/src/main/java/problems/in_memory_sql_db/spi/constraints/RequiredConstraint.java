package problems.in_memory_sql_db.spi.constraints;

import problems.in_memory_sql_db.exception.InMemorySqlException;

public final class RequiredConstraint implements Constraint {
    @Override
    public void check(String columnName, Object value) {
        if (value == null) {
            throw new InMemorySqlException("Value for column " + columnName + " is required");
        }
    }
}
