package problems.delay_queue;

import java.util.Set;
import java.util.concurrent.*;

@SuppressWarnings({"FieldCanBeLocal", "ResultOfMethodCallIgnored"})
public final class ScheduledCodeBlockExecutor {

    private final Runnable action;
    private final ExecutorService executorService;
    private final Set<ScheduleInfo> uniqueDelayedScheduleInfos;
    private final DelayQueue<ScheduleInfo> delayedScheduleInfos;

    public ScheduledCodeBlockExecutor(Runnable action) {
        this.action = action;
        this.executorService = Executors.newSingleThreadExecutor();
        this.uniqueDelayedScheduleInfos = ConcurrentHashMap.newKeySet();
        this.delayedScheduleInfos = new DelayQueue<>();

        this.executorService.submit(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    run();
                }
            } catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
            }
        });


        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            executorService.shutdownNow();
            try {
                executorService.awaitTermination(10, TimeUnit.SECONDS);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }));
    }

    public void schedule(ScheduleInfo scheduleInfo) {
        if (uniqueDelayedScheduleInfos.add(scheduleInfo)) {
            delayedScheduleInfos.offer(scheduleInfo);
        }
    }

    private void run() throws InterruptedException {
        ScheduleInfo scheduleInfo = delayedScheduleInfos.take();
        uniqueDelayedScheduleInfos.remove(scheduleInfo);
        try {
            runAction();
        } catch (RuntimeException exception) {
            System.out.println("Scheduled action failed, info: " + scheduleInfo + ", Exception:" + exception.getMessage());
        }
    }

    private void runAction() {
        action.run();
    }
}
