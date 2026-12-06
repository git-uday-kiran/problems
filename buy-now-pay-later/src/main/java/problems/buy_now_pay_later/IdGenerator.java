package problems.buy_now_pay_later;

import java.util.Objects;
import java.util.UUID;

public final class IdGenerator {
    public static String generateId(String prefix) {
        Objects.requireNonNull(prefix);
        return prefix + UUID.randomUUID().toString();
    }

    private IdGenerator() {
    }
}
