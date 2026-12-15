---
inclusion: always
---

# UoPeople CS 1102 — Verified Answer Bank

Answers below are **confirmed by graded attempts** unless marked otherwise.

## Attempt log

| Attempt | Type | Score | Notes |
|---|---|---|---|
| 1 | Unit 1 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |
| 2 | Unit 2 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |
| 3 | Unit 3 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |
| 4 | Mixed quiz: JDK/bytecode, control flow, exceptions (15 q) | 15/15 (100%) | All confirmed correct by user |
| 5 | Unit 4 quiz (5 q) | 5/5 (100%) | All confirmed correct by user |

## Attempt 1 — Unit 1 quiz: errors and main method (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Syntax errors are usually detected by the ___ during compilation | Compiler | CONFIRMED CORRECT |
| 2 | Variable declared but not initialized before use causes a ___ | Syntax error | CONFIRMED CORRECT |
| 3 | What happens if the main method is missing in a Java program | It will cause a "Main method not found" error | CONFIRMED CORRECT |
| 4 | Which statement about runtime errors is correct | They can be fixed using a debugger | CONFIRMED CORRECT |
| 5 | What stops a syntactically correct Java program from running | Incorrect main method signature | CONFIRMED CORRECT |

## Attempt 2 — Unit 2 quiz: variable scope (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Variables declared within a loop are destroyed after the loop ___ | ends | CONFIRMED CORRECT |
| 2 | A variable declared inside a method has ___ scope | local | CONFIRMED CORRECT |
| 3 | Output of `for(int i=0; i<3; i++) { } System.out.print(i);` | Error | CONFIRMED CORRECT |
| 4 | Variables declared inside a method are accessible only within that method (T/F) | True | CONFIRMED CORRECT |
| 5 | Output of `int x = 5; if(x > 3) x++; System.out.print(x);` | 6 | CONFIRMED CORRECT |

## Attempt 3 — Unit 3 quiz: arrays, linear search, bubble sort (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | Default value of each element in a new int[] array | 0 | CONFIRMED CORRECT |
| 2 | Worst-case elements examined by linear search on size n when target not found | n | CONFIRMED CORRECT |
| 3 | Adjacent comparisons per full bubble sort pass on size n | n - 1 | CONFIRMED CORRECT |
| 4 | An int[][] array in Java is actually an array of what type | int[] (one-dimensional int arrays) | CONFIRMED CORRECT |
| 5 | Default value of elements in a new object array (e.g. String[]) | null | CONFIRMED CORRECT |

## Attempt 4 — Mixed quiz: JDK/bytecode, control flow, exceptions (15 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | The JDK contains both the compiler and the runtime environment (T/F) | True | CONFIRMED CORRECT |
| 2 | Correct order of Java execution flow | Source Code → Compiler → Bytecode → JVM | CONFIRMED CORRECT |
| 3 | "Write once, run anywhere" is due to Java's ___ | Bytecode and JVM | CONFIRMED CORRECT |
| 4 | True statement about bytecode | It is an intermediate representation of Java code | CONFIRMED CORRECT |
| 5 | Running a Java file without compiling it first | It will cause a "Class not found" or compilation error | CONFIRMED CORRECT |
| 6 | The if statement executes a block only when a condition is true (T/F) | True | CONFIRMED CORRECT |
| 7 | Output of `for(int i = 0; i < 3; i++){ if(i == 1) break; } System.out.print(i);` | Compilation error | CONFIRMED CORRECT |
| 8 | The continue statement skips the current iteration (T/F) | True | CONFIRMED CORRECT |
| 9 | Statement that selects one of many code blocks by expression value | switch | CONFIRMED CORRECT |
| 10 | A method that returns a value does not need to specify its return type (T/F) | False | CONFIRMED CORRECT |
| 11 | In try-catch-finally, the ___ block runs regardless of exception | finally | CONFIRMED CORRECT |
| 12 | Correct order of blocks in exception handling | try, catch, finally | CONFIRMED CORRECT |
| 13 | A single try block can be followed by multiple catch blocks (T/F) | True | CONFIRMED CORRECT |
| 14 | An uncaught exception terminates the program abnormally (T/F) | True | CONFIRMED CORRECT |
| 15 | Keyword used to manually throw an exception | throw | CONFIRMED CORRECT |

## Attempt 5 — Unit 4 quiz: instance methods, object lifecycle, garbage collection (5 q)

| # | Question (topic) | Answer given | Result |
|---|---|---|---|
| 1 | True statement about instance methods | Can access instance variables | CONFIRMED CORRECT |
| 2 | How one object invokes a method of another object | By using object reference | CONFIRMED CORRECT |
| 3 | Which describes the object lifecycle | Object creation, usage, and garbage collection | CONFIRMED CORRECT |
| 4 | How an object can be made unreachable | Assign null to its reference | CONFIRMED CORRECT |
| 5 | What indicates an object is eligible for garbage collection | Object reference set to null | CONFIRMED CORRECT |

## Notes

- The key treats an uninitialized local variable as a "syntax error" (it is a compile-time error), not a runtime or logical error.
- A missing main method is answered as the "Main method not found" error, not "runtime error".
- A `for` loop variable declared in the header is out of scope after the loop, so printing it afterwards is a compilation error (confirmed in both Unit 2 Q3 and Attempt 4 Q7).
- Running a `.java` file without compiling is answered as the "Class not found" or compilation error option.

## Gradebook cross-check (2026-12-15)

The gradebook lists two graded quizzes: Unit 3 and Unit 6. The Graded Quiz Unit 3 score is
100 / 100 (5 / 5), which matches the Unit 3 quiz recorded above (5/5). The other quizzes in this bank (Units 1, 2 and 4 and the mixed quizzes) do not
appear as graded items in the gradebook.
