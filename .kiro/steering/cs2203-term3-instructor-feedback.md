---
inclusion: always
---

# CS 2203-01 Databases 1 (Term 3, AY2027-T2): Instructor Feedback

**Instructor:** Joseph Ego (joseph.ego@uopeople.edu). The feedback is signed "Ego Joseph".

Apply these patterns to every later discussion post, peer reply and programming assignment
for this course.

## Graded results (gradebook of 2026-12-15)

| Item | Score | Percent |
|---|---|---|
| Discussion Forum Unit 1 | 100 / 100 (5 / 5) | 100 % |
| Discussion Forum Unit 3 | 100 / 100 (5 / 5) | 100 % |
| Programming Assignment Unit 2 | 100 / 100 (8 / 8) | 100 % |
| Programming Assignment Unit 3 | 91 / 100 (7.28 / 8) | 91 % |
| Graded Quiz Unit 3 | 86.67 / 100 (4.33 / 5) | 86.67 % (13 / 15) |

Not graded yet (gradebook shows 0): Discussion Forum Units 4, 5, 6 and 8, Programming
Assignment Units 4, 5 and 7, Graded Quiz Unit 6, Final Exam. Total so far is 29.61 / 100. The
full comments and the weight of every item are in `Term_03/Gradebook - Term 3 - 2026-12-15.md`.

## Open points

- **Unit 3 programming assignment lost 9 points, and the comment explains 5.** The instructor
  wrote that 5 points were deducted for a high Turnitin match. The other 4 points are
  unexplained, so check the graded rubric in the portal and record the reason here.
- **The Unit 3 quiz score (13 / 15) is one lower than the 14 / 15 in the answer bank.** See
  the warning in `Term_03/CS 2203-01 Databases 1 - AY2027-T2/Exams/uopeople-verified-quiz-answers.md`.

## Discussion feedback received

**Unit 1.** The instructor called the post outstanding: precise, confident analysis with a
deep grasp of database concepts, and polished writing with exemplary use of sources. Two
points stood out: the explanation of why cascading deletes would erase order history, and the
point about snapshotting the purchase price. The peer replies were also called exceptional:
they engaged critically with classmates' work and asked questions that pushed the discussion
deeper.

**Unit 3.** The instructor called the post outstanding: a thorough analysis of the schema's
limitations and a precise explanation of functional dependencies. What stood out most was the
distinction between a normalization problem and a modeling problem. The post noted that both
original relations were already in BCNF and that the real issue was a false dependency
written into the schema. The peer replies traced dependencies carefully, especially the reply
to Steve about author order and BCNF.

## Programming assignment feedback received

**Unit 2 (100).** The ER diagram was called one of the best parts, with clear crow's foot
notation and a helpful legend. The tables were well organized, the explanation of conceptual
and physical design was accurate and tied to the e-commerce scenario, and a good variety of
sources supported the points.

**Unit 3 (91).** The content was called excellent: accurate, well-justified normalization
steps, sharp reasoning about functional dependencies (including a warning about patterns in
sample data), and a practical discussion of trade-offs. The deductions:

1. **Writing too close to the sources.** The Turnitin report showed a high match and 5
   points were deducted. The instructor's advice: read a source, close it, then write the
   idea in your own voice, and use quotes only for short, important passages. Citations alone
   do not fix a high match.
2. **A note on an added dependency.** The 3NF and BCNF steps relied on FD3 (Publisher to
   Genre), which was added as an assumption. The instructor credited the transparency and
   asked that any added dependency be stated clearly as not forced by the original relation.

## Patterns to repeat

- **Reason from consequences in a concrete scenario.** Explain the design choice by what
  goes wrong otherwise (for example, cascading deletes wiping order history).
- **Offer a specific design insight** the prompt doesn't spell out (for example, storing the
  price at purchase time in the order line instead of reading the current product price).
- **Separate a normalization problem from a modeling problem.** Check whether the relations
  already meet the normal form before proposing a fix, and say where the real fault lies.
- **Trace dependencies explicitly** (determinant, dependent, the sample data that does and
  does not support it). Warn when a pattern in sample data may not be a true dependency.
- **Use sources well:** cite them accurately and tie each to the claim it supports.
- **Peer replies:** engage critically with the classmate's specific argument and end with a
  question that moves the discussion forward. Lead with the observation, not praise (see the
  voice notes in `student-profile-wasir.md`).
- **ER diagrams:** use crow's foot notation and include a legend.
- **Tie conceptual and physical design to the scenario** in the prompt.

## Rules to avoid repeating the Unit 3 deductions

- **Paraphrase from memory, not from the page.** Read the source, close it, and write the idea
  as you would explain it to a classmate. Keep quotations short and rare. Compare the draft
  with the source text before presenting it (see Section 11 of `assignment-writing-rules.md`)
  and report any run of 5 or more words that matches.
- **Do not lean on one textbook chapter's wording** for definitions of normal forms and
  dependencies. Restate each definition in the scenario's own terms (the table and column
  names from the prompt).
- **Label assumptions.** When an extra dependency or business rule is added to make an example
  work, say it is an assumption and say the original relation does not force it.
