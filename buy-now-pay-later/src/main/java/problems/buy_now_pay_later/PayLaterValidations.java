package problems.buy_now_pay_later;

import java.util.Collection;

public final class PayLaterValidations {

    public static void assertNoOfInstallments(int noOfInstallments) {
        if (noOfInstallments <= 0) {
            throw new PayLaterException("noOfInstallments must be > 0");
        }
    }

    static void assertUserExist(String userId, Collection<String> userIds) {
        if (!userIds.contains(userId)) {
            throw new PayLaterException(String.format("User %s does not exist", userId));
        }
    }

    static void assertUserActive(User user) {
        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new PayLaterException(String.format("User %s is not active, status: %s", user.getUserName(), user.getUserStatus()));
        }
    }

    static void assertDeductDoesNotExceedAvailableCreditLimit(long availableCreditLimit, long deductedAmountPaise) {
        if (availableCreditLimit < deductedAmountPaise) {
            throw new PayLaterException("Credit limit exceeds for amount: " + deductedAmountPaise);
        }
    }
}
