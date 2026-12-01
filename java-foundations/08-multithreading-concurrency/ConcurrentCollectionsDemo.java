import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Shows atomic per-key operations in ConcurrentHashMap.
 */
public class ConcurrentCollectionsDemo {
    private static final int THREAD_COUNT = 4;
    private static final int MERGES_PER_THREAD = 1_000;

    public static boolean demonstrate() throws InterruptedException {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        AtomicReference<Integer> firstResult = new AtomicReference<>();
        AtomicReference<Integer> secondResult = new AtomicReference<>();

        Thread first = new Thread(() -> {
            ready.countDown();
            awaitStart(start);
            firstResult.set(map.putIfAbsent("winner", 1));
        }, "map-put-if-absent-1");
        Thread second = new Thread(() -> {
            ready.countDown();
            awaitStart(start);
            secondResult.set(map.putIfAbsent("winner", 2));
        }, "map-put-if-absent-2");
        first.start();
        second.start();
        ready.await();
        start.countDown();
        first.join();
        second.join();

        Thread[] mergers = new Thread[THREAD_COUNT];
        for (int i = 0; i < mergers.length; i++) {
            mergers[i] = new Thread(() -> {
                for (int merge = 0; merge < MERGES_PER_THREAD; merge++) {
                    map.merge("count", 1, Integer::sum);
                }
            }, "map-merge-" + i);
            mergers[i].start();
        }
        for (Thread merger : mergers) {
            merger.join();
        }

        int expectedCount = THREAD_COUNT * MERGES_PER_THREAD;
        Integer winner = map.get("winner");
        System.out.println("putIfAbsent kept one value: " + winner
                + "; one caller observed an existing value.");
        System.out.println("Atomic merge count: " + map.get("count"));
        System.out.println("Separate map operations do not automatically make a multi-step workflow atomic.");

        return (Integer.valueOf(1).equals(winner) || Integer.valueOf(2).equals(winner))
                && ((firstResult.get() == null) != (secondResult.get() == null))
                && map.get("count") == expectedCount;
    }

    private static void awaitStart(CountDownLatch start) {
        try {
            start.await();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
