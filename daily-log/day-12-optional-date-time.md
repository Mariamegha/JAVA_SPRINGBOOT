# Day 12 - Optional and Java Date/Time API

## What I learned

- `Optional` represents a value that may be absent. `of`, `ofNullable` and
  `empty` create present or empty values; presence checks and fallback methods
  make absence handling explicit.
- `orElse` evaluates its fallback argument eagerly, while `orElseGet` evaluates
  its supplier only when the Optional is empty. `orElseThrow` signals absence
  with an exception.
- `map` transforms an Optional value, and `flatMap` composes transformations
  that themselves return Optional values.
- `LocalDate`, `LocalTime` and `LocalDateTime` do not identify a timezone-based
  instant. `ZonedDateTime` includes timezone rules, while `Instant` identifies
  a point on the UTC timeline.
- `java.time` types are immutable and thread-safe: adjustments return new
  values without changing their receivers.
- `Duration` measures elapsed time, `Period` represents calendar-based date
  differences, and `DateTimeFormatter` formats and parses date/time values.

## What I implemented

- Added the independent
  `java-foundations/12-optional-date-time/` module with demonstrations for
  Optional basics and transformations, backend-style user lookup, date/time
  types, timezone conversion, durations, periods and formatting.
- Added a README with Windows CMD compile/run instructions, immutability and
  timezone explanations, and interview revision notes.

## Checks performed

- Compiled only the Day 12 Java sources using
  `javac -d out\day12 java-foundations\12-optional-date-time\*.java`.
- Ran `java -cp out\day12 Main`; all eight runtime checks passed, including
  missing-user exception handling and timezone instant preservation. The
  process ended with
  `All Day 12 demonstrations and checks completed successfully.`
