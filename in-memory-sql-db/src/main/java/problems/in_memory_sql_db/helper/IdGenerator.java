package problems.in_memory_sql_db.helper;

import java.util.UUID;

public final class IdGenerator {

    public static String generateId(String prefix) {
        return prefix + UUID.randomUUID();
    }

    private IdGenerator() {
    }
}
