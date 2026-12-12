package problems.buy_now_pay_later;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;

public class Main {
    public static void main(String[] args) {
        System.out.println(" --- Buy Now Pay Later --- ");

        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);

        PayLater payLater = new PayLater(clock);
        String userId = payLater.register("Uday Kiran", 100);

        testPurchaseOverlimit(payLater, userId);
        payLater.purchase(userId, 100, 10);
        payLater.printReport(userId);

        payLater.repay(userId, 25);
        payLater.printReport(userId);

        clock.advance(Duration.ofDays(6 * 30));
        payLater.printReport(userId);

        testPurchase(payLater, userId, 1, 1);

        payLater.repay(userId, 75);
        payLater.printReport(userId);


    }


    private static void testPurchaseOverlimit(PayLater payLater, String userId) {
        testPurchase(payLater, userId, 10000, 2);
    }

    private static void testPurchase(PayLater payLater, String userId, int amountPaise, int noOfInstallments) {
        System.out.println("Purchasing: " + amountPaise);
        tryAction(() -> payLater.purchase(userId, amountPaise, noOfInstallments));
    }

    private static void tryAction(Runnable runnable) {
        try {
            runnable.run();
        } catch (PayLaterException exception) {
            System.out.println("Rejected: " + exception.getMessage());
            System.out.println();
        }
    }
}
