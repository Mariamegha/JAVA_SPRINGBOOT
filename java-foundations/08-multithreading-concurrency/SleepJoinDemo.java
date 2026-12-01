import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Demonstrates a timed pause and waiting for a worker with join().
 */
public class SleepJoinDemo {
    public static boolean demonstrate() throws InterruptedException {
        AtomicBoolean finished = new AtomicBoolean();
        Thread worker = new Thread(() -> {
            System.out.println("Worker: starting a short task");
            try {
                Thread.sleep(100);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println("Worker: task finished");
            finished.set(true);
        }, "sleep-worker");

        worker.start();
        System.out.println("Main: waiting for the worker with join()");
        worker.join();
        System.out.println("Main: worker has finished");
        return finished.get() && !worker.isAlive();
    }
}
