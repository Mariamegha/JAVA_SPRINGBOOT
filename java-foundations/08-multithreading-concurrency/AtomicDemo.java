import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates atomic read-modify-write operations.
 */
public class AtomicDemo {
    private static final int THREAD_COUNT = 4;
    private static final int INCREMENTS_PER_THREAD = 50_000;

    public static boolean demonstrate() throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        Thread[] workers = new Thread[THREAD_COUNT];

        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                for (int increment = 0; increment < INCREMENTS_PER_THREAD; increment++) {
                    counter.incrementAndGet();
                }
            }, "atomic-counter-" + i);
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }

        AtomicInteger state = new AtomicInteger(10);
        boolean updated = state.compareAndSet(10, 11);
        boolean rejectedStaleValue = !state.compareAndSet(10, 12);
        int expected = THREAD_COUNT * INCREMENTS_PER_THREAD;
        System.out.println("Atomic increment result: " + counter.get());
        System.out.println("compareAndSet changed 10 to " + state.get()
                + "; a stale expected value was rejected.");
        System.out.println("A plain value++ is a read, add, and write; those steps are not one atomic operation.");
        return counter.get() == expected
                && updated
                && rejectedStaleValue
                && state.get() == 11;
    }
}
