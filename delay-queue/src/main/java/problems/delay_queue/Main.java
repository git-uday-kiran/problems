package problems.delay_queue;

import java.time.ZonedDateTime;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" --- Delay Queue Experiment ---");
        ScheduledCodeBlockExecutor executor = new ScheduledCodeBlockExecutor(Main::executorCode);

        ZonedDateTime dateTime = ZonedDateTime.now();
        printDateTime(dateTime);

        ScheduleInfo schedule1 = new ScheduleInfo(dateTime.plusSeconds(5).toInstant());
        ScheduleInfo schedule2 = new ScheduleInfo(dateTime.plusSeconds(5).toInstant());
        ScheduleInfo schedule3 = new ScheduleInfo(dateTime.plusSeconds(6).toInstant());
        ScheduleInfo schedule4 = new ScheduleInfo(dateTime.plusSeconds(10).toInstant());

        executor.schedule(schedule1);
        executor.schedule(schedule2);
        executor.schedule(schedule3);
        executor.schedule(schedule4);

        TimeUnit.SECONDS.sleep(30);
    }

    private static void executorCode(ScheduleInfo info) {
        System.out.println(" --- CODE BLOCK ---");
        System.out.println("Info: " + info);
        ZonedDateTime dateTime = ZonedDateTime.now();
        printDateTime(dateTime);
    }

    private static void printDateTime(ZonedDateTime dateTime) {
        System.out.println("Date Time = " + dateTime);
        System.out.println();
    }
}
