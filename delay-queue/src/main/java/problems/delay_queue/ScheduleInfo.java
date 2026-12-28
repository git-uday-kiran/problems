package problems.delay_queue;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public record ScheduleInfo(Instant runAt) implements Delayed {
    @Override
    public int compareTo(Delayed obj) {
        if (!(obj instanceof ScheduleInfo(Instant at))) {
            throw new IllegalStateException("Object is not a ScheduleInfo: " + obj);
        }
        return this.runAt.compareTo(at);
    }

    @Override
    public long getDelay(TimeUnit unit) {
        return unit.convert(Duration.between(Instant.now(), this.runAt));
    }
}
