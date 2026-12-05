# Day 12 - Optional and Java Date/Time API

This independent console module demonstrates `Optional` and the modern
`java.time` API using only the Java standard library. Compile with Java 17 or
newer.

## Demonstrations

| File | Main ideas |
|---|---|
| `Main.java` | Runs each example and checks the expected results |
| `OptionalBasicsDemo.java` | `of`, `ofNullable`, `empty`, presence checks, `ifPresent`, `orElse`, `orElseGet` and `orElseThrow` |
| `OptionalTransformDemo.java` | Transformations with `map` and `flatMap` |
| `OptionalBackendDemo.java` | Backend-style lookup with an `Optional` result and a custom not-found exception |
| `LocalDateDemo.java` | `LocalDate`, `LocalTime` and immutable adjustments |
| `DateTimeDemo.java` | `LocalDateTime`, `ZonedDateTime` and `Instant` |
| `TimezoneDemo.java` | `ZoneId` and conversion that preserves an instant |
| `DurationPeriodDemo.java` | Elapsed-time `Duration` and calendar-based `Period` |
| `DateFormattingDemo.java` | `DateTimeFormatter` formatting and parsing |

## Optional notes

`Optional<T>` represents a value that may be absent. Prefer it as a return type
when absence is a normal outcome, rather than returning `null`. Use
`Optional.of` only for a known non-null value; `ofNullable` converts a nullable
reference, and `empty` explicitly creates an absent value.

`orElse` evaluates its fallback argument eagerly. `orElseGet` calls its
supplier only when the Optional is empty. `orElseThrow` returns the value or
throws an exception; the backend example supplies a domain-specific exception
for a missing user. `map` wraps a mapped value in an Optional, while `flatMap`
is useful when the mapping function already returns an Optional.

## Date/time and immutability

The `java.time` classes are immutable and thread-safe. Methods such as
`plusDays`, `withZoneSameInstant` and `withHour` do not modify their receiver;
they return a new value. Keep the returned value to retain the change:

```java
LocalDate tomorrow = today.plusDays(1);
```

`LocalDate` and `LocalTime` have no timezone and do not identify a unique
instant. `LocalDateTime` combines them but still has no timezone.
`ZonedDateTime` includes a `ZoneId` and its timezone rules. Use
`withZoneSameInstant` to view the same instant in another zone; the local
clock time can change. `Instant` represents a point on the UTC timeline.

`Duration` measures elapsed time in seconds and nanoseconds. `Period` expresses
calendar years, months and days; a month is not a fixed number of seconds.
`DateTimeFormatter` is immutable and thread-safe and can be reused.

## Interview revision

- `Optional` helps make absence explicit; avoid calling `get()` without first
  handling the empty case.
- `orElse` evaluates its fallback immediately; `orElseGet` defers fallback
  creation until needed. Use `orElseThrow` when absence should be an error.
- `map` transforms an Optional's value. `flatMap` avoids nested
  `Optional<Optional<T>>` when the mapping function itself returns an Optional.
- Use `Instant` for a globally unambiguous point in time and `ZonedDateTime`
  when regional timezone rules matter. A `LocalDateTime` alone is not an
  instant.
- `withZoneSameInstant` preserves the timeline moment and changes the displayed
  local date/time. Changing only a zone while keeping local fields would mean a
  different instant.
- `Duration` is for elapsed-time quantities; `Period` is for calendar date
  differences.
- `java.time` values are immutable: date/time operations return new objects.
  Their immutability also makes them safe to share between threads.
- Prefer `DateTimeFormatter` over legacy mutable date formatters; choose a
  pattern and locale explicitly when the output format is part of an interface.

## Compile and run on Windows CMD

Run these commands from the repository root. Compiled classes go into a
Day 12-specific output directory and do not mix with other default-package
lessons.

```cmd
if not exist out\day12 mkdir out\day12
javac -d out\day12 java-foundations\12-optional-date-time\*.java
java -cp out\day12 Main
```

A successful run ends with
`All Day 12 demonstrations and checks completed successfully.`
