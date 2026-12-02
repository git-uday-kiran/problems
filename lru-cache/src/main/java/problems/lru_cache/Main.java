package problems.lru_cache;


import java.time.Clock;
import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws Exception {
//        test1();
        test2();
    }

    private static void test2() throws InterruptedException {
        System.out.println("Started test2...");
        try (LRUCache<Integer> cache1 = new LRUCache<>(10, Clock.systemDefaultZone());
             LRUCache<Integer> cache2 = new LRUCache<>(10, Clock.systemDefaultZone());
             ExecutorService pool1 = Executors.newFixedThreadPool(10);
             ExecutorService pool2 = Executors.newFixedThreadPool(10)) {

            CountDownLatch latch1 = new CountDownLatch(10);
            CountDownLatch latch2 = new CountDownLatch(10);
            CountDownLatch counter = new CountDownLatch(20000);

            for (int i = 0; i < 10_000; i++) {
                int n = i;
                String setKey = "K" + n % 50;
                String getKey = "K" + n % 7;

                pool1.submit(() -> {
                    latch1.countDown();
                    try {
                        latch1.await();
                        cache1.set(setKey, n);
                        cache1.get(getKey);
                        counter.countDown();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });

                pool2.submit(() -> {
                    latch2.countDown();
                    try {
                        latch2.await();
                        cache2.set(setKey, n, Duration.ofSeconds(n % 10));
                        counter.countDown();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
            }

            System.out.println("Submitted all tasks");
            while (counter.getCount() != 0) {
                System.out.print("\rCount: " + counter.getCount());
                sleep(1);
            }
            System.out.println("\rCount: " + counter.getCount());

            pool1.shutdown();
            pool2.shutdown();
            boolean terminatedPool1 = pool1.awaitTermination(1, TimeUnit.DAYS);
            boolean terminatedPool2 = pool2.awaitTermination(1, TimeUnit.DAYS);

            System.out.println("terminatedPool1 = " + terminatedPool1);
            System.out.println("terminatedPool2 = " + terminatedPool2);

            System.out.println("size = " + cache1.size() + " (must be <= 10)");
            sleep(10);
            System.out.println("size = " + cache2.size() + " (must be 0)");
        }
    }

    private static void test1() throws Exception {
        try (Cache<Integer> cache = new LRUCache<>(3, Clock.systemUTC())) {
            cache.set("k1", 1);
            cache.set("k2", 2);
            cache.set("k3", 3, Duration.ofSeconds(3));
            System.out.println("cache = " + cache);

            sleep(3);

            Integer k1 = cache.get("k1").orElse(null);
            Integer k2 = cache.get("k2").orElse(null);
            Integer k3 = cache.get("k3").orElse(null);

            System.out.println("Expect 1 for k1: " + k1);
            System.out.println("Expect 2 for k2: " + k2);
            System.out.println("Expect null for k3: " + k3);

            sleep(1);

            cache.set("k4", 4);
            cache.set("k5", 5);
            k1 = cache.get("k1").orElse(null);
            System.out.println("Expect null for k1: " + k1);

            System.out.println("Expect (k2, k4, k5) cache = " + cache);
        }
    }

    private static void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException ignored) {
        }
    }
}