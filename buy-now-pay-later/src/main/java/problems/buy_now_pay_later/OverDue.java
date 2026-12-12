package problems.buy_now_pay_later;

import java.time.LocalDate;

public record OverDue(long amountPaise, LocalDate dueDate, String status) {
}
