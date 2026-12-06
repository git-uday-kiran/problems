package problems.in_memory_sql_db.spi.constraints;

import problems.in_memory_sql_db.exception.InMemorySqlException;

public final class MaxLengthConstraint implements Constraint {

    private final int maxLength;

    public MaxLengthConstraint(int maxLength) {
        if (maxLength < 0) {
            throw new InMemorySqlException("Max length must be greater than zero.");
        }
        this.maxLength = maxLength;
    }

    @Override
    public void check(String columnName, Object value) {
        if (value instanceof String stringValue && stringValue.length() > maxLength) {
            throw new InMemorySqlException("Value for column " + columnName + " is too long, max length allowed: " + maxLength);
        }
    }
}
