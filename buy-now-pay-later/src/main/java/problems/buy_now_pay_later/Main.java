package problems.buy_now_pay_later;

public class Main {
    public static void main(String[] args) {
        System.out.println(" --- Buy Now Pay Later --- ");

        PayLater payLater = new PayLater();
        String userId = payLater.register("Uday Kiran", 1000);

        testPurchaseOverlimit(payLater, userId);
        payLater.purchase(userId, 100, 10);
        payLater.repay(userId, 100);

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
