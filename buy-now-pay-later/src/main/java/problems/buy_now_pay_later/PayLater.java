package problems.buy_now_pay_later;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class PayLater {

    private final Map<String, User> userById;

    public PayLater() {
        userById = new ConcurrentHashMap<>();
    }

    public String register(String username, long creditLimitPaise) {
        String userId = IdGenerator.generateId("U-");
        User newUser = new User(userId, username, creditLimitPaise);
        userById.put(userId, newUser);
        return userId;
    }
}
