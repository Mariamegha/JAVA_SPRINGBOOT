import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/**
 * Runs the Day 8 multithreading demonstrations and their validation checks.
 */
public class Main {
    public static void main(String[] args)
            throws InterruptedException, ExecutionException, TimeoutException {
        heading("1. Creating threads");
        check(ThreadCreationDemo.demonstrate(),
                "Thread, Runnable, lambda Runnable, and run() versus start() work as described");

        heading("2. Thread lifecycle");
        check(ThreadLifecycleDemo.demonstrate(),
                "Thread state, liveness, names, and termination are observable");

        heading("3. Sleep and join");
        check(SleepJoinDemo.demonstrate(),
                "join() waits for the worker to finish");

        heading("4. Race condition");
        check(RaceConditionDemo.demonstrate(),
                "Unsynchronized counter completed; its result is intentionally nondeterministic");

        heading("5. Synchronization");
        check(SynchronizationDemo.demonstrate(),
                "Synchronized counter reaches the exact expected total");

        heading("6. Volatile visibility");
        check(VolatileDemo.demonstrate(),
                "Volatile stop request becomes visible and the worker terminates");

        heading("7. Atomic variables");
        check(AtomicDemo.demonstrate(),
                "Atomic increments and compareAndSet produce the expected values");

        heading("8. Explicit locks");
        check(LockDemo.demonstrate(),
                "ReentrantLock protects the shared counter and is always unlocked");

        heading("9. Deadlock prevention");
        check(DeadlockDemo.demonstrate(),
                "Consistent lock ordering allows both workers to complete");

        heading("10. Interruption");
        check(InterruptionDemo.demonstrate(),
                "Interrupted worker handles the request and restores its interrupt status");

        heading("11. ExecutorService");
        check(ExecutorServiceDemo.demonstrate(),
                "Fixed-pool tasks finish and the executor shuts down");

        heading("12. Callable and Future");
        check(CallableFutureDemo.demonstrate(),
                "Future returns a Callable result and demonstrates timeout cancellation");

        heading("13. CompletableFuture");
        check(CompletableFutureDemo.demonstrate(),
                "Async stages, composition, combination, and exception handling work");

        heading("14. Concurrent collections");
        check(ConcurrentCollectionsDemo.demonstrate(),
                "ConcurrentHashMap operations preserve their documented per-key guarantees");

        System.out.println("\nAll Day 8 demonstrations and checks completed successfully.");
    }

    private static void heading(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("Check failed: " + description);
        }
        System.out.println("PASS: " + description);
    }
}
