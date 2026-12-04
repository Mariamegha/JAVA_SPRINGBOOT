# Day 11 - Java Streams API

This independent console module demonstrates stream pipelines, common
intermediate and terminal operations, collectors, primitive streams and safe
parallel processing using only the Java standard library. The examples use
`Stream.toList()`, so compile with Java 16 or newer (Java 17 is recommended).

## Stream pipeline basics

A stream pipeline has a source, zero or more intermediate operations, and a
terminal operation. Sources can include collections (`collection.stream()`),
arrays (`Arrays.stream(array)`) and explicit values (`Stream.of(...)`).
Intermediate operations such as `filter`, `map` and `sorted` are lazy: they
do not process elements until a terminal operation is invoked. A stream is
single-use; create a new stream from its source for another pipeline.

## Demonstrations

| File | Main ideas |
|---|---|
| `Main.java` | Runs each example and fails if a result check is incorrect |
| `StreamBasicsDemo.java` | Collection, array and `Stream.of` sources; laziness |
| `FilterMapDemo.java` | `filter`, `map`, `skip` and `limit` |
| `FlatMapDemo.java` | Flattening nested collections with `flatMap` |
| `SortingDistinctDemo.java` | `sorted`, `distinct`, `skip` and `limit` |
| `TerminalOperationsDemo.java` | `forEach`, `count`, `min`, `max`, `findFirst`, `anyMatch`, `allMatch` and `noneMatch` |
| `ReduceCollectDemo.java` | `reduce`, numeric `sum`, `toList`, `Collectors.toList`, `toSet` and a mutable collection |
| `GroupingDemo.java` | `groupingBy`, `counting`, `joining` and `partitioningBy` |
| `PrimitiveStreamsDemo.java` | `IntStream.range`, `rangeClosed` and `sum` |
| `ParallelStreamDemo.java` | Thread-safe parallel side effects and ordering guarantees |

`Stream.toList()` returns an unmodifiable list. `Collectors.toList()` does not
promise a particular list implementation or mutability; use an explicit
collection supplier when a mutable collection is required. `Collectors.toSet()`
does not guarantee iteration order.

## Parallel stream notes

Parallel streams may process elements on multiple threads. Avoid shared mutable
state unless the state is designed for concurrency; this example uses a
`ConcurrentLinkedQueue` for a parallel `forEach`. `forEach` does not guarantee
encounter order, whereas `forEachOrdered` preserves encounter order (and can
reduce the benefit of parallel execution). Do not rely on an unordered output
being visibly shuffled on every run.

## Interview revision

- Intermediate operations are lazy; terminal operations trigger traversal and
  produce a result or side effect. A stream cannot be reused after a terminal
  operation.
- `map` transforms each element; `flatMap` transforms each element into a
  stream and flattens those streams into one.
- `reduce` combines elements into one result. Reduction functions used with
  parallel streams should be associative and stateless.
- `mapToInt` and `IntStream.sum()` avoid boxing for integer calculations.
- `groupingBy` groups by a classifier; downstream collectors such as
  `counting()` summarize each group. `partitioningBy` always divides values
  into the `true` and `false` groups.
- `anyMatch`, `allMatch` and `noneMatch` are short-circuiting terminal
  operations. `findFirst` respects encounter order when one exists;
  `findAny` may return any matching element, especially in parallel pipelines.
- Use parallel streams only when the work and data size justify them, and
  ensure operations do not depend on unsafe shared mutable state.

## Compile and run on Windows CMD

Run these commands from the repository root. Compiled classes go into a
Day 11-specific output directory and do not mix with other default-package
lessons.

```cmd
if not exist out\day11 mkdir out\day11
javac -d out\day11 java-foundations\11-streams-api\*.java
java -cp out\day11 Main
```

A successful run ends with
`All Day 11 demonstrations and checks completed successfully.`
