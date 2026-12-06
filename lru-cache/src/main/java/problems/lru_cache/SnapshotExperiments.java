package problems.lru_cache;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SnapshotExperiments {
    public static void main(String[] args) throws InterruptedException {
//        test(new ArrayList<>());
//        test(new CopyOnWriteArrayList<>()); // Sum should increase till 10 seconds and stops stable after 10 seconds
        testAtomicReference();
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

    static AtomicReference<Map<String, Config>> configs = new AtomicReference<>();
    static Random random = new Random();

    private static void testAtomicReference() throws InterruptedException {
        Thread t1 = Thread.ofPlatform().start(() -> {
            for (int i = 0; i < 10; i++) {
                addConfig(configName(i), randomeConfig());
                sleep(1000);
            }
        });
        Thread t2 = Thread.ofPlatform().start(() -> {
            for (int i = 0; i < 10; i++) {
//                String configName = configName(i);
//                Config config = getConfig(configName);
//                if (config != null) {
//                    System.out.println(configName + " : " + config);
//                }
//                sleep(200);

                System.out.println("\rconfigs.get() = " + SnapshotExperiments.configs.get());

                if (i == 9) {
                    i = 0;
                }
            }
        });

        t1.join();
        t2.join();
    }

    private static String configName(int number) {
        return "staging-" + number;
    }

    private static Config randomeConfig() {
        return new Config(Map.of("key", random.nextInt()));
    }

    private static Config getConfig(String configName) {
        Map<String, Config> configs = SnapshotExperiments.configs.get();
        if (configs == null) {
            return null;
        }
        return configs.get(configName);
    }

    private static void addConfig(String configName, Config config) {
        configs.updateAndGet(oldConfigs -> {
            HashMap<String, Config> newConfigs = new HashMap<>();
            if (oldConfigs != null) {
                newConfigs.putAll(oldConfigs);
            }
            newConfigs.put(configName, config);
            return newConfigs;
        });
    }

    record Config(Map<String, Object> keyValues) {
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
