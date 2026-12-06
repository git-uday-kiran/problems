package problems.buy_now_pay_later;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static problems.buy_now_pay_later.PayLaterValidations.*;

public final class PayLater {

    private final Map<String, User> usersById;

    public PayLater() {
        usersById = new ConcurrentHashMap<>();
    }

    public String register(String username, long creditLimitPaise) {
        String userId = IdGenerator.generateId("U-");
        User newUser = new User(userId, username, creditLimitPaise);
        usersById.put(userId, newUser);
        return userId;
    }

    public void purchase(String userId, long amountPaise, int noOfInstallments) {
        assertUserExist(userId, usersById.keySet());
        User user = usersById.get(userId);
        assertUserActive(user);

        long outstandingAmountPaise = calculateOutstandingAmountPaise(user.getOutstandingAmountPaise(), amountPaise);
        assertOutstandingAmountDoesNotExceedCreditLimit(user.getCreditLimitPaise(), outstandingAmountPaise);

    }

    private static long calculateOutstandingAmountPaise(long currentOutstandingAmountPaise, long purchaseAmountPaise) {
        return currentOutstandingAmountPaise + purchaseAmountPaise;
    }

}
