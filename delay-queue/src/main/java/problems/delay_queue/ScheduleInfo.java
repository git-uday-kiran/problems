package problems.delay_queue;

import java.time.ZonedDateTime;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public record ScheduleInfo(ZonedDateTime runAt) implements Delayed {
    @Override
    public int compareTo(Delayed o) {
        return 0;
    }

    @Override
    public long getDelay(TimeUnit unit) {
        return 0;
    }
}
