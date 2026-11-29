# Day 04 - Static in Java

## What I learned

- The `static` keyword makes a member belong to the class rather than to one
  individual object.
- Instance variables hold state that belongs to each object.
- Static variables are shared by every object of the class.
- Instance methods use an object's state, while static methods operate at the
  class level.
- A static method cannot directly access an instance variable because it does
  not have a particular object context.
- A static initialization block runs once when the class is initialized.
- Class initialization of static fields and blocks happens before object
  construction.
- Static members should be accessed through the class name.

## What I implemented

- Created `java-foundations/04-static/Player.java`.
- Added a private instance `name` field.
- Added a private static `playerCount` field.
- Added a static initialization block that prints one initialization message.
- Added a constructor that increments the shared player count.
- Added an instance `displayPlayer()` method.
- Added static `displayPlayerCount()` and `getPlayerCount()` methods.
- Added static utility method `isValidName(String name)`.
- Created `Main.java` with three `Player` objects and class-name static calls.
- Added a beginner-friendly module README.
- Added the Day 4 module to the Java Foundations module index.

## Tests and demonstrations performed

- Called `Player.isValidName(...)` before creating an object.
- Created Asha, Rahul and Meera as separate `Player` objects.
- Printed the individual name through each object's instance method.
- Printed the shared player count after each object was created.
- Verified that the final player count is exactly three.
- Verified that valid and invalid names are handled by `isValidName()`.

## What I understood

The static count belongs to the `Player` class, not to Asha, Rahul or Meera
individually. Each object has a separate `name`, but all objects increase and
read the same `playerCount`.

The static initialization block does not run for every object; it runs once
when the class is initialized. The static utility method can be called directly
from the class because it needs no instance state.

## Important takeaways

- Use instance fields for object-specific data.
- Use static variables only for information shared by the whole class.
- Use instance methods for behavior that depends on an object's state.
- Use static methods for class-level operations or utilities.
- Access static members through the class name.
- Static does not mean that a method or variable is automatically better;
  it means the member is associated with the class.

## Mistakes or improvements

- I will avoid treating static members as global variables whenever instance
  state is a better fit.
- I will be careful not to call static members through object references.
- A future improvement could add constructor validation, but this lesson keeps
  `isValidName()` as a separate demonstration.

## Real-world relevance to Spring Boot

Spring Boot applications often use static utility methods for operations that
do not require an object state. Framework entry points and constants may use
static members, but application services and entities should usually keep
domain state in instance fields and expose behavior through instance methods.

## Day 04 practical - Static, Final, References and Memory

### Concepts learned

- Static state and methods belong to a class, while instance state belongs to
  each object.
- A static initialization block runs once when the class is initialized and
  before a `Student` object is constructed.
- A `final` ID can be assigned during construction but not changed afterward.
- A final reference cannot be reassigned, but its mutable object's state can
  still change.
- Assigning a reference copies the reference value; it does not copy the
  object.
- Java passes arguments by value, including object-reference values.
- Reachability determines whether an object may be eligible for collection;
  eligibility does not guarantee immediate garbage collection.

### Practical demonstrations completed

- Created an isolated `java-foundations/04-day4-integration/` console module
  with `Student`, `AppConstants`, `ReferenceDemo`, `MemoryDemo` and `Main`.
- Checked the shared student counter, final ID, input validation and constants.
- Demonstrated aliasing, mutation, reference reassignment and safe null checks.
- Demonstrated object mutation through a parameter separately from parameter
  reassignment.
- Cleared references to show when objects may become unreachable, without
  claiming to inspect memory or force garbage collection.
- Added runtime behavior checks that print `PASS` or stop with an exception.

### Mistakes corrected

- A second reference is an alias, not a second copy of the object.
- Mutating an object through a parameter can be seen by the caller, but
  reassigning that parameter cannot replace the caller's reference.
- `final` restricts reassignment; it does not necessarily make an object
  immutable.
- Setting one reference to `null` does not make an object unreachable if
  another reference still points to it.
- Garbage-collection eligibility does not mean collection happens immediately.

### Key interview takeaways

- Java is pass-by-value. An object reference is the value copied into a method
  parameter.
- Static methods have no implicit `this`, so they cannot directly access
  instance fields.
- A final reference and an immutable object are different concepts.
- An object is generally GC-eligible when it is no longer reachable from GC
  Roots; the JVM controls when collection occurs.

### What I now understand independently

I can trace whether two variables refer to the same object, predict the effect
of mutation versus reassignment, and explain what a method can and cannot
change through an object parameter. I can also explain why `final` does not
freeze an object and why clearing a reference only makes an object potentially
GC-eligible when no other reachable path remains.
