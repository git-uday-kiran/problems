package problems.buy_now_pay_later;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public final class Installment {

    private final String id;
    private final String purchaseId;
    private final LocalDate dueDate;
    private final long installmentAmountPaise;
    private InstallmentStatus installmentStatus;
    private long paidAmountPaise;

    public Installment(String id, String purchaseId, LocalDate dueDate, long installmentAmountPaise) {
        this.id = id;
        this.purchaseId = purchaseId;
        this.dueDate = dueDate;
        this.installmentAmountPaise = installmentAmountPaise;
    }

    public synchronized long pay(long amount) {
        long outstandingAmount = (installmentAmountPaise - paidAmountPaise);
        this.paidAmountPaise = paidAmountPaise + Math.min(outstandingAmount, amount);
        reconcile();

        long extraAmount = amount - outstandingAmount;
        return Math.max(0, extraAmount);
    }

    private void reconcile() {
        InstallmentStatus status;
        if (paidAmountPaise == installmentAmountPaise) {
            status = InstallmentStatus.FULLY_PAID;
        } else if (paidAmountPaise == 0) {
            status = InstallmentStatus.UNAPID;
        } else {
            status = InstallmentStatus.PARTIALLY_PAID;
        }
        this.installmentStatus = status;
    }

    public boolean isDue() {
        return installmentStatus == InstallmentStatus.UNAPID
                || installmentStatus == InstallmentStatus.PARTIALLY_PAID;
    }
}
