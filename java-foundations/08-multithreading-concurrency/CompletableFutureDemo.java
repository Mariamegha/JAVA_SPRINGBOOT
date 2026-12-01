import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Chains, composes, combines, and handles asynchronous results.
 */
public class CompletableFutureDemo {
    public static boolean demonstrate() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        AtomicReference<String> accepted = new AtomicReference<>();

        try {
            CompletableFuture<Integer> number = CompletableFuture
                    .supplyAsync(() -> 20, executor)
                    .thenApply(value -> value * 2);
            CompletableFuture<Void> consumer = number.thenAccept(
                    value -> accepted.set("result=" + value));

            CompletableFuture<Integer> composed = CompletableFuture
                    .supplyAsync(() -> 5, executor)
                    .thenCompose(value -> CompletableFuture.supplyAsync(
                            () -> value + 7, executor));
            CompletableFuture<Integer> combined = number.thenCombine(
                    CompletableFuture.supplyAsync(() -> 2, executor),
                    (left, right) -> left + right);
            CompletableFuture<String> recovered = CompletableFuture
                    .<String>supplyAsync(() -> {
                        throw new IllegalStateException("sample failure");
                    }, executor)
                    .exceptionally(exception -> "recovered");

            CompletableFuture.allOf(consumer, composed, combined, recovered).join();
            System.out.println("thenAccept received: " + accepted.get());
            System.out.println("thenCompose result: " + composed.join());
            System.out.println("thenCombine result: " + combined.join());
            System.out.println("exceptionally result: " + recovered.join());
            return number.join() == 40
                    && "result=40".equals(accepted.get())
                    && composed.join() == 12
                    && combined.join() == 42
                    && "recovered".equals(recovered.join());
        } finally {
            executor.shutdown();
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                executor.shutdownNow();
                if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("CompletableFuture executor did not terminate");
                }
            }
        }
    }
}
