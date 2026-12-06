package problems.buy_now_pay_later;

import java.time.LocalDate;

public record Purchase(String id, long amountPaise, LocalDate date) {
}
