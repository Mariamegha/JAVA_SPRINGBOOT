import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates lock-order prevention without starting an actual deadlock.
 */
public class DeadlockDemo {
    public static boolean demonstrate() throws InterruptedException {
        SafeTwoLockTask task = new SafeTwoLockTask();
        Thread first = new Thread(task, "lock-order-worker-1");
        Thread second = new Thread(task, "lock-order-worker-2");
        first.start();
        second.start();
        first.join(2_000);
        second.join(2_000);

        if (first.isAlive() || second.isAlive()) {
            first.interrupt();
            second.interrupt();
            throw new IllegalStateException("Workers did not finish using the consistent lock order");
        }

        System.out.println("Both workers acquired lock A and then lock B; no deadlock was started.");
        return task.getOperations() == 2_000;
    }

    private static class SafeTwoLockTask implements Runnable {
        private final Object lockA = new Object();
        private final Object lockB = new Object();
        private final AtomicInteger operations = new AtomicInteger();

        @Override
        public void run() {
            for (int i = 0; i < 1_000; i++) {
                synchronized (lockA) {
                    synchronized (lockB) {
                        operations.incrementAndGet();
                    }
                }
            }
        }

        private int getOperations() {
            return operations.get();
        }
    }
}
