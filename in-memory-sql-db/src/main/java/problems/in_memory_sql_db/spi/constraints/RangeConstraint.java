package problems.in_memory_sql_db.spi.constraints;

import problems.in_memory_sql_db.exception.InMemorySqlException;

public final class RangeConstraint implements Constraint {
    private final int min;
    private final int max;

    public RangeConstraint(int min, int max) {
        if (min < 0 || max < 0) {
            throw new InMemorySqlException("Min and max must be positive");
        }
        if (min > max) {
            throw new InMemorySqlException("Min must be less than or equals to max");
        }

        this.min = min;
        this.max = max;
    }

    @Override
    public void check(String columnName, Object value) {
        if (value instanceof Integer invValue && !(invValue >= min && invValue <= max)) {
            throw new InMemorySqlException("Value size of column " + columnName + " is not in the range: [" + min + ", " + max + "]");
        }
    }
}
