package problems.buy_now_pay_later;

public final class Mapper {

    public static OverDue dueFrom(Installment installment) {
        return new OverDue(installment.getOutstandingAmount(), installment.getDueDate(), installment.getInstallmentStatus().name());
    }

    private Mapper() {
    }
}
