# Day 11 - Java Streams API

## What I learned

- A stream pipeline has a source, lazy intermediate operations and a terminal
  operation that initiates processing. Streams are single-use.
- `filter`, `map` and `flatMap` select, transform and flatten stream elements;
  `sorted`, `distinct`, `skip` and `limit` shape their results.
- Terminal operations include traversal, counting, extrema, finding and
  predicate matching. `reduce` combines values, while primitive streams
  provide numeric operations such as `sum()`.
- Collectors can create lists and sets, group or partition elements, count
  groups and join strings. A stream's collection characteristics depend on
  the collector used.
- Parallel streams can process elements concurrently. Shared mutable state
  must be thread-safe, and `forEachOrdered` preserves encounter order unlike
  `forEach`.

## What I implemented

- Added the independent `java-foundations/11-streams-api/` module with focused
  demonstrations for stream sources, operations, collectors, primitive
  streams, parallel execution and runtime checks.
- Added a README with Windows CMD compile/run instructions and interview
  revision notes.

## Checks performed

- Compiled only the Day 11 Java sources with
  `javac -d out\day11 java-foundations\11-streams-api\*.java`.
- Ran `java -cp out\day11 Main`; all nine runtime checks passed and the
  process ended with the expected success message.
