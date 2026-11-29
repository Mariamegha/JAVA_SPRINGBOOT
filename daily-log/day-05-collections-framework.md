# Day 05 - Java Collections Framework

## What I learned

- The Collections Framework provides standard interfaces and implementations
  for lists, sets, queues and maps.
- Lists preserve sequence and allow duplicates; sets keep distinct values;
  maps associate unique keys with values.
- An `ArrayList`'s size is its element count, while capacity describes its
  backing storage and can grow as elements are added.
- `HashSet` and `HashMap` use hashing and equality; their iteration order is
  not guaranteed.
- `TreeSet` and `TreeMap` keep values or keys sorted and support navigation.
- `Comparable` defines natural ordering, while a `Comparator` defines
  alternative ordering rules.
- `ArrayDeque` can act as a FIFO queue, a double-ended queue or a LIFO stack.
- A `PriorityQueue` gives priority to its head; repeated `poll()` calls reveal
  priority order, while its iterator is not sorted.
- `Iterator.remove()` is the safe way to remove the current element during
  iterator traversal.
- Binary search needs a list sorted according to the search ordering.

## What I implemented

- Created an isolated `java-foundations/05-collections-framework/` module with
  demonstrations for lists, sets, sorting, maps, queues, priority queues,
  iterators and `Collections` utilities.
- Added a validated `Student` model with ID-based equality and natural ordering.
- Added runtime checks so a failed behavior stops the demonstration instead of
  merely printing a claim.
- Documented collection tradeoffs, typical time complexities, interview
  questions and Windows CMD compile/run commands in the module README.

## Checks performed

- Compiled only the Day 5 module and ran its entry point; all demonstrations
  completed and their runtime checks passed.
