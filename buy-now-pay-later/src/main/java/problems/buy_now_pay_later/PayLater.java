package problems.buy_now_pay_later;

import java.time.Clock;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

import static java.util.function.Predicate.not;
import static problems.buy_now_pay_later.PayLaterValidations.*;

public final class PayLater {

    private final Clock clock;
    private final Map<String, User> usersById;
    private final Map<String, Collection<Purchase>> purchasesByUserId;
    private final Map<String, Collection<Installment>> installmentsByUserId;

    public PayLater(Clock clock) {
        this.usersById = new ConcurrentHashMap<>();
        this.purchasesByUserId = new ConcurrentHashMap<>();
        this.installmentsByUserId = new ConcurrentHashMap<>();
        this.clock = clock;
    }

    public String register(String username, long creditLimitPaise) {
        String userId = IdGenerator.generateId("U-");
        User newUser = new User(userId, username, creditLimitPaise);
        usersById.put(userId, newUser);
        return userId;
    }

    public void purchase(String userId, long amountPaise, int noOfInstallments) {
        LocalDate now = LocalDate.now(clock);

        assertUserExist(userId, usersById.keySet());
        User user = usersById.get(userId);
        reconcileUserStatus(user);
        assertUserActive(user);

        long outstandingAmountPaise = calculateOutstandingAmountPaise(user.getOutstandingAmountPaise(), amountPaise);
        assertOutstandingAmountDoesNotExceedCreditLimit(user.getCreditLimitPaise(), outstandingAmountPaise);
        user.setOutstandingAmountPaise(outstandingAmountPaise);

        Purchase purchase = new Purchase(IdGenerator.generateId("P-"), amountPaise, now);
        purchasesByUserId.putIfAbsent(userId, new ArrayList<>());
        purchasesByUserId.get(userId).add(purchase);

        storeInstallments(userId, createInstallments(noOfInstallments, purchase));
    }

    public void repay(String userId, long amountPaise) {
        assertUserExist(userId, usersById.keySet());
        User user = usersById.get(userId);

        List<Installment> installmentsToBePaid = streamOfDueInstallments(userId).toList();
        long remainingAmountPaise = amountPaise;
        for (Installment installment : installmentsToBePaid) {
            remainingAmountPaise = installment.pay(remainingAmountPaise);
        }

        user.setOutstandingAmountPaise(calculateOutstandingAmountPaise(userId));
    }

    public void printReport(String userId) {
        System.out.println(report(userId));
        System.out.println();
    }

    public Report report(String userId) {
        assertUserExist(userId, usersById.keySet());
        User user = usersById.get(userId);
        long creditLimit = user.getCreditLimitPaise();
        long availableCreditLimit = user.getAvailableCreditLimitPaise();
        long outstandingAmountPaise = user.getOutstandingAmountPaise();

        LocalDate now = LocalDate.now(clock);
        List<Report.OverDueInstallment> overDues = streamOfDueInstallments(userId)
                .filter(ist -> ist.getDueDate().isBefore(now))
                .map(Report.OverDueInstallment::from)
                .toList();
        return new Report(userId, creditLimit, availableCreditLimit, outstandingAmountPaise, overDues);
    }

    private long calculateOutstandingAmountPaise(String userId) {
        return streamOfDueInstallments(userId)
                .map(Installment::getOutstandingAmount)
                .mapToLong(Long::longValue)
                .sum();
    }

    private void reconcileUserStatus(User user) {
        boolean shouldBlock = overDueCount(user.getId(), LocalDate.now(clock)) >= 3;
        if (shouldBlock) {
            user.setUserStatus(UserStatus.BLOCKED);
        }
    }

    private long overDueCount(String userId, LocalDate date) {
        return dues(userId, date).size();
    }

    public List<Due> dues(String userId, LocalDate date) {
        return streamOfDueInstallments(userId)
                .filter(not(installment -> installment.getDueDate().isAfter(date)))
                .map(Mapper::dueFrom)
                .toList();
    }

    private Stream<Installment> streamOfDueInstallments(String userId) {
        return installmentsByUserId.getOrDefault(userId, List.of()).stream()
                .filter(Installment::isDue)
                .sorted(Comparator.comparing(Installment::getDueDate));
    }

    private void storeInstallments(String userId, List<Installment> installments) {
        for (Installment installment : installments) {
            installmentsByUserId.putIfAbsent(userId, new ArrayList<>());
            installmentsByUserId.get(userId).add(installment);
        }
    }

    private static List<Installment> createInstallments(int nofInstallments, Purchase purchase) {
        long splitAmount = (purchase.amountPaise() / nofInstallments);

        List<Installment> installments = new ArrayList<>();
        for (int i = 1; i <= nofInstallments; i++) {
            long installmentAmount = splitAmount + ((i == nofInstallments) ? purchase.amountPaise() % nofInstallments : 0);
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
