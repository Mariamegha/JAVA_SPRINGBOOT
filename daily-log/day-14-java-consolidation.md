# Day 14 - Java Consolidation

## What I learned

- `toString()`, `equals()` and `hashCode()` are methods inherited from
  `Object`; meaningful equality should be implemented consistently with
  hashing.
- `==` compares references, while `equals()` can compare object values. Equal
  values used in a `HashSet` need matching `hashCode()` results.
- Strings are immutable. String literals can share pooled instances, and
  `intern()` returns the canonical pooled reference.
- `StringBuilder` and `StringBuffer` are mutable; `StringBuffer` synchronizes
  its methods, while `StringBuilder` does not.
- Runtime-retained annotations can be discovered using reflection, and a
  discovered method can be invoked reflectively.

## What I implemented

- Added the standalone `java-foundations/14-java-consolidation/` module with
  focused examples for object methods, `Student` equality, `HashSet`, strings,
  builders, annotations and reflection.
- Updated the Java Foundations module index.

## Checks performed

- From `java-foundations/14-java-consolidation/`, `javac *.java` completed
  successfully.
- `java Main` completed successfully and printed the expected demonstrations,
  including rejection of the duplicate `Student` and reflective invocation of
  the annotated method.
