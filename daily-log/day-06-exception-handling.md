# Day 06 - Java Exception Handling

## What I learned

- Exceptions interrupt the normal flow of a method and can be handled or
  allowed to propagate to callers.
- `Throwable` has separate `Error` and `Exception` branches; unchecked
  exceptions are `RuntimeException` subclasses.
- Checked exceptions must be caught or declared with `throws`; unchecked
  exceptions do not have that compiler requirement.
- `throw` raises an exception object, while `throws` declares possible checked
  exceptions in a method signature.
- Java chooses the first compatible catch block, so specific subclasses must
  be caught before their parent exception types.
- `finally` normally runs as a try/catch exits, including before a pending
  return, but cannot be promised after forced process or JVM termination.
- Unhandled exceptions propagate up the call stack until a matching handler
  is found; `finally` blocks run while the stack unwinds when possible.
- Try-with-resources closes an `AutoCloseable` resource when its block exits.
- A custom exception can express a specific business-rule failure, and
  validation must happen before updating object state.

## What I implemented

- Created an isolated `java-foundations/06-exception-handling/` module with
  eight focused demonstrations, a custom exception, a validated bank account
  and a `Main` entry point.
- Used `BigDecimal` for exact decimal account balances and ensured rejected
  transactions leave the balance unchanged.
- Added runtime checks for recovery after `catch`, catch ordering, finally
  flow, checked and unchecked exceptions, propagation, automatic resource
  closure, exception details and account invariants.
- Documented the exception hierarchy, checked/unchecked behavior, examples,
  interview questions, best practices and compile/run commands.

## Checks performed

- Compiled only the Day 6 Java files with `javac` into a temporary output
  directory and ran `Main` from that directory.
- Confirmed all `PASS` checks completed, including the final
  `All Day 6 demonstrations and checks completed successfully.` message.
