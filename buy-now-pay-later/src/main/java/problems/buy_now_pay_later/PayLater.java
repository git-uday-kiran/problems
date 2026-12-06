package problems.buy_now_pay_later;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static problems.buy_now_pay_later.PayLaterValidations.*;

public final class PayLater {

    private final Map<String, User> usersById;
    private final Map<String, Purchase> purchasesByUserId;
    private final Map<String, Installment> installmentsByUserId;

    public PayLater() {
        usersById = new ConcurrentHashMap<>();
        purchasesByUserId = new ConcurrentHashMap<>();
        installmentsByUserId = new ConcurrentHashMap<>();
    }

    public String register(String username, long creditLimitPaise) {
        String userId = IdGenerator.generateId("U-");
        User newUser = new User(userId, username, creditLimitPaise);
        usersById.put(userId, newUser);
        return userId;
    }

    public void purchase(String userId, long amountPaise, int noOfInstallments) {
        LocalDate now = LocalDate.now();

        assertUserExist(userId, usersById.keySet());
        User user = usersById.get(userId);
        assertUserActive(user);

        long outstandingAmountPaise = calculateOutstandingAmountPaise(user.getOutstandingAmountPaise(), amountPaise);
        assertOutstandingAmountDoesNotExceedCreditLimit(user.getCreditLimitPaise(), outstandingAmountPaise);
        user.setOutstandingAmountPaise(outstandingAmountPaise);


        Purchase purchase = new Purchase(IdGenerator.generateId("P-"), amountPaise, now);
        purchasesByUserId.put(userId, purchase);
        storeInstallments(userId, createInstallments(noOfInstallments, purchase));
    }

    private void storeInstallments(String userId, List<Installment> installments) {
        for (Installment installment : installments) {
            installmentsByUserId.put(userId, installment);
        }
    }

    private static List<Installment> createInstallments(int nofInstallments, Purchase purchase) {
        long splitAmount = (purchase.amountPaise() / nofInstallments);

        List<Installment> installments = new ArrayList<>();
        for (int i = 1; i <= nofInstallments; i++) {
            long installmentAmount = splitAmount + ((i == nofInstallments) ? purchase.amountPaise() % splitAmount : 0);
            LocalDate dueDate = purchase.date().plusMonths(i);
            Installment installment = new Installment(IdGenerator.generateId("I-"), purchase.id(), dueDate, installmentAmount);
            installments.add(installment);
        }
        return installments;
    }

    private static long calculateOutstandingAmountPaise(long currentOutstandingAmountPaise, long purchaseAmountPaise) {
        return currentOutstandingAmountPaise + purchaseAmountPaise;
    }

}
