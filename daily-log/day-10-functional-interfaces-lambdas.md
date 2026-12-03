# Day 10 - Functional Interfaces and Lambda Expressions

## What I learned

- A functional interface has one abstract method and can be implemented with
  an anonymous class or a lambda; `@FunctionalInterface` lets the compiler
  verify the interface's intended contract.
- Lambda expressions can have zero, one or multiple parameters and use either
  expression or block bodies.
- Standard functional interfaces include `Predicate`, `Consumer`, `Function`,
  `Supplier`, `BiFunction`, `UnaryOperator` and `BinaryOperator`.
- Method references can refer to static methods, instance methods and
  constructors.
- Lambdas may capture local variables only when those variables are final or
  effectively final.
- Predicates compose with `and()`, `or()` and `negate()`. Functions compose
  with `andThen()` and `compose()`, which apply operations in opposite orders.

## What I implemented

- Added the independent
  `java-foundations/10-functional-interfaces-lambdas/` module with six focused
  demonstrations and a `Main` class that checks their results.
- Added a README with concept explanations, a concise interview revision
  section and Windows CMD compile/run instructions.

## Checks performed

- Compiled only the Day 10 Java sources into `out\day10` with `javac`.
- Ran `Main` from the Day 10 output directory and verified its `PASS` checks
  and final success message.
