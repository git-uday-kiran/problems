package problems.delay_queue;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class ScheduledCodeBlockExecutor implements AutoCloseable {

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
        Runtime.getRuntime().addShutdownHook(new Thread(this.executorService::shutdownNow));
    }

    public boolean schedule(ScheduleInfo scheduleInfo) {
        return uniqueDelayedScheduleInfos.add(scheduleInfo) && delayedScheduleInfos.offer(scheduleInfo);
    }

    private void run() throws InterruptedException {
        ScheduleInfo scheduleInfo = delayedScheduleInfos.take();
        try {
            runAction();
        } finally {
            uniqueDelayedScheduleInfos.remove(scheduleInfo);
        }
    }

    private void runAction() {
        action.run();
    }

    @Override
    public void close() {
        this.executorService.close();
    }
}
