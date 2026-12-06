# Discussion Forum Unit 4: SQL Data Types and Retrieving Enrolled Students

**Posted by:** S M Wasir Jayed Rafi
**Course:** CS 2203-01 — Databases 1 (AY2027-T2)

A stored age is wrong by next year, but a date of birth never goes stale. That's why I'd store a date for each student and calculate the age when it's needed.

## Data types for names, ages, and grades

Every column needs a data type, which defines the domain of values it can hold (Vidhya et al., 2016, Section 4.4).

**Names:** VARCHAR(50) works for first_name and last_name. CHAR(n) is fixed length, so a shorter value gets padded with spaces up to n. VARCHAR(n) holds a variable-length string up to a maximum of n (Vidhya et al., 2016, Section 4.4). Names vary in length, so VARCHAR avoids padding the short ones. Since n is a maximum, a limit of 10 would reject real names, and 50 leaves room.

**Ages:** The textbook lists SMALLINT for small whole numbers and DATE for a year, month, and day (Vidhya et al., 2016, Section 4.4). A SMALLINT age would need updating for every student each year, and it would repeat a fact the date of birth already determines. I'd store date_of_birth as DATE and derive the age in the query.

**Grades:** A grade belongs to one student in one course, so it goes in the Enrollments table, not Students. DECIMAL(5,2) fits. It's a fixed-point number like the textbook's numeric(p,d), where p is the total digits and d is the digits after the decimal point (Vidhya et al., 2016, Section 4.4), and it holds 0.00 to 100.00. FLOAT is an approximate number and DECIMAL is exact (Peterson, 2023), and a grade shouldn't drift when it's averaged or compared to a cutoff. A separate letter grade isn't needed, since it's derived from the score. Before grading, final_score stays NULL, which the textbook defines as missing or unknown data that can't be compared with 0 (Vidhya et al., 2016, Section 4.20). That keeps "not graded yet" separate from a real zero. The CHECK constraint keeps scores between 0 and 100, an integrity constraint of the kind the DDL specifies (Vidhya et al., 2016, Section 4.3).

```sql
CREATE TABLE Students (
    student_id    INT PRIMARY KEY,
    first_name    VARCHAR(50) NOT NULL,
    last_name     VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL
);

CREATE TABLE Courses (
    course_id    INT PRIMARY KEY,
    course_title VARCHAR(100) NOT NULL
);

CREATE TABLE Enrollments (
    student_id  INT NOT NULL,
    course_id   INT NOT NULL,
    final_score DECIMAL(5,2) CHECK (final_score BETWEEN 0 AND 100),
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES Students(student_id),
    FOREIGN KEY (course_id)  REFERENCES Courses(course_id)
);
```

## Query for students enrolled in Computer Science 101

Each student can take many courses and each course has many students, so Enrollments sits between the two tables, and a row in it means the student is enrolled. The tables above are built with CREATE TABLE, a DDL command, while SELECT is a DML command (Vidhya et al., 2016, Section 4.6).

```sql
SELECT s.first_name,
       s.last_name,
       TIMESTAMPDIFF(YEAR, s.date_of_birth, CURDATE()) AS age
FROM Students AS s
INNER JOIN Enrollments AS e ON e.student_id = s.student_id
INNER JOIN Courses AS c ON c.course_id = e.course_id
WHERE c.course_title = 'Computer Science 101'
ORDER BY s.last_name, s.first_name;
```

- **SELECT** is the projection step in the textbook's general form (Vidhya et al., 2016, Section 4.8). AS gives the calculated column the heading "age" (Vidhya et al., 2016, Section 4.9). TIMESTAMPDIFF and CURDATE are MySQL functions.
- **FROM and INNER JOIN** name the tables to query (Vidhya et al., 2016, Section 4.8). The names are in Students, the course title is in Courses, and Enrollments links them. Each ON condition matches a foreign key to its primary key. The textbook describes FROM as a Cartesian product of the listed tables (Vidhya et al., 2016, Section 4.8), and the ON conditions cut that product down to matching rows. Without them, every student pairs with every enrollment, and the query returns students who never took the course.
- **WHERE** keeps only the rows for one course. Text values go in single quotes (Vidhya et al., 2016, Section 4.14). A live system should filter on course_id instead, because a title can change.
- **ORDER BY** sorts the output, and ascending is the default (Vidhya et al., 2016, Section 4.12).

## Discussion question

A student withdraws from Computer Science 101, and the Enrollments table holds hundreds of other rows. Which statement would you use to remove only that enrollment, and why would TRUNCATE or DROP TABLE be the wrong tool?

## References

Peterson, R. (2023, December 16). *SQL cheat sheet with commands & description (2024)*. GURU99. https://www.guru99.com/sql-cheat-sheet.html

Vidhya, V., Jeyaram, G., & Ishwarya, K. (2016). *Database management systems*. Alpha Science International.
