package problems.buy_now_pay_later;

import java.time.Clock;
import java.time.LocalDate;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        System.out.println(" --- Buy Now Pay Later --- ");

        PayLater payLater = new PayLater(Clock.systemDefaultZone());
        String userId = payLater.register("Uday Kiran", 1000);

        testPurchaseOverlimit(payLater, userId);
        payLater.purchase(userId, 100, 10);

        printDues(payLater.dues(userId, LocalDate.now().plusMonths(10)));
        payLater.repay(userId, 45);
        printDues(payLater.dues(userId, LocalDate.now().plusMonths(10)));

        payLater.printReport(userId);


    }

    private static void printDues(Collection<Due> dues) {
        System.out.println("--- Dues ---");
        for (Due due : dues) {
            System.out.println(due);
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
