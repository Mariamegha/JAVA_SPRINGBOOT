# Day 7 - Java Generics

This standalone console module demonstrates Java generics from basic generic
classes through wildcards, type erasure and backend-style response wrappers.
It uses only the Java standard library.

## Why generics exist

Before generics, containers and reusable methods often stored `Object` values.
Callers then had to cast values manually and a wrong cast could fail only at
runtime. Generics let a class or method record what type it expects. The
compiler then detects incompatible types while compiling and inserts safe casts
where necessary.

```java
Box<String> text = new Box<>("Hello");
String value = text.getValue(); // no manual cast
// text.setValue(42); // compile-time error
```

## Generic classes

`GenericClassDemo.java` contains `Box<T>`. `T` is a type parameter: `String`,
`Integer` and `Product` can each specialize the box independently. The type
parameter is visible to the compiler, but not as a separate runtime class for
each specialization.

## Generic methods and type inference

`GenericMethodDemo.java` shows methods with their own type parameter, even
inside a non-generic class:

```java
public static <T> T identity(T value) {
    return value;
}
```

Java infers `T` from the argument. It can also infer return types and a
conversion result. The diamond operator (`<>`) infers constructor type arguments
when the left-hand variable provides enough context.

## Multiple type parameters

`MultipleTypeParametersDemo.java` uses `Pair<K, V>`, where key and value may
become different types. Each parameter has its own meaning and name.

## Bounded types

An upper bound restricts accepted types:

```java
public static <T extends Number> double sum(List<? extends T> numbers)
```

This allows `T` to be `Number` or a subclass such as `Integer` or `Double`.
Methods can call methods declared by `Number` or the bound.

Multiple bounds use `&`, and a class must be listed before interfaces:

```java
T extends Number & Named & Comparable<T>
```

At most one class may appear as a bound. `NumberBox` also demonstrates using
a class bound together with `Comparable<T>`.

## Wildcards

Wildcards describe unknown type arguments for method parameters and variables.

| Wildcard | Safe purpose | Meaning |
|---|---|---|
| `?` | read size or unknown values as `Object` | any type |
| `? extends T` | read/produce `T` values | `T` or one of its subtypes |
| `? super T` | write/consume `T` values | `T` or one of its supertypes |

### PECS

Use **PECS: Producer Extends, Consumer Super**.

- A parameter is a **producer** of `T`; use `? extends T`.
- A parameter is a **consumer** of `T`; use `? super T`.
- Use `?` when the exact and bounded relationship is not needed.

`WildCardDemo.java` sums as a producer and adds integers as a consumer. It
contains no operations that add values through `? extends`, because Java cannot
guarantee the exact list element type in that case.

## Generic types are invariant

Generic types do not use inheritance for their type arguments:

```java
List<Integer> integers = new ArrayList<>();
// List<Number> numbers = integers; // does not compile
// List<Object> objects = integers; // does not compile
```

An `Integer` is a `Number`, but a `List<Integer>` is not a `List<Number>`.
Wildcards provide controlled read/write relationships while preserving the
compiler's invariant guarantees.

## Generic interfaces and inheritance

`GenericInterfaceDemo.java` defines `Repository<T, ID>` and implements it for
`User` and `Long`. It also shows `ApiResponse<T>`, a generic backend-style
response wrapper.

`GenericInheritanceDemo.java` demonstrates an interface-like inheritance
pattern and a generic base class specialized into `StringRepository` and
`AccountRepository`. A subclass can fix a parent type parameter or keep it
generic.

## Raw types

A raw type uses a generic class without a type argument, for example:

```java
List values = new ArrayList();
```

Raw types exist mainly for compatibility with old Java code. They defeat
compile-time checking and may allow `ClassCastException`s later. The module
contains one deliberately isolated, suppressed raw-box example. New code
should always parameterize generic types.

## Type erasure

Java implements generics mainly through compile-time checking and
**type erasure**:

- An unbounded type parameter such as `T` becomes `Object`.
- A bounded parameter such as `T extends Number` becomes `Number`.
- Generic type arguments are generally not available in ordinary runtime class
  objects. For example, `ArrayList<String>` and `ArrayList<Integer>` each have
  runtime class `ArrayList`.
- Generic signatures and type metadata can survive in some class/reflection
  locations, but that metadata should not be confused with source-level
  parameterized runtime classes.

