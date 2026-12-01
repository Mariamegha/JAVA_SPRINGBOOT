import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Submits tasks to a fixed-size pool and shuts it down reliably.
 */
public class ExecutorServiceDemo {
    public static boolean demonstrate() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        AtomicInteger completed = new AtomicInteger();
        CountDownLatch tasksFinished = new CountDownLatch(3);

        try {
            for (int i = 1; i <= 3; i++) {
                final int taskNumber = i;
                executor.execute(() -> {
                    System.out.println("Pool task " + taskNumber + " ran on "
                            + Thread.currentThread().getName());
                    completed.incrementAndGet();
                    tasksFinished.countDown();
                });
            }
            tasksFinished.await();
        } finally {
            executor.shutdown();
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                executor.shutdownNow();
                if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("Executor did not terminate");
                }
            }
        }

        System.out.println("Completed pool tasks: " + completed.get());
        return completed.get() == 3 && executor.isTerminated();
    }
}
