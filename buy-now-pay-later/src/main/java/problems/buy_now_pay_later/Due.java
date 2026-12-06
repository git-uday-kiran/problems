package problems.buy_now_pay_later;

import java.time.LocalDate;

public record Due(long amountPaise, LocalDate dueDate, String status) {
}
