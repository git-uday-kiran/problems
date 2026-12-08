package problems.buy_now_pay_later;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public record Report(
        String userId,
        long creditLimit,
        long availableCreditLimit,
        long outstandingAmountPaise,
        List<OverDueInstallment> overDues
) {
    record OverDueInstallment(LocalDate dueDate, long amount) {
        public static OverDueInstallment from(Installment installment) {
            return new OverDueInstallment(installment.getDueDate(), installment.getOutstandingAmount());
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
        String overDuesReport = overDues.stream()
                .map(OverDueInstallment::toString)
                .map(" "::concat)
                .collect(Collectors.joining());
        return """
                --- REPORT ---
                userId:\t%s
                creditLimits:\t%s
                availableCreditLimit:\t%s
                outstandingAmount:\t%s
                overDues: \n%s
                """.formatted(userId, creditLimit, availableCreditLimit, outstandingAmountPaise, overDuesReport);
    }
}
