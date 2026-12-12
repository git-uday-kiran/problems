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
    private final KeyLocker userIdsLocker;
    private final Map<String, User> usersById;
    private final Map<String, Collection<Purchase>> purchasesByUserId;
    private final Map<String, Collection<Installment>> installmentsByUserId;


    public PayLater(Clock clock) {
        this.clock = clock;
        this.userIdsLocker = new KeyLocker();
        this.usersById = new ConcurrentHashMap<>();
        this.purchasesByUserId = new ConcurrentHashMap<>();
        this.installmentsByUserId = new ConcurrentHashMap<>();
    }

    public String register(String username, long creditLimitPaise) {
        String userId = IdGenerator.generateId("U-");
        User newUser = new User(userId, username, creditLimitPaise);
        usersById.put(userId, newUser);
        return userId;
    }

    public void purchase(String userId, long amountPaise, int noOfInstallments) {
        try (var ignored = userIdsLocker.lock(userId)) {
            LocalDate now = LocalDate.now(clock);

            assertUserExist(userId, usersById.keySet());
            User user = usersById.get(userId);
            reconcileUserStatus(user, now);
            assertUserActive(user);
            assertNoOfInstallments(noOfInstallments);
            assertDeductDoesNotExceedAvailableCreditLimit(user.getAvailableCreditLimitPaise(), amountPaise);

            long outstandingAmountPaise = (user.getOutstandingAmountPaise() + amountPaise);
            user.setOutstandingAmountPaise(outstandingAmountPaise);

            Purchase purchase = new Purchase(IdGenerator.generateId("P-"), amountPaise, now);
            purchasesByUserId.putIfAbsent(userId, new ArrayList<>());
            purchasesByUserId.get(userId).add(purchase);

            storeInstallments(userId, createInstallments(noOfInstallments, purchase));
        }
    }


    public long repay(String userId, long amountPaise) {
        try (var ignored = userIdsLocker.lock(userId)) {
            LocalDate now = LocalDate.now(clock);

            assertUserExist(userId, usersById.keySet());
            User user = usersById.get(userId);

            List<Installment> installmentsToBePaid = streamOfNotPaidInstallments(userId).toList();
            long remainingAmountPaise = amountPaise;
            for (Installment installment : installmentsToBePaid) {
                remainingAmountPaise = installment.pay(remainingAmountPaise);
            }

            user.setOutstandingAmountPaise(calculateOutstandingAmountPaise(userId));
            reconcileUserStatus(user, now);
            return remainingAmountPaise;
        }
    }

    public void printReport(String userId) {
        String report = """
                --- REPORT ---
                Date: %s
                %s""".formatted(LocalDate.now(clock), report(userId));
        System.out.println(report);
    }

    public Report report(String userId) {
        try (var ignored = userIdsLocker.lock(userId)) {
            assertUserExist(userId, usersById.keySet());
            User user = usersById.get(userId);
            reconcileUserStatus(user, LocalDate.now(clock));

            long creditLimit = user.getCreditLimitPaise();
            long availableCreditLimit = user.getAvailableCreditLimitPaise();
            long outstandingAmountPaise = user.getOutstandingAmountPaise();

            List<Report.UnpaidInstallment> unpaidInstallments = streamOfNotPaidInstallments(userId)
                    .filter(not(Installment::isFullyPaid))
                    .map(Report.UnpaidInstallment::from)
                    .toList();
            return new Report(userId, user.getUserStatus().name(), creditLimit, availableCreditLimit, outstandingAmountPaise, unpaidInstallments);
        }
    }

    private long calculateOutstandingAmountPaise(String userId) {
        return streamOfNotPaidInstallments(userId)
                .map(Installment::getOutstandingAmount)
                .mapToLong(Long::longValue)
                .sum();
    }

    private void reconcileUserStatus(User user, LocalDate date) {
        boolean shouldBlock = overDueCount(user.getId(), date) >= 3;
        if (shouldBlock) {
            user.setUserStatus(UserStatus.BLOCKED);
        } else {
            user.setUserStatus(UserStatus.ACTIVE);
        }
    }

    private long overDueCount(String userId, LocalDate date) {
        return overDues(userId, date).size();
    }

    private List<OverDue> overDues(String userId, LocalDate date) {
        return streamOfOverDueInstallments(userId, date)
                .map(Mapper::dueFrom)
                .toList();
    }

    private Stream<Installment> streamOfOverDueInstallments(String userId, LocalDate date) {
        return installmentsByUserId.getOrDefault(userId, List.of()).stream()
                .filter(ist -> ist.isOverdue(date))
                .sorted(Comparator.comparing(Installment::getDueDate));
    }

    private Stream<Installment> streamOfNotPaidInstallments(String userId) {
        return installmentsByUserId.getOrDefault(userId, List.of()).stream()
                .filter(not(Installment::isFullyPaid))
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

}
