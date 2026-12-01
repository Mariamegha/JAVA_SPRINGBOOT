/**
 * Protects a shared counter with a synchronized method.
 */
public class SynchronizationDemo {
    private static final int THREAD_COUNT = 4;
    private static final int INCREMENTS_PER_THREAD = 100_000;

    public static boolean demonstrate() throws InterruptedException {
        SynchronizedCounter counter = new SynchronizedCounter();
        Thread[] workers = new Thread[THREAD_COUNT];

        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                for (int increment = 0; increment < INCREMENTS_PER_THREAD; increment++) {
                    if (increment % 2 == 0) {
                        counter.increment();
                    } else {
                        counter.incrementWithBlock();
                    }
                }
            }, "synchronized-counter-" + i);
            workers[i].start();
        }

        for (Thread worker : workers) {
            worker.join();
        }

        int expected = THREAD_COUNT * INCREMENTS_PER_THREAD;
        System.out.println("Synchronized method result: " + counter.getValue());
        System.out.println("The same shared value was also updated inside synchronized(this).");
        return counter.getValue() == expected;
    }

    private static class SynchronizedCounter {
        private int value;

        private synchronized void increment() {
            value++;
        }

        private void incrementWithBlock() {
            synchronized (this) {
                value++;
            }
        }

        private synchronized int getValue() {
            return value;
        }
    }
}
