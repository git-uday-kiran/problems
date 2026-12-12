package problems.buy_now_pay_later;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        System.out.println(" --- Buy Now Pay Later --- ");

        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);

        PayLater payLater = new PayLater(clock);
        String userId = payLater.register("Uday Kiran", 100);

        testPurchaseOverlimit(payLater, userId);
        payLater.purchase(userId, 100, 10);

        printDues(payLater.overDues(userId, LocalDate.now().plusMonths(10)));
        payLater.repay(userId, 45);
        printDues(payLater.overDues(userId, LocalDate.now().plusMonths(10)));

        payLater.printReport(userId);

        clock.advance(Duration.ofDays(6 * 30));
        System.out.println(LocalDate.now(clock));
        payLater.printReport(userId);


    }

    private static void printDues(Collection<OverDue> overDues) {
        System.out.println("--- Dues ---");
        for (OverDue overDue : overDues) {
            System.out.println(overDue);
        }
        System.out.println();
    }

    private static void testPurchaseOverlimit(PayLater payLater, String userId) {
        tryAction(() -> payLater.purchase(userId, 10000, 2));
    }

    private static void tryAction(Runnable runnable) {
        try {
            runnable.run();
        } catch (PayLaterException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }
    }
}
