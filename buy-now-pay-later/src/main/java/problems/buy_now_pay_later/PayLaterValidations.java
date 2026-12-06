package problems.buy_now_pay_later;

import java.util.Collection;

public final class PayLaterValidations {

    static void assertUserExist(String userId, Collection<String> userIds) {
        if (!userIds.contains(userId)) {
            throw new PayLaterException(String.format("User %s does not exist", userId));
        }
    }

    static void assertUserActive(User user) {
        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new PayLaterException(String.format("User %s is not active", user.getUserName()));
        }
    }

    static void assertOutstandingAmountDoesNotExceedCreditLimit(long creditLimitPaise, long outstandingAmountPaise) {
        if (outstandingAmountPaise > creditLimitPaise) {
            throw new PayLaterException("Outstanding amount paise exceeds credit limit.");
        }
    }
}
