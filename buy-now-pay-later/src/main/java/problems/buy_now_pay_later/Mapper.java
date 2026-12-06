package problems.buy_now_pay_later;

public final class Mapper {

    public static Due dueFrom(Installment installment) {
        return new Due(installment.getOutstandingAmount(), installment.getDueDate(), installment.getInstallmentStatus().name());
    }

    private Mapper() {
    }
}
