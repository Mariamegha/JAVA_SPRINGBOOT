import java.util.concurrent.locks.ReentrantLock;

/**
 * Uses a ReentrantLock and guarantees unlock in a finally block.
 */
public class LockDemo {
    private static final int THREAD_COUNT = 4;
    private static final int INCREMENTS_PER_THREAD = 50_000;

    public static boolean demonstrate() throws InterruptedException {
        LockedCounter counter = new LockedCounter();
        Thread[] workers = new Thread[THREAD_COUNT];

        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                for (int increment = 0; increment < INCREMENTS_PER_THREAD; increment++) {
                    counter.increment();
                }
            }, "locked-counter-" + i);
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }

        int expected = THREAD_COUNT * INCREMENTS_PER_THREAD;
        System.out.println("ReentrantLock counter result: " + counter.getValue());
        return counter.getValue() == expected;
    }

    private static class LockedCounter {
        private final ReentrantLock lock = new ReentrantLock();
        private int value;

        private void increment() {
            lock.lock();
            try {
                value++;
            } finally {
                lock.unlock();
            }
        }

        private int getValue() {
            lock.lock();
            try {
                return value;
            } finally {
                lock.unlock();
            }
        }
    }
}
