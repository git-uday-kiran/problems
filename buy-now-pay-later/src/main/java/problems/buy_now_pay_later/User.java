package problems.buy_now_pay_later;

import lombok.Getter;

@Getter
public final class User {
    private final String id;
    private final String userName;
    private final long creditLimitPaise;

    private UserStatus userStatus;
    private long outstandingAmountPaise;

    public User(String id, String userName, long creditLimitPaise) {
        this.id = id;
        this.userName = userName;
        this.creditLimitPaise = creditLimitPaise;
        this.userStatus = UserStatus.ACTIVE;
        this.outstandingAmountPaise = 0;
    }
}
