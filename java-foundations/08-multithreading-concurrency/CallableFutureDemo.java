import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Gets a Callable result and cancels work that exceeds a short timeout.
 */
public class CallableFutureDemo {
    public static boolean demonstrate()
            throws InterruptedException, ExecutionException, TimeoutException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        boolean timedOutAndCancelled = false;

        try {
            Callable<Integer> calculation = () -> 6 * 7;
            Future<Integer> result = executor.submit(calculation);
            int answer = result.get(2, TimeUnit.SECONDS);
            System.out.println("Callable returned " + answer + " through Future.get().");

            CountDownLatch slowTaskGate = new CountDownLatch(1);
            Future<Integer> slowTask = executor.submit(() -> {
                slowTaskGate.await();
                return 1;
            });
            try {
                slowTask.get(20, TimeUnit.MILLISECONDS);
            } catch (TimeoutException exception) {
                timedOutAndCancelled = slowTask.cancel(true);
                System.out.println("A timed get expired; cancellation requested.");
            }

            try {
                slowTask.get();
            } catch (CancellationException expectedCancellation) {
                System.out.println("Future reports that the slow task was cancelled.");
            }
            return answer == 42 && timedOutAndCancelled && slowTask.isCancelled();
        } finally {
            executor.shutdownNow();
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                throw new IllegalStateException("Callable/Future executor did not terminate");
            }
        }
    }
}
