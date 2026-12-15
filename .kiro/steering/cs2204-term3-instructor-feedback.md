---
inclusion: always
---

# CS 2204-01 Communications and Networking (Term 3, AY2027-T2): Instructor Feedback

**Instructor:** Chinu Singla (Chinu.Singla@uopeople.edu). Feedback is signed "Dr. Chinu".

This file records graded feedback for CS 2204-01 and the rules that follow from it. Apply
these rules in the first draft of every later discussion post, peer reply, and assignment.

## Graded results (gradebook of 2026-12-15)

| Item | Score | Percent |
|---|---|---|
| Discussion Forum Unit 1 | 100 / 100 (5 / 5) | 100 % |
| Discussion Forum Unit 3 | 100 / 100 (5 / 5) | 100 % |
| Discussion Forum Unit 4 | 100 / 100 (5 / 5) | 100 % |
| Assignment Activity Unit 2 | 100 / 100 (8 / 8) | 100 % |
| Assignment Activity Unit 3 | 100 / 100 (8 / 8) | 100 % |
| Assignment Activity Unit 4 | 100 / 100 (8 / 8) | 100 % |
| Graded Quiz Unit 3 | 100 / 100 (5 / 5) | 100 % |

Not graded yet (gradebook shows 0): Discussion Forum Units 5, 6 and 8, Assignment Activity
Units 5 and 7, Graded Quiz Unit 6, Final Exam. Total so far is 44 / 100. The full comments and
the weight of every item are in `Term_03/Gradebook - Term 3 - 2026-12-15.md`.

## Feedback received

The discussion posts received no written comment. Every assignment activity scored 100. The
comments praised these points:

- **Unit 2 (multiplexing scenario):** all three questions were answered, the explanations were
  clear, and the recommendations fit the given scenario. The comment included a model summary
  of TDM (time slots assigned to users) and FDM.
- **Unit 3 (data link layer):** each question was addressed carefully with correct application
  of networking concepts. The instructor singled out the distinction between error detection
  and error correction, and the Selective Repeat ARQ discussion showing that individual frames
  are acknowledged independently. The model summary contrasts Selective Repeat with Go-Back-N:
  the receiver stores out-of-order frames, and only the lost or corrupted frame is resent.
- **Unit 4 (IP addressing and subnetting troubleshooting):** the instructor praised a
  step-by-step explanation of the problem, checking configurations before changing anything,
  and the discussion of subnet mask mismatches and duplicate addresses. The model summary
  says to configure subnet masks only after calculating the network address, usable host
  range and broadcast address.

## Rules for CS 2204-01 work going forward

- **Answer every numbered question in the prompt**, each with its own explanation. The Unit 2
  comment opens with "answered all three questions".
- **Make recommendations fit the scenario.** Name the scenario's users, devices or
  constraints and say why the recommendation suits them, instead of giving a generic
  textbook answer.
- **State the distinction the topic turns on.** Where two ideas are easy to confuse (error
  detection vs error correction, Selective Repeat vs Go-Back-N, TDM vs FDM), say outright
  how they differ and what each one does in the scenario.
- **Troubleshoot in order.** Describe the steps: check the current configuration first, find
  the cause (for example a subnet mask mismatch or a duplicate address), and only then change
  something.
- **Show the subnetting working.** Calculate and state the network address, usable host range
  and broadcast address before choosing a mask or an address, and check the numbers by
  recalculating them.
