import java.util.concurrent.CountDownLatch;

/**
 * Uses a volatile flag to communicate a stop request to a worker.
 */
public class VolatileDemo {
    public static boolean demonstrate() throws InterruptedException {
        VolatileWorker workerTask = new VolatileWorker();
        Thread worker = new Thread(workerTask, "volatile-worker");
        worker.start();
        workerTask.awaitStarted();

        Thread.sleep(20);
        workerTask.requestStop();
        worker.join(2_000);
        if (worker.isAlive()) {
            worker.interrupt();
            worker.join(2_000);
        }
        if (worker.isAlive()) {
            throw new IllegalStateException("Volatile worker did not stop within the timeout");
        }

        System.out.println("Worker observed the stop flag after "
                + workerTask.getIterations() + " loop iterations.");
        return workerTask.hasStopped();
    }

    private static class VolatileWorker implements Runnable {
        private final CountDownLatch started = new CountDownLatch(1);
        private volatile boolean running = true;
        private long iterations;

        @Override
        public void run() {
            started.countDown();
            while (running && !Thread.currentThread().isInterrupted()) {
                iterations++;
            }
        }

        private void awaitStarted() throws InterruptedException {
            started.await();
        }

        private void requestStop() {
            running = false;
        }

        private long getIterations() {
            return iterations;
        }

        private boolean hasStopped() {
            return !running;
        }
    }
}
