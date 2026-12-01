/**
 * Makes unsynchronized shared counter updates visible without requiring a failure.
 */
public class RaceConditionDemo {
    private static final int THREAD_COUNT = 4;
    private static final int INCREMENTS_PER_THREAD = 250_000;

    public static boolean demonstrate() throws InterruptedException {
        UnsafeCounter counter = new UnsafeCounter();
        Thread[] workers = new Thread[THREAD_COUNT];

        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                for (int increment = 0; increment < INCREMENTS_PER_THREAD; increment++) {
                    counter.increment(increment);
                }
            }, "racy-counter-" + i);
            workers[i].start();
        }

        for (Thread worker : workers) {
            worker.join();
        }

        int expected = THREAD_COUNT * INCREMENTS_PER_THREAD;
        int actual = counter.getValue();
        System.out.println("Expected " + expected + " increments; observed " + actual + ".");
        System.out.println("A lower total is a possible lost-update outcome, not a guaranteed one.");
        return actual >= 0 && actual <= expected;
    }

    private static class UnsafeCounter {
        private int value;

        private void increment(int sequence) {
            int currentValue = value;
            if (sequence % 1_000 == 0) {
                Thread.yield();
            }
            value = currentValue + 1;
        }

        private int getValue() {
            return value;
        }
    }
}
