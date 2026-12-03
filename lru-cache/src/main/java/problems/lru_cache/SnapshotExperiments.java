package problems.lru_cache;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

public final class SnapshotExperiments {
    public static void main(String[] args) throws InterruptedException {
//        test(new ArrayList<>());
        test(new CopyOnWriteArrayList<>()); // Sum should increase till 10 seconds and stops stable after 10 seconds
    }

    private static void test(List<Integer> list) throws InterruptedException {
        fill1000Numbers(list);

        Thread t1 = Thread.ofPlatform().start(() -> {
            for (int i = 0; i < 100; i++) {
                long sum = 0;
                for (Integer element : list) {
                    sleep(1);
                    sum += element;
                }
                System.out.println(i + ". sum = " + sum);
                sleep(1000);
            }
        });

        Thread t2 = Thread.ofPlatform().start(() -> {
            for (int i = 0; i < 10; i++) {
                list.add(i);
                sleep(1000);
            }
        });

        t1.join();
        t2.join();
    }

    private static void sleep(int millis) {
        try {
            TimeUnit.MILLISECONDS.sleep(millis);
        } catch (InterruptedException ignored) {
        }
    }

    private static void fill1000Numbers(Collection<Integer> collection) {
        for (int i = 0; i < 1000; i++) {
            collection.add(i);
        }
    }
}
