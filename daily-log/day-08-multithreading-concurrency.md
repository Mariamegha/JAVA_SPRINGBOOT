# Day 08 - Java Multithreading and Concurrency

## What I learned

- Threads can be created with `Thread` and `Runnable`; `start()` begins a new
  thread while a direct `run()` call executes on the current thread.
- Thread states are observations that can change quickly. `RUNNABLE` includes
  ready-to-run and running states.
- `sleep()` pauses a thread, while `join()` lets one thread wait for another.
- Unsynchronized shared counter updates can lose increments, but the result is
  nondeterministic and may not fail on every run.
- `synchronized`, `volatile`, atomic variables and explicit locks solve
  different coordination problems; visibility alone is not compound-operation
  atomicity.
- Deadlocks can be avoided by consistent lock ordering. Interruption is a
  cooperative request and should not be silently swallowed.
- Executors manage task scheduling and lifecycle. `Callable`/`Future` return
  results, and `CompletableFuture` composes asynchronous stages.
- Concurrent collections provide thread-safe operations, not automatic
  atomicity for arbitrary multi-step workflows.

## What I implemented

- Added the standalone
  `java-foundations/08-multithreading-concurrency/` module with runnable
  examples for thread creation/lifecycle, synchronization, interruption,
  locks, executors, futures, asynchronous composition and concurrent maps.
- Added runtime checks for synchronization, atomics and other deterministic
  guarantees. The race-condition example reports the observed count without
  asserting that every run must lose updates.
- Added a Day 8 README with explanations, best practices, interview questions
  and Windows CMD compile/run commands.

## Checks performed

- Compile only the Day 8 sources into `out/day8` with `javac`.
- Run `Main` from the Day 8 output directory and verify its `PASS` checks and
  final success message.
- Race-condition count may vary by execution; no exact result is required.
