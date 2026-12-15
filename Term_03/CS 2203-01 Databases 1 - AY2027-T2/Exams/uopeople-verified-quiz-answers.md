# CS 2203-01 Databases 1 - Verified Quiz Answers

Labels: CONFIRMED CORRECT (scored 1/1), CONFIRMED WRONG (scored 0/1), INFERRED (ungraded).
Prefer confirmed entries over fresh reasoning when a question reappears. Never default to "All of the above".

## Unit 1 Quiz, Attempt A (5/5 confirmed)

| Q | Question (short) | Answer | Status |
|---|---|---|---|
| 1 | Importance of data integrity and decision-making | Inaccurate data can lead to flawed decision-making processes. | CONFIRMED CORRECT |
| 2 | Primary purpose of relationships in a relational model | To minimize data redundancy | CONFIRMED CORRECT |
| 3 | Main responsibility of a Database Architect | **Designing network architectures** | CONFIRMED CORRECT |
| 4 | Primary responsibility of a DBA | Managing and maintaining the organization's database system | CONFIRMED CORRECT |
| 5 | Database Developer vs DBA | Developers primarily write code for applications, while DBAs manage and maintain the database system. | CONFIRMED CORRECT |

Trap note (Q3): the course key uses "Designing network architectures" for Database Architect, which diverges from the standard industry definition (designing database structure). Do not apply outside knowledge here; the course key wins.

## Unit 1 Quiz, Attempt B (5/5 confirmed after correction)

| Q | Question (short) | Answer | Status |
|---|---|---|---|
| 1 | Constraint for unique ISBN per book | **Primary key** | CONFIRMED CORRECT |
| 2 | Main objective of a database in an information system | To organize and manage large volumes of data | CONFIRMED CORRECT |
| 3 | How RDBMS differ from other DBMS | RDBMS only store structured data, while others handle unstructured data. | CONFIRMED CORRECT |
| 4 | Composite key vs single-column primary key | A composite key consists of multiple columns, while a single-column primary key has only one column. | CONFIRMED CORRECT |
| 5 | Foreign key vs primary key | A foreign key links two tables, referencing the primary key in another table. | CONFIRMED CORRECT |

Trap note (B-Q1): the earlier INFERRED answer "Unique constraint" was CONFIRMED WRONG (scored 0/1). The course key wants "Primary key" for a unique ISBN (an identifying attribute). Do not choose Unique constraint when Primary key is an option.

## Unit 1 Quiz, Attempt C (same questions as A/B, options reordered)

Graded 5/5 (user confirmed). Mapping to earlier entries: Q1 = B-Q2, Q2 = A-Q2, Q3 = B-Q3, Q4 = A-Q1, Q5 = A-Q5. All CONFIRMED CORRECT; option order changed, answers did not.

## Unit 2 Quiz, Attempt A (5/5 confirmed)

Source: answers were reasoned from standard database-design definitions; user confirmed all five correct.

| Q | Question (short) | Answer | Status |
|---|---|---|---|
| 1 | Primary purpose of an ER diagram | Representing the high-level structure of data | CONFIRMED CORRECT |
| 2 | Primary focus of a conceptual data model | High-level representation of data and relationships | CONFIRMED CORRECT |
| 3 | Attribute in an ER diagram | A property or characteristic of an entity | CONFIRMED CORRECT |
| 4 | "Denormalization reduces redundancy and dependency" TRUE/FALSE | FALSE | CONFIRMED CORRECT |
| 5 | Associative entity in an ER diagram | An entity that represents a many-to-many relationship | CONFIRMED CORRECT |

Trap note (U2-Q4): the statement describes normalization. Denormalization deliberately adds redundancy to improve read performance.

## Unit 3 Quiz, Attempt A (5/5 confirmed)

Source: user confirmed all five correct. Chapter 6 PDF confirms atomic = single, indivisible value (Q2) and the redundancy-avoidance goal (Q4). Q1, Q3 and Q5 use standard definitions (Chapter 6 does not cover indexes or the exact candidate key wording).

| Q | Question (short) | Answer | Status |
|---|---|---|---|
| 1 | Purpose of index structures | To accelerate data retrieval operations | CONFIRMED CORRECT |
| 2 | Meaning of "atomic" in 1NF | Simple and indivisible | CONFIRMED CORRECT |
| 3 | Candidate key | A key that can uniquely identify a tuple in a relation | CONFIRMED CORRECT |
| 4 | Primary goal of normalization | Decrease redundancy | CONFIRMED CORRECT |
| 5 | Data redundancy can lead to ___ | inefficient use of storage and increased storage requirements. | CONFIRMED CORRECT |

