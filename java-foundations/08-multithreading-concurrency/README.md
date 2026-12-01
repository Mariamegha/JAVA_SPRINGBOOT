# Day 8 - Java Multithreading and Concurrency

This standalone console module introduces Java threads, coordination,
thread-safe state, executors, futures and concurrent collections. It uses only
the Java standard library. Run its `Main` class to see the examples and their
runtime checks.

## Why concurrency matters

A Java program may have multiple threads making progress during overlapping
periods. Threads can share memory, which makes coordination important: a value
that one thread changes is not automatically safe or immediately visible to
another thread. Correct concurrent code needs clear rules for visibility,
atomicity and ordering.

## Creating and starting threads

`ThreadCreationDemo.java` presents three common forms:

- Extend `Thread` and implement `run()`.
- Pass a `Runnable` to a `Thread`.
- Pass a lambda when a `Runnable` is the only abstract method.

Call `start()` to ask the JVM to schedule a new thread that invokes `run()`.
Calling `run()` directly is an ordinary method call on the current thread; it
does not create another thread. Extending `Thread` is useful for learning, but
in application code, separate the task (`Runnable`/`Callable`) from how it is
scheduled.

## Lifecycle and observation

`ThreadLifecycleDemo.java` prints the `NEW`, active and `TERMINATED` observations
along with `isAlive()` and a thread name. The exact observed state can change
quickly. Java's `RUNNABLE` state includes a thread that is ready to run and one
that is currently running; it does not prove that the thread is currently
executing on a CPU.

`SleepJoinDemo.java` uses `sleep()` to pause a worker and `join()` so the main
thread waits for its completion. Sleep duration is a minimum pause, not a
precise scheduling promise. Joining gives the caller a clear point after the
worker has completed.

## Race conditions, monitors and visibility

`RaceConditionDemo.java` runs several workers against an ordinary `int`.
`value++` is a read, a calculation and a write, not one indivisible operation.
The example occasionally yields between its read and write to make
interleaving easier to observe. Updates can overwrite each other. The total may
be lower than expected, but the demonstration does not claim that every run
must lose updates; `yield()` is only a scheduling hint, and timing, runtime
behavior and scheduling affect the result.

`SynchronizationDemo.java` uses a `synchronized` method to protect a counter
and checks its exact final result after all workers are joined. A synchronized
block can protect a smaller region using the same monitor rule. Acquiring and
releasing the same monitor establishes both mutual exclusion and visibility.

`VolatileDemo.java` uses a `volatile` stop flag. A write to the flag becomes
visible to another thread that reads it, so the worker can finish cooperatively.
`volatile` does **not** make compound actions such as `count++` atomic and does
not replace locking when multiple operations must be protected together.

`AtomicDemo.java` validates `AtomicInteger.incrementAndGet()` across multiple
threads and illustrates `compareAndSet(expected, update)`. Atomic variables
provide atomic operations on one value; they are not a general transaction
mechanism for several related fields.

`LockDemo.java` protects its counter using `ReentrantLock`. Code that acquires
an explicit lock should release it in a `finally` block, including when the
critical-section code throws.

## Deadlocks and interruption

`DeadlockDemo.java` does not start a real deadlock. Instead, two workers always
acquire lock A before lock B, an ordering rule that prevents a circular wait in
this example. A deadlock can occur when threads wait indefinitely for locks
held by one another. Common prevention techniques include:

- Acquire multiple locks in one globally consistent order.
- Keep critical sections short and avoid waiting for unrelated work while
  holding a lock.
- Consider timed lock acquisition (`tryLock`) where a bounded wait is useful.

`InterruptionDemo.java` treats interruption as a cooperative request to stop.
Blocking methods such as `sleep()` throw `InterruptedException` and clear the
interrupt flag when they do. If a method cannot propagate the exception, it
often restores the status with `Thread.currentThread().interrupt()` after
handling it, so higher-level code can observe the request.

## Executors, results and asynchronous composition

`ExecutorServiceDemo.java` submits tasks to a fixed-size thread pool and shuts
the pool down in a `finally` block. `shutdown()` rejects new work while allowing
submitted tasks to finish. `awaitTermination()` gives the program a bounded
wait; `shutdownNow()` requests interruption if the normal wait expires.

`CallableFutureDemo.java` shows a `Callable<T>` returning a value through
`Future.get()`. It also demonstrates a timed `get()` and cancellation. A
timeout means the result was not ready before the deadline; cancellation is a
separate request and may rely on the task responding to interruption.

`CompletableFutureDemo.java` demonstrates:

- `supplyAsync()` to start asynchronous work.
- `thenApply()` to transform a result, and `thenAccept()` to consume one.
- `thenCompose()` to chain work that itself returns a future.
- `thenCombine()` to combine independent results.
- `exceptionally()` to recover from an exceptional completion.

Async continuations should handle failures deliberately. Do not assume that
continuations run in a particular order or on a particular thread unless the
chosen API and executor make that guarantee.

