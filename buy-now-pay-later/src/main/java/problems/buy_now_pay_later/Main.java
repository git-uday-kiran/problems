package problems.buy_now_pay_later;

public class Main {
    public static void main(String[] args) {
        System.out.println(" --- Buy Now Pay Later --- ");

        PayLater payLater = new PayLater();
        String userId = payLater.register("Uday Kiran", 1000);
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
