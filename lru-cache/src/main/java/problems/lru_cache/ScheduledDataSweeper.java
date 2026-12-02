package problems.lru_cache;

import java.time.Clock;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public final class ScheduledDataSweeper<T> implements ExpiredDataSweeper<Map<String, KeyData<T>>>, AutoCloseable, Runnable {

    private final Clock clock;
    private final Map<String, KeyData<T>> data;
    private final ReentrantLock sweepLock;
    private final ScheduledExecutorService executorService;
    private volatile boolean isSweepStarted = false;

    public ScheduledDataSweeper(Clock clock, Map<String, KeyData<T>> data, ReentrantLock sweepLock) {
        this.clock = clock;
        this.data = data;
        this.sweepLock = sweepLock;
        this.executorService = Executors.newScheduledThreadPool(1);
    }

    @Override
    public void sweep(Map<String, KeyData<T>> data) {
        sweepLock.lock();
        try {
            data.values().removeIf(v -> v.isExpired(clock));
        } catch (Exception ignored) {
        } finally {
            sweepLock.unlock();
        }
    }

    @Override
    public synchronized void run() {
        if (isSweepStarted) {
            throw new IllegalStateException("Sweeper is already started");
        }
        int seconds = 3;
        executorService.scheduleWithFixedDelay(() -> sweep(this.data), 0, seconds, TimeUnit.SECONDS);
        isSweepStarted = true;
    }

    @Override
    public void close() {
        executorService.shutdownNow();
    }
}
