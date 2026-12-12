package problems.buy_now_pay_later;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public record Report(
        String userId,
        String userStatus,
        long creditLimit,
        long availableCreditLimit,
        long outstandingAmountPaise,
        List<UnpaidInstallment> unpaidInstallments
) {
    record UnpaidInstallment(LocalDate dueDate, long amount) {
        public static UnpaidInstallment from(Installment installment) {
            return new UnpaidInstallment(installment.getDueDate(), installment.getOutstandingAmount());
        }

        @Override
        public String toString() {
            return """
                    [%s: %s]
                    """.formatted(dueDate, amount);
        }
    }

    @Override
    public String toString() {
        String unpaidInstallmentsReport = unpaidInstallments.stream()
                .map(UnpaidInstallment::toString)
                .map(" "::concat)
                .collect(Collectors.joining());
        return """
                --- REPORT ---
                userId:\t%s
                status:\t%s
                creditLimits:\t%s
                availableCreditLimit:\t%s
                outstandingAmount:\t%s
                unpaidInstallments: \n [Due Date  : Amount]
                %s
                """.formatted(userId, userStatus, creditLimit, availableCreditLimit, outstandingAmountPaise, unpaidInstallmentsReport);
    }
}