## 15-Question Quiz, Attempt A (14/15 confirmed)

> **Gradebook conflict (2026-12-15).** The gradebook shows Graded Quiz Unit 3 = 86.67 / 100,
> which is 13 / 15. This section records 14 / 15, with Q13 as the only known miss. If this is
> the graded attempt, a second answer was marked wrong, and one row below that says CONFIRMED
> CORRECT may be wrong. If the graded attempt was a different 15-question attempt, it is not
> recorded in this bank. Treat the graded score
> as ground truth. Open "View Quiz Attempts" in the portal, find the second miss, and correct
> this table. Until then, re-check any question from this table against the readings before
> reusing its answer.

Sources: Chapter 2 PDF for ER/key concepts; role questions were reasoned from the bank. Q13 was the one miss.

| Q | Question (short) | Answer | Status |
|---|---|---|---|
| 1 | Purpose of total participation constraint | Indicating that every entity in the superclass must participate in the subtype | CONFIRMED CORRECT |
| 2 | Unique constraint vs primary key | A unique constraint allows null values, while a primary key does not. | CONFIRMED CORRECT |
| 3 | Composite key vs single-column primary key | A composite key is formed by combining multiple columns to uniquely identify a record, whereas a single-column primary key uses only one column for identification. | CONFIRMED CORRECT |
| 4 | Significance of a superkey | Providing a unique identifier for an entity | CONFIRMED CORRECT |
| 5 | Primary role of indexing in physical model | Enhancing data retrieval speed | CONFIRMED CORRECT |
| 6 | Well-designed schema with minimal redundancy | Simplified data retrieval | CONFIRMED CORRECT |
| 7 | Candidate key vs superkey | Minimum vs. maximum number of attributes. | CONFIRMED CORRECT |
| 8 | Disjoint subtype | A subtype that has no common attributes with other subtypes | CONFIRMED CORRECT |
| 9 | Role of a Database Modeler | Creating and designing data models for database systems | CONFIRMED CORRECT |
| 10 | Problem from redundancy when updating | Update anomalies and inconsistencies | CONFIRMED CORRECT |
| 11 | Physical model data integrity | Database constraint | CONFIRMED CORRECT |
| 12 | Role of a Data Analyst | By analyzing and interpreting data to provide insights and recommendations | CONFIRMED CORRECT |
| 13 | Role of a Database Security Administrator | Managing and maintaining the database system | **CONFIRMED CORRECT** (my earlier pick "Designing network architectures with a focus on security" was CONFIRMED WRONG, 0/1) |
| 14 | Purpose of a ternary relationship | Linking three entities in a complex way | CONFIRMED CORRECT |
| 15 | Benefit of a database connection pool | Connection pools manage and optimize database connections, improving application performance. | CONFIRMED CORRECT |

Trap notes:
- Q13: Database Security Administrator = "Managing and maintaining the database system". The tailored-looking option ("network architectures with a focus on security") is a distractor. Do not assume the odd custom-worded option is the key.
- Q3 (Unit 1 Attempt A) still stands: Database Architect = "Designing network architectures". Role questions in this course do not follow standard industry definitions, so check this bank before reasoning from general knowledge.
- Q8: disjoint subtype = "no common attributes with other subtypes" is the accepted key, even though the textbook meaning is "no entity belongs to more than one subtype".
- Q1: total participation key = "every entity in the superclass must participate in the subtype".

## Unit 4 Quiz, Attempt A (5/5 confirmed)

Source: answers were reasoned from standard SQL definitions (not checked against the Unit 4 readings); user confirmed all five correct.

| Q | Question (short) | Answer | Status |
|---|---|---|---|
| 1 | Purpose of the SQL SELECT WHERE clause | To filter the rows to be retrieved based on a condition | CONFIRMED CORRECT |
| 2 | Statement used to insert new records | INSERT | CONFIRMED CORRECT |
| 3 | Data type for storing a single character | CHAR | CONFIRMED CORRECT |
| 4 | Statement used to modify existing records | UPDATE | CONFIRMED CORRECT |
| 5 | Statement type that defines database structure (create/alter tables) | DDL | CONFIRMED CORRECT |

## Gradebook cross-check (2026-12-15)

The gradebook lists two graded quizzes: Unit 3 and Unit 6. Graded Quiz Unit 3 scored 86.67 / 100
(13 / 15); see the conflict note on the 15-question attempt above. The 5-question Unit 1, 2, 3
and 4 quizzes in this bank do not appear as graded items in the gradebook.
