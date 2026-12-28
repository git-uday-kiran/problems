package problems.delay_queue;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public record ScheduleInfo(ZonedDateTime runAt) implements Delayed {
    @Override
    public int compareTo(Delayed obj) {
        if (!(obj instanceof ScheduleInfo(ZonedDateTime at))) {
            throw new IllegalStateException("Object is not a ScheduleInfo: " + obj);
        }
        return this.runAt.compareTo(at);
    }

    @Override
    public long getDelay(TimeUnit unit) {
        long nowEpoch = Instant.now().toEpochMilli();
        long runAtEpoch = runAt.toInstant().toEpochMilli();
        long delay = (runAtEpoch - nowEpoch);
        return unit.convert(delay, TimeUnit.MILLISECONDS);
    }
}
