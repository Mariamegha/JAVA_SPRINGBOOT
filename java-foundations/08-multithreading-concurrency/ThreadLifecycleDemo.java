import java.util.concurrent.CountDownLatch;

/**
 * Observes thread states without assuming that RUNNABLE means it is on a CPU.
 */
public class ThreadLifecycleDemo {
    public static boolean demonstrate() throws InterruptedException {
        CountDownLatch enteredWorker = new CountDownLatch(1);
        CountDownLatch allowWorkerToFinish = new CountDownLatch(1);
        Thread worker = new Thread(() -> {
            enteredWorker.countDown();
            try {
                allowWorkerToFinish.await();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "lifecycle-worker");

        Thread.State beforeStart = worker.getState();
        System.out.println(worker.getName() + " before start: " + beforeStart);
        worker.start();
        enteredWorker.await();
        Thread.State whileWaiting = worker.getState();
        boolean aliveWhileActive = worker.isAlive();
        System.out.println(worker.getName() + " while active: " + whileWaiting
                + ", isAlive=" + aliveWhileActive);

        allowWorkerToFinish.countDown();
        worker.join();
        Thread.State afterJoin = worker.getState();
        System.out.println(worker.getName() + " after join: " + afterJoin
                + ", isAlive=" + worker.isAlive());
        System.out.println("RUNNABLE includes a thread that is ready to run or currently running.");

        return beforeStart == Thread.State.NEW
                && aliveWhileActive
                && !worker.isAlive()
                && afterJoin == Thread.State.TERMINATED;
    }
}
