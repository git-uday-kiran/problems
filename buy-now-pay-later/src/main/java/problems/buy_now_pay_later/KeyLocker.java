package problems.buy_now_pay_later;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

import static java.util.Objects.requireNonNullElseGet;

public final class KeyLocker {

    private final Map<String, LockHolder> lockers = new ConcurrentHashMap<>();

    public LockHandler lock(String key) {
        LockHolder currentLockHolder = lockers.compute(key, (k, v) -> {
            LockHolder lockHolder;
            lockHolder = requireNonNullElseGet(v, KeyLocker::newLockHolder);
            lockHolder.acquiredLockCount++;
            return lockHolder;
        });
        currentLockHolder.lock.lock();
        return () -> unlock(key);
    }

    private void unlock(String key) {
        lockers.compute(key, (k, lockHolder) -> {
            if (lockHolder == null) {
                return null;
            }
            lockHolder.acquiredLockCount--;
            lockHolder.lock.unlock();
            return (lockHolder.acquiredLockCount == 0) ? null : lockHolder;
        });
    }

    public interface LockHandler extends AutoCloseable {
        void close();
    }

    private static LockHolder newLockHolder() {
        return new LockHolder(new ReentrantLock());
    }

    static class LockHolder {
        long acquiredLockCount;
        private final ReentrantLock lock;

        LockHolder(ReentrantLock lock) {
            this.lock = lock;
        }
    }

}
