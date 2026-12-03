# Day 10 - Functional Interfaces and Lambda Expressions

This independent console module demonstrates functional interfaces, lambda
expressions, method references and composition using only the Java standard
library. Run `Main` to execute each example and its runtime checks.

## Concepts covered

- `@FunctionalInterface` marks an interface intended to have exactly one
  abstract method. It is optional, but asks the compiler to enforce that
  contract.
- `FunctionalInterfaceDemo.java` defines a custom interface and compares an
  anonymous class with a lambda that implement it.
- `LambdaSyntaxDemo.java` shows zero, one and multiple parameters, plus
  expression and block bodies. The target functional interface supplies the
  lambda's parameter and return types.
- `BuiltInInterfacesDemo.java` covers `Predicate<T>` (test), `Consumer<T>`
  (accept), `Function<T, R>` (transform), `Supplier<T>` (provide),
  `BiFunction<T, U, R>` (combine two inputs), `UnaryOperator<T>` (transform
  one value to the same type), and `BinaryOperator<T>` (combine two values of
  the same type).
- `MethodReferenceDemo.java` shows static (`Integer::parseInt`), bound
  instance (`text::toUpperCase`) and constructor (`StringBuilder::new`)
  references. A method reference is a concise form when an existing method or
  constructor matches the target functional interface.
- `VariableCaptureDemo.java` captures a local that is effectively final: it
  is not declared `final`, but is assigned only once.
- `CompositionDemo.java` demonstrates predicate `and()`, `or()` and
  `negate()`, as well as function `andThen()` and `compose()`.

## Files

| File | Main idea |
|---|---|
| `Main.java` | Runs the demonstrations and throws if a check fails |
| `FunctionalInterfaceDemo.java` | Custom interface, annotation and implementation styles |
| `LambdaSyntaxDemo.java` | Lambda parameters and body forms |
| `BuiltInInterfacesDemo.java` | Standard functional interfaces |
| `MethodReferenceDemo.java` | Static, instance and constructor references |
| `VariableCaptureDemo.java` | Effectively final variable capture |
| `CompositionDemo.java` | Predicate and function composition |

## Interview revision

- A functional interface has one abstract method; default and static methods
  do not count toward that single abstract method.
- Lambdas need a target functional interface, which provides their types.
- Captured local variables must be final or effectively final.
- `andThen()` applies the current function first; `compose()` applies the
  supplied function first.
- Method references reuse an existing method or constructor implementation
  when its signature matches the target type.

## Compile and run on Windows CMD

Run these commands from the repository root. The separate output directory
keeps this default-package module independent from other lessons.

```cmd
if not exist out\day10 mkdir out\day10
javac -d out\day10 java-foundations\10-functional-interfaces-lambdas\*.java
java -cp out\day10 Main
```

A successful run ends with
`All Day 10 demonstrations and checks completed successfully.`
