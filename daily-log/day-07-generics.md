# Day 07 - Java Generics

## What I learned

- Generics provide compile-time type safety and remove many manual casts.
- Generic classes, methods and interfaces reuse logic for many type arguments.
- Multiple type parameters describe independent key/value or entity/id roles.
- Upper bounds restrict a type parameter to a family of compatible types.
- Multiple bounds combine a class and one or more interface requirements.
- `? extends T` describes safe producers and `? super T` describes safe
  consumers; PECS summarizes the correct wildcard choice.
- Generic types are invariant, even though their individual type arguments
  may participate in inheritance.
- Raw types bypass generic checking and should be avoided in new code.
- The JVM erases generic type parameters, while the compiler preserves enough
  information for source-level type checking and some reflection metadata.
- Primitive types, generic arrays, `new T()`, static class type parameters and
  erasure-related overload collisions are restricted by Java generics.

## What I implemented

- Created an isolated `java-foundations/07-generics/` module with generic
  class, pair, method, bound, wildcard, interface, inheritance and erasure
  demonstrations.
- Added a generic backend-style repository and `ApiResponse<T>` wrapper.
- Added a beginner-friendly README covering invariance, PECS, erasure,
  restrictions, interview questions and Windows CMD commands.
- Added runtime checks in `Main.java` for the actual demonstration outcomes.

## Checks performed

- Compiled only the Day 7 Java files with `javac` into `out/day7`.
- Ran `Main` from `out/day7` and confirmed all nine sections passed.
- Confirmed the final
  `All Day 7 demonstrations and checks completed successfully.` message.
- The compiler reports an expected unchecked/raw-operation warning from the
  intentionally isolated raw-type example in `TypeErasureDemo.java`.
