package problems.buy_now_pay_later;

import lombok.Getter;
import lombok.Setter;

@Getter
public final class User {
    private final String id;
    private final String userName;
    private final long creditLimitPaise;

    @Setter
    private UserStatus userStatus;
    @Setter
    private long outstandingAmountPaise;

    public User(String id, String userName, long creditLimitPaise) {
        this.id = id;
        this.userName = userName;
        this.creditLimitPaise = creditLimitPaise;
        this.userStatus = UserStatus.ACTIVE;
        this.outstandingAmountPaise = 0;
    }

    public long getAvailableCreditLimitPaise() {
        return creditLimitPaise - outstandingAmountPaise;
    }
}
