import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Shows common thread creation forms and the difference between start() and run().
 */
public class ThreadCreationDemo {
    public static boolean demonstrate() throws InterruptedException {
        AtomicBoolean threadSubclassRan = new AtomicBoolean();
        AtomicBoolean runnableRan = new AtomicBoolean();
        AtomicBoolean lambdaRan = new AtomicBoolean();
        AtomicBoolean directRunStayedOnMain = new AtomicBoolean();

        Thread subclassThread = new WorkerThread(threadSubclassRan);
        Thread runnableThread = new Thread(
                new WorkerTask(runnableRan), "runnable-worker");
        Thread lambdaThread = new Thread(
                (Runnable) () -> lambdaRan.set(true), "lambda-worker");

        subclassThread.start();
        runnableThread.start();
        lambdaThread.start();

        subclassThread.join();
        runnableThread.join();
        lambdaThread.join();

        Thread callingThread = Thread.currentThread();
        Runnable task = () -> directRunStayedOnMain.set(
                Thread.currentThread() == callingThread);
        task.run();

        System.out.println("start() created separate workers; run() above executed on "
                + callingThread.getName());
        return threadSubclassRan.get()
                && runnableRan.get()
                && lambdaRan.get()
                && directRunStayedOnMain.get();
    }

    private static class WorkerTask implements Runnable {
        private final AtomicBoolean ran;

        private WorkerTask(AtomicBoolean ran) {
            this.ran = ran;
        }

        @Override
        public void run() {
            ran.set(true);
            System.out.println("Runnable task ran on " + Thread.currentThread().getName());
        }
    }

    private static class WorkerThread extends Thread {
        private final AtomicBoolean ran;

        private WorkerThread(AtomicBoolean ran) {
            super("thread-subclass-worker");
            this.ran = ran;
        }

        @Override
        public void run() {
            ran.set(true);
            System.out.println("Thread subclass ran on " + Thread.currentThread().getName());
        }
    }
}