## Concurrent collections

`ConcurrentCollectionsDemo.java` uses `ConcurrentHashMap.putIfAbsent()` to
atomically add a value only when a key is absent, and `merge()` to safely update
a per-key count. The example checks the invariant, not which competing thread
wins.

Thread-safe individual map operations do not make a sequence of operations
atomic. If a workflow must test a condition and then make a related update as
one indivisible action, use an appropriate atomic map operation such as
`compute`, `computeIfAbsent` or `merge`, or protect the whole workflow with a
separate lock.

## Thread-safety best practices

1. Prefer immutable data and local variables when possible.
2. Share mutable state only with an explicit synchronization or atomicity plan.
3. Keep locks scoped and always release explicit locks in `finally`.
4. Prefer executors and task abstractions over creating many raw threads.
5. Shut down executors and join threads; avoid leaving background work running.
6. Use interruption cooperatively. Do not swallow `InterruptedException`.
7. Avoid relying on thread scheduling or console output order.
8. Use concurrent collections for their documented atomic operations, not as
   an assumption that an entire multi-step algorithm is atomic.
9. Keep concurrency tests based on guaranteed invariants; race outcomes are
   nondeterministic.

## Demonstrations

| File | Main idea |
|---|---|
| `ThreadCreationDemo.java` | `Thread`, `Runnable`, lambda, `start()` and `run()` |
| `ThreadLifecycleDemo.java` | State, `isAlive()`, thread names, `RUNNABLE` |
| `SleepJoinDemo.java` | `sleep()` and `join()` |
| `RaceConditionDemo.java` | Lost updates are possible with a shared unsynchronized counter |
| `SynchronizationDemo.java` | Synchronized method/block and exact counter check |
| `VolatileDemo.java` | Visible, safely stoppable worker flag |
| `AtomicDemo.java` | `AtomicInteger`, `incrementAndGet()` and `compareAndSet()` |
| `LockDemo.java` | `ReentrantLock` and `try/finally` unlocking |
| `DeadlockDemo.java` | Consistent lock ordering, without hanging the module |
| `InterruptionDemo.java` | Cooperative cancellation and restored interrupt status |
| `ExecutorServiceDemo.java` | Fixed pool, orderly shutdown and bounded termination wait |
| `CallableFutureDemo.java` | Return values, timed wait and cancellation |
| `CompletableFutureDemo.java` | Async stages, composition, combination and recovery |
| `ConcurrentCollectionsDemo.java` | `ConcurrentHashMap` per-key operations |
| `Main.java` | Runs all sections and fails on violated deterministic checks |

## Common interview questions

1. **What is the difference between `start()` and `run()`?** `start()` starts
   a new thread of execution; a direct `run()` call runs on the caller's thread.
2. **What does `RUNNABLE` mean?** The thread may be ready for CPU time or
   currently running; it does not distinguish those two conditions.
3. **What is a race condition?** A result depends on the timing/interleaving of
   operations on shared state, and an operation such as `count++` can lose
   updates when not coordinated.
4. **What does `synchronized` provide?** Mutual exclusion for a monitor and
   visibility ordering when threads acquire and release that same monitor.
5. **What does `volatile` guarantee?** Visibility and ordering for accesses to
   that variable; it does not make compound read-modify-write operations atomic.
6. **When would you use an atomic class?** For supported atomic updates to an
   individual value, such as a counter or compare-and-set state transition.
7. **Why unlock in `finally`?** It ensures a `ReentrantLock` is released even
   when code in the critical section exits exceptionally.
8. **How can deadlock be prevented?** Use a consistent lock order, minimize
   nested locking, and avoid indefinite waits while holding locks.
9. **What is interruption?** A cooperative cancellation signal. Code should
   stop, propagate `InterruptedException`, or restore the interrupt status when
   it handles the exception locally.
10. **How do `Runnable` and `Callable` differ?** `Runnable` has no result and
    cannot declare checked exceptions; `Callable<T>` returns a value and can
    throw checked exceptions.
11. **What is the difference between `Future` and `CompletableFuture`?**
    `Future` provides a handle for retrieving/cancelling a result; the
    `CompletableFuture` API also supports composing dependent asynchronous stages.
12. **Are all `ConcurrentHashMap` workflows atomic?** No. Its documented
    operations are thread-safe, but separate calls do not automatically form
    one atomic multi-step transaction.

## Compile and run on Windows CMD

Run these commands from the repository root. The output folder isolates this
module's default-package classes from every other lesson.

```cmd
if not exist out\day8 mkdir out\day8
javac -d out\day8 java-foundations\08-multithreading-concurrency\*.java
java -cp out\day8 Main
```

The final line should report that all Day 8 demonstrations and checks completed
successfully. Individual `PASS` lines show which deterministic checks were
verified. The race-condition section reports its actual count; either the
expected or a lower result is valid for this nondeterministic demonstration.
