# Day 14 - Java Consolidation

This standalone module reviews core Java object methods, equality and hashing,
strings, and runtime annotations with reflection. It uses only the Java
standard library.

## Demonstrations

| File | Main ideas |
|---|---|
| `Main.java` | Runs the complete set of demonstrations |
| `ObjectMethodsDemo.java` | `toString`, `equals`, `hashCode`, and `==` versus `equals` |
| `EqualsHashCodeDemo.java` | `Student` equality and the matching hash-code contract |
| `HashSetDemo.java` | Preventing equal `Student` objects from being added twice |
| `StringImmutabilityDemo.java` | String immutability, the String Pool, and `intern()` |
| `StringBuilderDemo.java` | Mutable text and the synchronization difference between builders |
| `CustomAnnotationDemo.java` | A runtime-retained custom annotation applied to a method |
| `ReflectionDemo.java` | Finding the annotation and invoking its method reflectively |

Compile and run from this directory:

```text
javac *.java
java Main
```

The examples are organized into small `run()` methods so each topic is easy to
locate and understand. `Main` executes them in sequence. The `Student` type is
nested in `EqualsHashCodeDemo` and shared by the equality and `HashSet`
demonstrations.

## Key points

- `==` compares object references; `equals()` compares logical equality when a
  class implements it.
- Equal objects must return the same hash code. `Student.equals()` and
  `Student.hashCode()` both use the student ID.
- A `HashSet` uses `equals()` and `hashCode()` to avoid retaining equal values.
- String operations return new strings; `intern()` provides the canonical
  pooled reference for equal string contents.
- `StringBuilder` is unsynchronized and generally preferred for single-threaded
  string construction. `StringBuffer` synchronizes its methods.
- Runtime retention makes `DemoInfo` available through reflection at runtime.
