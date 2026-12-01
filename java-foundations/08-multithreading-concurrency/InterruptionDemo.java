import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Shows cooperative interruption and restoring the interrupted status.
 */
public class InterruptionDemo {
    public static boolean demonstrate() throws InterruptedException {
        CountDownLatch aboutToSleep = new CountDownLatch(1);
        AtomicBoolean restoredStatus = new AtomicBoolean();
        Thread worker = new Thread(() -> {
            aboutToSleep.countDown();
            try {
                Thread.sleep(10_000);
            } catch (InterruptedException exception) {
                System.out.println("Worker caught InterruptedException and will stop cooperatively.");
                Thread.currentThread().interrupt();
            }
            restoredStatus.set(Thread.currentThread().isInterrupted());
        }, "interruptible-worker");

        worker.start();
        aboutToSleep.await();
        worker.interrupt();
        worker.join(2_000);
        if (worker.isAlive()) {
            throw new IllegalStateException("Interrupted worker did not terminate");
        }
        System.out.println("Interrupt status restored in worker: " + restoredStatus.get());
        return restoredStatus.get();
    }
}
