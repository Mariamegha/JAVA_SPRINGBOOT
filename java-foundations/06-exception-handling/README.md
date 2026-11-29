# Day 6 - Java Exception Handling

This standalone console module demonstrates how Java reports and handles
exceptional conditions. It uses only the Java standard library. Run `Main` to
see each concept and its runtime checks; a failed check throws an
`AssertionError` and stops the run.

## What is an exception?

An exception is an object describing a condition that interrupts the normal
flow of a method. Code can handle a suitable exception with `catch`, or let it
propagate to its caller. Handling an exception lets the program take an
intentional next step; it does not make the original operation successful.

```text
Object
└── Throwable
    ├── Error
    └── Exception
        ├── RuntimeException
        └── other checked exceptions, such as IOException
```

`Error` represents serious JVM or environment problems and is usually not
something application code should catch. `Exception` represents conditions an
application may be able to handle. `RuntimeException` and its subclasses are
unchecked exceptions.

## Checked and unchecked exceptions

- **Checked exceptions** are checked by the compiler. A method must catch one
  or declare it with `throws`. `IOException` is a common example.
- **Unchecked exceptions** are `RuntimeException` subclasses. A method may
  throw one without declaring it, commonly to report invalid arguments or
  violated program/business rules.
- The compiler does not require either category to be caught at every call
  site. Catch an exception only where the program can make a meaningful
  recovery decision.

## try, catch and execution flow

Put operations that may fail in a `try` block. When an exception is thrown,
Java skips the remaining statements in that block and looks for the first
compatible `catch`. After a matching catch finishes, execution continues after
the try/catch statement.

Catch specific exception types where possible. If a subclass and its parent
are both caught, put the subclass first; otherwise the parent catch would make
the subclass catch unreachable. A multi-catch (`A | B`) shares handling for
unrelated exception types that need the same response.

## finally

`finally` normally runs as control leaves its associated `try`/`catch`, whether
the flow completes normally, handles an exception, or returns from the method.
It is **not** guaranteed under every conceivable termination scenario: for
example, forced process termination or a JVM crash can prevent it from running.
For resource cleanup, prefer try-with-resources.

Avoid returning from `finally`; it can hide an earlier return or exception.
This module's return-flow example returns from `try` and only records execution
in `finally`.

## throw and throws

- `throw` is a statement that throws one exception object, for example
  `throw new IllegalArgumentException("Age cannot be negative.");`.
- `throws` is part of a method declaration. It tells callers that a checked
  exception may propagate, for example
  `String loadValue() throws IOException`.

The demo explicitly throws a checked `IOException` and an unchecked
`IllegalArgumentException`.

## Propagation and stack unwinding

If a method does not handle an exception, it propagates to its caller. Java
continues up the call stack until it finds a compatible catch block or the
exception reaches the thread's uncaught-exception handler. As the call stack
unwinds, pending `finally` blocks run along the way when execution is able to
continue.

## Custom business exceptions and bank balance safety

`InsufficientBalanceException` extends `RuntimeException` because an attempted
withdrawal beyond the available balance violates this account's business rule.
`BankAccount` keeps its balance private and changes it only after validating
the amount. An invalid transaction or rejected withdrawal leaves the old
balance unchanged.

The example uses `BigDecimal` so decimal deposits and withdrawals do not have
the binary floating-point rounding surprises of `double`. Real banking
applications also need currency, scale, persistence, concurrency and audit
rules; this small example is for exception-handling practice, not production
financial software.

## try-with-resources

Try-with-resources works with `AutoCloseable` resources. Java calls `close()`
when the try block exits, including when an exception interrupts the block.
The demonstration uses a tiny in-memory resource, so it does not rely on an
existing file or external service.

## Exception information

- `getMessage()` returns the detail message.
- `toString()` typically includes the exception class and its message.
- `getStackTrace()` returns stack-frame information that helps locate where
  the exception was created.

The example prints only the first stack frame instead of dumping a long trace.
Normal examples handle expected exceptions and do not print full stack traces.

## Demonstrations

- `TryCatchDemo.java` - a handled parse failure and execution after `catch`.
- `MultipleCatchDemo.java` - specific catches, correct ordering and multi-catch.
- `FinallyDemo.java` - `finally` in normal, handled-exception and return flows.
- `ThrowThrowsDemo.java` - explicit `throw` and a checked `throws` declaration.
- `ExceptionPropagationDemo.java` - propagation through a call chain.
- `InsufficientBalanceException.java` - custom unchecked business exception.
- `BankAccount.java` - encapsulated balance and transaction validation.
- `CustomExceptionDemo.java` - catches the custom exception at the call site.
- `TryWithResourcesDemo.java` - automatic cleanup of an `AutoCloseable`.
- `ExceptionInfoDemo.java` - message, exception text and stack-frame details.
- `Main.java` - runs the demos and checks their actual outcomes.

## Common interview questions

1. **What is the difference between checked and unchecked exceptions?**
   Checked exceptions require a catch or `throws` declaration at compile time;
   unchecked exceptions are `RuntimeException` subclasses and do not.
2. **What is the difference between `throw` and `throws`?** `throw` raises one
   exception object; `throws` declares possible checked exceptions in a method
   signature.
3. **What happens when an exception is not caught in a method?** It propagates
   to the caller; Java searches up the call stack for a matching handler.
4. **Does `finally` always run?** It normally runs as control exits a
   try/catch, but it is not guaranteed after forced process or JVM termination.
5. **Can one `try` block have multiple `catch` blocks?** Yes. Java selects the
   first compatible catch; order subclass catches before parent catches.
6. **What is try-with-resources?** A language construct that automatically
   closes declared `AutoCloseable` resources when the block exits.
7. **When should a custom exception be created?** When a domain-specific type
   makes an expected failure clearer to the caller than a generic exception.
8. **Why should exceptions not be silently ignored?** Silent failures hide
   broken assumptions and make it difficult for callers or operators to act.

## Best practices

- Catch the narrowest useful exception, and do not catch `Throwable` or
  `Exception` just to hide a failure.
- Do not use exceptions for ordinary branching when a normal result is clearer.
- Include useful context in exception messages without exposing secrets.
- Preserve the original cause when translating an exception into another type.
- Catch an exception only if you can recover, add useful context, or report it
  meaningfully; otherwise let it propagate.
- Do not leave a catch block empty or replace an error with a success-shaped
  fallback.
- Use try-with-resources for `AutoCloseable` resources.
- Do not rely on `finally` to run after process termination or JVM failure.
- Do not print stack traces for expected, handled examples; use appropriate
  logging and error handling in real applications.

## Compile and run on Windows CMD

Run these commands from the repository root. They compile only this module
into a separate output directory, because each lesson has its own default
package `Main` class.

```cmd
if not exist out\day6 mkdir out\day6
javac -d out\day6 java-foundations\06-exception-handling\*.java
java -cp out\day6 Main
```

The final line should report that all Day 6 demonstrations and checks completed
successfully. Every demonstration also prints `PASS` checks for the behavior
that `Main` verifies.
