package problems.in_memory_sql_db.spi.constraints;

public final class Constraints {

    public static RequiredConstraint required() {
        return new RequiredConstraint();
    }

    public static RangeConstraint rangeOf(int min, int max) {
        return new RangeConstraint(min, max);
    }

    public static MaxLengthConstraint maxLengthOf(int maxLength) {
        return new MaxLengthConstraint(maxLength);
    }

    private Constraints() {
    }
}
