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

## Notes

- The key treats an uninitialized local variable as a "syntax error" (it is a compile-time error), not a runtime or logical error.
- A missing main method is answered as the "Main method not found" error, not "runtime error".
