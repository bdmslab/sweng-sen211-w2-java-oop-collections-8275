# Lab 2: Java OOP, Collections, Polymorphism, Streams & File Handling

**Course:** SEN 211 · Web Application Development & Enterprise Java Backend Engineering  
**Due:** Sunday 03 January 2027  
**Marks:** 100

## Overview

> **Learning Objectives**
>
> - Design encapsulated Java classes and constructors following object-oriented modeling principles.
> - Implement inheritance hierarchies and runtime polymorphism using abstract classes and interfaces.
> - Process collections declaratively using lambda expressions and the Java Stream API.
> - Perform safe file reading and writing using Java NIO/IO classes with try-with-resources.

#### 2.1 Theoretical Background

Object-Oriented Programming (OOP) structures software around objects that encapsulate state (private fields) and behavior (public methods). Inheritance (extends) enables specialized subclasses to reuse and refine base class behavior, while polymorphism permits code written against a base type or interface to execute subclass-specific method overrides dynamically at runtime.

The Java Collections Framework (List, Set, Map) provides standard data structures for grouping objects. Introduced in Java 8, lambda expressions provide concise implementations for functional interfaces, and the Stream API enables declarative filtering, mapping, sorting, and grouping pipelines. File I/O operations using java.nio.file.Files and BufferedReader/BufferedWriter ensure reliable persistence when wrapped in try-with-resources blocks.

## Exercises

### Exercise 2.1: OOP Banking Hierarchy & Runtime Polymorphism (34 marks)

Create a Java package com.futminna.sen200.lab2 and implement:

1. An abstract class BankAccount with private fields accountNumber, accountName, and balance, a constructor with validation, concrete deposit(double amount) and getBalance() methods, and an abstract method withdraw(double amount).
1. A subclass SavingsAccount that enforces a minimum balance of NGN 1,000.00 on every withdrawal.
1. A subclass CurrentAccount that permits withdrawals up to a configurable overdraftLimit.
1. A driver class BankDemo that stores both account types inside a single List<BankAccount>, iterates through the list, and invokes withdraw(...) polymorphically to demonstrate distinct runtime behaviors.

### Exercise 2.2: Collections, Lambdas & Stream Pipelines (33 marks)

Create a record or class StudentResult(String matricNo, String name, String option, double cgpa) and write a class ResultAnalytics:

1. Populate a List<StudentResult> with at least eight sample student records across different specialization options.
1. Sort the list using a lambda expression (Comparator) by cgpa in descending order, breaking ties alphabetically by name.
1. Use a Java Stream pipeline (stream().filter(...).map(...).toList()) to extract the formatted names and matric numbers of students on the Dean's List (cgpa >= 4.50).
1. Use Collectors.groupingBy(StudentResult::option, Collectors.averagingDouble(StudentResult::cgpa)) to compute and print the average CGPA per option.

```java
// Stream Pipeline Reference Pattern
List<String> deansList = results.stream()
    .filter(s -> s.cgpa() >= 4.50)
    .sorted(Comparator.comparingDouble(StudentResult::cgpa).reversed())
    .map(s -> String.format("%s - %s (CGPA: %.2f)", s.matricNo(), s.name(), s.cgpa()))
    .toList();
```

### Exercise 2.3: Exception-Safe File Handling (33 marks)

1. Write a method saveReport(Path filePath, List<String> lines) that writes the generated Dean's List lines to a text file using Files.newBufferedWriter(filePath) inside a try-with-resources statement.
1. Write a companion method loadReport(Path filePath) that reads all lines back from disk, prints each line with line numbers, and handles IOException gracefully with an informative diagnostic message.

## Deliverables

- Submission Files: Submit all .java source files in com.futminna.sen200.lab2 and the generated output report file.
- Reflection Question: How does try-with-resources prevent resource leaks when an exception occurs mid-way through writing a file?

## How to submit

1. Put each exercise in its own folder or package (for example `exercise_1_1/`).
2. Commit and push your work to the `main` branch. The build check runs on every push.
3. Add any written answers (reflections, explanations) to `ANSWERS.md` in this repository.
4. Open the lab in SWENG LAB and click **Submit for marking**. Your code is marked against these exercises.

---

*SWENG LAB · Software Engineering Laboratory*