This module does not pretend its Java source directly shows erased bytecode.
After compiling it, you may optionally inspect the generated class:

```cmd
javap -p java-foundations\07-generics\ErasureOnly.class
```

That command is not portable to the package layout until a class is compiled
into an output directory. The module instead uses standard reflection where
generic metadata is intentionally retained, such as a parameterized superclass.

## Restrictions

- Java generics cannot use primitive types directly: use `Integer`, `Double`,
  `Boolean`, and other wrapper types.
- Generic arrays cannot be created directly, for example `T[] array =
  new T[10]` does not compile. Use `List<T>` or an explicitly created
  `Object[]` with a checked warning only when an established API requires it.
- `new T()` is not allowed because erasure cannot guarantee which constructor
  is available.
- Static fields and methods cannot use a class's type parameters, because the
  parameter belongs to a class instance/specialization rather than to the
  static member. Generic static methods may declare their own parameters.
- Erasure can cause overload conflicts. These two declarations cannot coexist:

```java
void process(List<String> values)
void process(List<Integer> values)
```

After erasure, both declarations may appear to have `process(List)`.

## Backend/API examples

An API response wrapper such as `ApiResponse<T>` can separate transport
metadata from the payload type:

```text
ApiResponse<User>
ApiResponse<List<Product>>
ApiResponse<Order>
```

Repositories are similarly reusable:

```text
Repository<User, Long>
Repository<Product, UUID>
```

Real APIs still need validation, null/error rules, serialization, paging,
authentication and production-grade exception handling. Generics organize
types; they do not replace these concerns.

## Demonstrations

- `GenericClassDemo.java` - generic `Box<T>` with built-in and custom types.
- `MultipleTypeParametersDemo.java` - `Pair<K, V>`.
- `GenericMethodDemo.java` - inferred and explicit generic method calls.
- `BoundedTypeDemo.java` - upper bounds and multiple bounds.
- `WildcardDemo.java` - `?`, `? extends`, `? super` and PECS.
- `GenericInterfaceDemo.java` - repositories and API response wrappers.
- `GenericInheritanceDemo.java` - inherited generic base and concrete specializations.
- `TypeErasureDemo.java` - erasure comments, reflection and raw-type demonstration.
- `Main.java` - runs demonstrations and throws `AssertionError` for a failed check.

## Common interview questions

1. **Why use generics?** They move type compatibility checks to compile time,
   eliminate many casts and make reusable containers and methods clearer.
2. **What is a raw type?** A generic type used without type arguments. It bypasses
   generic checking and should not be used in new code.
3. **Why is `List<Integer>` not `List<Number>`?** Generics are invariant:
   type arguments are preserved as separate, non-substitutable container types.
4. **What does `? extends Number` mean?** The list is read as producing some
   unknown subtype of `Number`; it should not be written to with an arbitrary
   `Number`.
5. **What does `? super Integer` mean?** The list can safely accept `Integer`
   values because it is `Integer`, `Number`, or `Object` from a type-view
   perspective.
6. **What is PECS?** Producer Extends, Consumer Super.
7. **What is type erasure?** The compiler removes or replaces generic type
   parameters in the runtime representation to maintain JVM compatibility.
8. **Can Java overload `process(List<String>)` and `process(List<Integer>)`?**
   No. Both signatures erase to `process(List)`.
9. **Can I create `T[]` or `new T()`?** No; erasure and runtime safety
   restrictions prevent direct generic array creation and generic construction.
10. **Can a generic class have static fields of `T`?** No. Class type parameters
    cannot be used directly by static fields or methods; a static method may
    declare its own type parameter.

## Compile and run on Windows CMD

Run from the repository root. The output directory keeps this lesson separate
from previous modules and their default-package classes.

```cmd
if not exist out\day7 mkdir out\day7
javac -d out\day7 java-foundations\07-generics\*.java
java -cp out\day7 Main
```

To inspect one compiled erasure artifact optionally:

```cmd
javap -p out\day7\TypeErasureDemo.class
javap -p out\day7\TypeErasureDemo$ErasedBox.class
javap -p out\day7\TypeErasureDemo$ParameterizedChild.class
```

The final line should report all Day 7 demonstrations and checks completed
successfully. Individual `PASS` lines show each validation result.
