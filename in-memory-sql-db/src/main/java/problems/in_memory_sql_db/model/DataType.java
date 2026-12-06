package problems.in_memory_sql_db.model;

public enum DataType {
    INT, STRING;

    public boolean accepts(Object value) {
        return switch (this) {
            case INT -> value instanceof Integer;
            case STRING -> value instanceof String;
        };
    }
}
