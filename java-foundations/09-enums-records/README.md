# Day 9 - Java Enums and Records

This independent console module introduces enum types and records using only
the Java standard library. Run `Main` to see each example and its runtime
checks.

## Enums

An enum declares a fixed set of named instances:

```java
enum OrderStatus {
    NEW, PROCESSING, SHIPPED, DELIVERED
}
```

Declare a variable using the enum type, for example
`OrderStatus status = OrderStatus.PROCESSING;`. The type prevents assigning an
unrelated value such as a `String`. A misspelled string constant is usually
only noticed at runtime; enum constants can be checked by the compiler.

`EnumBasicsDemo.java` demonstrates:

- `values()` returns an array of the declared constants in declaration order.
- `valueOf("SHIPPED")` looks up a constant by its exact name and throws
  `IllegalArgumentException` when the name does not exist.
- `name()` returns the declared constant name.
- `ordinal()` returns its zero-based position in the declaration.
- A `switch` selects behavior by the enum constant.

Treat `ordinal()` as an observation for examples, not as a persistent identifier
for a database or wire protocol. Reordering enum declarations changes
ordinals. Prefer explicit stable codes when external storage requires them.

An enum may define fields, methods and a constructor. In
`EnumWithFieldsDemo.java`, each `SubscriptionPlan` constant passes its data to
the enum's private constructor. Enum constructors cannot be called by ordinary
application code, so the declared constants remain the only instances.

## Records

A record is a concise class for data-oriented values:

```java
record Student(String name, int year) {}
```

The compiler generates a canonical constructor, one accessor per component
(`name()` and `year()` here), and value-based `equals()`, `hashCode()` and
`toString()` implementations. Use accessors without a `get` prefix.

`RecordBasicsDemo.java` validates those generated methods with records that
have equal and unequal component values. Record component fields are final:
the reference cannot be reassigned after construction. However, if a component
refers to a mutable object such as a `List`, that object's contents can still
change. This is **shallow immutability**, not deep immutability. For deep
immutability, use immutable component types or make defensive copies in the
constructor and, when needed, in accessors.

## Validation with compact constructors

`RecordValidationDemo.java` uses a compact canonical constructor:

```java
public record Product(String name, double price) {
    public Product {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank");
        }
        name = name.trim();
    }
}
```

The constructor parameters are available by their component names. Assigning
to a parameter changes the value stored in the corresponding component;
otherwise, the compiler assigns the parameters to the record fields after the
constructor body. Validation prevents invalid instances from being created.

## Demonstrations

| File | Main idea |
|---|---|
| `EnumBasicsDemo.java` | Enum declaration, variables, built-in methods, type safety and `switch` |
| `EnumWithFieldsDemo.java` | Enum fields, private constructor and methods |
| `RecordBasicsDemo.java` | Generated record methods and shallow immutability |
| `RecordValidationDemo.java` | Compact constructor validation and normalization |
| `Main.java` | Runs the demonstrations and throws on a failed check |

## Common interview questions

1. **Why use an enum instead of string constants?** Enums represent a restricted,
   named set of values checked by the compiler, avoiding typos and invalid
   values that strings can carry.
2. **What does `values()` return?** An array of the enum constants in their
   declaration order.
3. **What does `valueOf()` do?** Finds a constant using its exact declared
   name; it throws if no constant matches.
4. **Should `ordinal()` be stored in a database?** Usually not. It depends on
   declaration order and can change when constants are reordered.
5. **What methods does a record generate?** A canonical constructor,
   component accessors, `equals()`, `hashCode()` and `toString()`.
6. **Are records immutable?** Their component fields are final, but mutable
   objects held by components can still be changed. Records are shallowly
   immutable by default.
7. **What is a compact constructor?** A concise canonical constructor form
   useful for validating or normalizing component values before assignment.

## Compile and run on Windows CMD

Run these commands from the repository root. Compiling to a dedicated output
directory keeps this default-package module separate from earlier lessons.

```cmd
if not exist out\day9 mkdir out\day9
javac -d out\day9 java-foundations\09-enums-records\*.java
java -cp out\day9 Main
```

Records require Java 16 or newer. A successful run ends with
`All Day 9 demonstrations and checks completed successfully.`
