# Core Java, Again

A practical guide for revisiting Core Java concepts, understanding how they work, and building confidence through small programs.

## How to use this guide

Study one topic at a time:

1. Read the concept and trace the examples.
2. Type the code yourself and run it.
3. Change the inputs or implementation and observe what happens.
4. Explain the concept in your own words, including when you would use it.
5. Complete a small exercise before moving on.

Keep a Java file for each exercise and compile and run it from a terminal:

```bash
javac Main.java
java Main
```

Install a JDK first; it includes both the Java compiler (`javac`) and the Java launcher (`java`).

## Learning path

### 1. Java platform and program structure

The **JDK** provides tools for developing Java programs. The **JVM** executes Java bytecode, which is produced by compiling `.java` source files into `.class` files. This separation lets the same bytecode run on different systems that have a compatible JVM.

A Java application is organized into classes. Execution of a simple application starts in `public static void main(String[] args)`. Learn how packages organize classes and how imports make classes from other packages available.

### 2. Variables, types, and operators

Java is statically typed: a variable has a declared type, and the compiler checks many type errors before the program runs. Primitive types include `int`, `double`, `boolean`, and `char`. Reference types, such as `String` and arrays, refer to objects.

Learn declaration, initialization, scope, constants with `final`, type conversion, and arithmetic, comparison, and logical operators. Understand that integer division discards the fractional part, and use `equals` rather than `==` to compare string contents.

### 3. Decisions, loops, and methods

Use `if`/`else` and `switch` to choose between actions. Use `for`, enhanced `for`, `while`, and `do-while` loops to repeat work; choose a loop based on whether the number of iterations is known and whether the body must run at least once.

Methods give a task a name and allow code to be reused. A method has a return type, name, parameters, and body. Practice method overloading (same name, different parameter lists), return values, and breaking a large task into smaller methods. Java passes arguments by value; for an object argument, the copied value is a reference to the same object.

### 4. Classes and object-oriented programming

A **class** defines state and behavior; an **object** is an instance of a class. Constructors initialize new objects. Use access modifiers (`private`, package-private, `protected`, and `public`) to control access, and expose only the operations callers need.

The four commonly discussed object-oriented principles are:

- **Encapsulation:** keep implementation details inside a class and protect its state with a clear API.
- **Abstraction:** represent essential behavior while hiding unnecessary implementation detail.
- **Inheritance:** derive a class from another with `extends` when the subtype relationship is meaningful.
- **Polymorphism:** use a shared parent type or interface while the actual object supplies the behavior at runtime.

Prefer composition—having an object use other objects—when it expresses the relationship more clearly than inheritance. Learn `this`, `super`, `static`, `final`, and the difference between instance and class members.

### 5. Strings, arrays, and enums

`String` objects are immutable: operations that appear to change a string return a new string. Use `StringBuilder` when building a string through many changes. Arrays have a fixed length and hold values of one type; indexes start at zero.

An `enum` represents a fixed set of named values and is safer and clearer than using unexplained numeric or string constants. Practice iterating over arrays, checking boundaries, and choosing a collection when the number of elements needs to change.

### 6. Interfaces, inheritance, and nested types

An **interface** describes behavior a class agrees to provide. A class can implement multiple interfaces, which makes interfaces useful for defining capabilities without forcing a class hierarchy. Abstract classes can share state and implementation while leaving some behavior for subclasses.

Understand method overriding, `@Override`, and dynamic dispatch: an overridden instance method is selected according to the object's runtime type. Also learn static nested classes and inner classes, and use them when their relationship to the enclosing type is helpful.

### 7. Exceptions

Exceptions represent errors or unusual conditions. Use `try`/`catch` to handle conditions the program can recover from, and `finally` for cleanup that must happen regardless of success or failure. Prefer **try-with-resources** for resources such as files because it closes them automatically.

Checked exceptions must be caught or declared; unchecked exceptions are subclasses of `RuntimeException`. Avoid catching overly broad exceptions or using exceptions as ordinary control flow. Include useful context when reporting or rethrowing an error.

### 8. Collections and generics

The Collections Framework provides common data structures:

- `List` keeps an ordered sequence and allows duplicates.
- `Set` stores unique elements.
- `Map` associates keys with values.
- `Queue` supports processing elements in an order such as first-in, first-out.

Choose an implementation based on required behavior, such as `ArrayList`, `HashSet`, or `HashMap`. Generics, such as `List<String>`, provide compile-time type safety and reduce casting. Learn iteration, `equals`/`hashCode`, and the difference between an unmodifiable view and a collection that can be changed.

### 9. Lambdas, functional interfaces, and streams

A lambda is a concise implementation of a functional interface—an interface with one abstract method. Streams provide a pipeline for processing data with operations such as `filter`, `map`, and `collect`. Intermediate operations build a pipeline; terminal operations produce a result or side effect.

Use streams when they make data transformations easier to read. Use ordinary loops when they are clearer, and avoid modifying shared state from stream operations.

### 10. Input/output and files

Learn to read and write text using Java's I/O APIs, handle character encodings explicitly when needed, and manage files and paths with `Path` and `Files`. Close resources reliably with try-with-resources. For larger tasks, distinguish byte streams (binary data) from character readers and writers (text).

### 11. Concurrency basics

Concurrency allows multiple tasks to make progress during overlapping periods. Start with `Runnable` and `ExecutorService` rather than manually creating many threads. Shared mutable state can cause race conditions; use immutability, confinement, or synchronization where appropriate. Always shut down executors and handle task failures deliberately.

### 12. JVM memory and garbage collection

Objects are allocated at runtime and become eligible for garbage collection when they are no longer reachable. Garbage collection reclaims memory, but it does not replace closing files, sockets, or other external resources. Learn to recognize references that unintentionally keep objects alive and use resource-management APIs for non-memory resources.

## Practice projects

Build these in order, applying the concepts above:

1. A command-line calculator using methods, input, and validation.
2. A contact list using classes and a collection.
3. A text-file summary tool using file I/O and exception handling.
4. A task processor that uses an executor for independent work.

For each project, start with the simplest working version, test normal and invalid inputs, and refactor only after the behavior is clear.
