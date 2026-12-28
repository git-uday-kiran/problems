package problems.delay_queue;

import java.util.Set;
import java.util.concurrent.*;
import java.util.function.Consumer;

@SuppressWarnings({"FieldCanBeLocal", "ResultOfMethodCallIgnored"})
public final class ScheduledCodeBlockExecutor {

    private final Consumer<ScheduleInfo> action;
    private final ExecutorService executorService;
    private final Set<ScheduleInfo> uniqueDelayedScheduleInfos;
    private final DelayQueue<ScheduleInfo> delayedScheduleInfos;

    public ScheduledCodeBlockExecutor(Consumer<ScheduleInfo> action) {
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
        try {
            runAction(scheduleInfo);
        } catch (Throwable throwable) {
            System.out.println("Scheduled action failed, info: " + scheduleInfo + ", Throwable:" + throwable.getMessage());
        } finally {
            uniqueDelayedScheduleInfos.remove(scheduleInfo);
        }
    }

    private void runAction(ScheduleInfo scheduleInfo) {
        this.action.accept(scheduleInfo);
    }
}
