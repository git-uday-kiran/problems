package problems.buy_now_pay_later;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" --- Buy Now Pay Later --- ");
//        testFlow();
        testConcurrency();
    }

    private static void testFlow() {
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

    private static void testConcurrency() throws InterruptedException {
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);
        PayLater payLater = new PayLater(clock);

        long creditLimit = 1000;
        String userId = payLater.register("Uday Kiran", creditLimit);
        payLater.printReport(userId);

        int threads = 10000;
        CountDownLatch countDownLatch = new CountDownLatch(threads);
        CountDownLatch completedLatch = new CountDownLatch(threads);

        AtomicLong totalPurchase = new AtomicLong();
        AtomicLong totalRepay = new AtomicLong();

        for (int i = 0; i < threads; i++) {
            boolean shouldPurchase = (i % 2 == 0);

            int amount = i % 5;
            int noOfInstallments = 1 + i % 3;
            Thread.ofPlatform().start(() -> {
                try {
                    countDownLatch.countDown();
                    countDownLatch.await();

                    if (shouldPurchase) {
                        tryAction(() -> {
                            payLater.purchase(userId, amount, noOfInstallments);
                            totalPurchase.addAndGet(amount);
                        });
                    } else {
                        tryAction(() -> {
                            long remainingAmount = payLater.repay(userId, amount);
                            totalRepay.addAndGet(amount - remainingAmount);
                        });
                    }
                } catch (InterruptedException exception) {
                    throw new RuntimeException(exception);
                } finally {
                    completedLatch.countDown();
                }
            });
        }

        completedLatch.await();
        long outstandingAmountPaise = payLater.report(userId).outstandingAmountPaise();
        boolean passed = (outstandingAmountPaise <= creditLimit) && outstandingAmountPaise == (totalPurchase.get() - totalRepay.get());

        System.out.println("outstandingAmountPaise = " + outstandingAmountPaise);
        System.out.println("totalPurchase = " + totalPurchase);
        System.out.println("totalRepay = " + totalRepay);
        System.out.println("Test: " + (passed ? "PASSED" : "FAILED"));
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
        }
    }
}
