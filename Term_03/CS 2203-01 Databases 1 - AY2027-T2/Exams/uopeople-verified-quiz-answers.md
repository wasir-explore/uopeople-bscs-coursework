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
