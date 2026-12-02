# Day 09 - Java Enums and Records

## What I learned

- Enums define a fixed set of named values with compiler-checked type safety.
- `values()`, `valueOf()`, `name()` and `ordinal()` provide enum inspection and
  lookup; ordinals should not be treated as stable external identifiers.
- Enums can hold fields, define methods and initialize constants through a
  private constructor.
- Records concisely model data and generate constructors, accessors,
  value-based `equals()`/`hashCode()` and `toString()`.
- Record component fields are final, but referenced mutable objects are not
  made immutable; records are shallowly immutable by default.
- Compact record constructors can validate and normalize component values
  before assignment.

## What I implemented

- Added the independent `java-foundations/09-enums-records/` module with enum
  basics, enums with fields, record basics, compact-constructor validation and
  a `Main` class that checks the demonstrations.
- Added a README covering concepts, examples, interview questions, and Windows
  CMD compile/run instructions.

## Checks performed

- Compile only the Day 9 Java sources into `out/day9`.
- Run `Main` and verify the demonstration checks and final success message.
