---
inclusion: always
---

# CS 1102-01 Programming 1 (Term 3, AY2027-T2): Instructor Feedback

**Instructor:** Ruchi Chopra (ruchi.chopra@uopeople.edu)

This file records graded feedback for CS 1102-01 and the rules that follow from it. Apply
these rules in the first draft of every later discussion post, peer reply, and assignment.

## Graded results (gradebook of 2026-12-15)

| Item | Score | Percent |
|---|---|---|
| Discussion Forum Unit 1 | 97.25 / 100 (4.86 / 5) | 97.25 % |
| Assignment Activity Unit 2 | 97 / 100 (8.89 / 9.17) | 97 % |
| Assignment Activity Unit 3 | 100 / 100 (9.17 / 9.17) | 100 % |
| Assignment Activity Unit 4 | 100 / 100 (9.17 / 9.17) | 100 % |
| Graded Quiz Unit 3 | 100 / 100 (5 / 5) | 100 % |

Not graded yet (gradebook shows 0): Discussion Forum Units 4 and 7, Assignment Activity Units
5, 6 and 8, Graded Quiz Unit 6, Final Exam. Total so far is about 37.09 / 100. The full
comments and the weight of every item are in `Term_03/Gradebook - Term 3 - 2026-12-15.md`.

## Unit 1 Discussion Forum: feedback received

The instructor wrote (paraphrased) that the post was a good effort and addressed the main
areas, but it needed more detail to be complete:

1. **Input validation needed a demonstration.** The post explained `hasNextDouble()` in
   prose only. The instructor wanted a short program that handles invalid entries, such as
   text typed where a number is expected, using an appropriate validation technique.
2. **Typecasting needed a Java example.** The post described implicit widening
   (`int * double`) and explicit narrowing (`(int)` truncation, `Math.round()`) in prose
   only. The instructor wanted a Java snippet showing how implicit and explicit typecasting
   keep expense calculations accurate.
3. **Use properly formatted code blocks.** Code snippets in fenced code blocks improve
   readability and presentation.

## Unit 2 Assignment Activity: feedback received

The instructor praised the work: conditionals, loops and input validation in the Java
program; five subject marks processed with total, average and the specified grading scale;
static methods, method overloading and variable scope; clear code presentation, explanations,
execution screenshots and references. The one deduction:

1. **Missing screenshot of a run with invalid input.** The instructor also suggested a second
   execution screenshot showing the error message and the program terminating when an invalid
   mark is entered.

Note: this assignment accepted execution screenshots of program runs. The "no screenshots of
code or output" rule below applies to discussion posts; for assignments, follow the prompt
and include every run the prompt or rubric implies.

## Unit 3 and Unit 4 Assignment Activities: feedback received (both 100 / 100)

- **Unit 3 (College Canteen Menu Tracker):** the instructor confirmed every requirement was
  met (exception handling, array manipulation, linear search, bubble sort), the code was
  correct, the outputs were accurate and all required screenshots were present.
- **Unit 4 (Online Shopping Cart):** the instructor praised constructor validation, correct
  implementation of the required methods, validation in the cart operations, clear
  screenshots, accurate final calculations, and an explanation of object lifecycle and
  garbage collection that was tied to the submitted program.

Both full-score assignments gave visible evidence for every requirement in the prompt: code,
a real run, or an explanation specific to the program. The only points lost across Units 2
to 4 were for one missing screenshot in Unit 2.

## Rules for CS 1102-01 work going forward

- **Cover every execution path in assignments.** Include a run for normal input AND each
  error or edge path (invalid input, out-of-range value, early termination), each showing the
  message the program prints. Check the prompt for a "demonstrate invalid input" requirement
  before submitting, and list the runs needed before drafting.

- **Tie each concept explanation to the submitted program.** Name the class, method or
  variable that demonstrates it (for example, which object becomes eligible for garbage
  collection and why). The Unit 4 comment praised an explanation "correctly related to your
  program".
- **Validate in constructors and in every operation that changes state** (add, remove,
  update), and show a run for each rejected input.
- **Include every screenshot the prompt lists.** Units 3 and 4 scored 100 with all required
  screenshots; Unit 2 lost points for one missing screenshot.
- **Show, don't only tell.** Whenever a post explains a programming concept (validation,
  casting, loops, methods, exceptions, and so on), include a short Java snippet that
  demonstrates it. A prose explanation alone costs points even when it is correct.
- **Input validation:** demonstrate a small working program that rejects bad input (for
  example, a loop with `hasNextDouble()` and `scanner.next()` to discard the bad token, or
  a `try`/`catch` for `InputMismatchException`), not just a sentence naming the method.
- **Typecasting:** show implicit widening and explicit narrowing side by side in code, tied
  to the scenario in the prompt (such as expense totals), and show the effect on the result.
- **Format code in fenced blocks** with the language tag (```` ```java ````), as plain text.
  Never use screenshots of code or output.
- **Verify code by running it.** Compile and run every snippet before including it. Any
  output shown must be the real output of that exact code (see the no-fabrication rule in
  `assignment-writing-rules.md`).
- **Completeness over brevity.** Check the prompt for each requested item and make sure
  each one has both an explanation and, where it applies, a code example. Check the word
  limit in the prompt first. If code blocks are not counted toward the limit, say so
  before relying on it, since this has been confirmed only for CS 1101-01 (see
  `cs1101-term2-instructor-rules.md`) and not yet for this instructor.
