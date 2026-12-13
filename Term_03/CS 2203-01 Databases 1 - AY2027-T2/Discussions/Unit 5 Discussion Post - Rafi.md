# Discussion Forum Unit 5: Grade Management with CREATE, ALTER, UPDATE, and DELETE

**Posted by:** S M Wasir Jayed Rafi
**Course:** CS 2203-01 — Databases 1 (AY2027-T2)

If a student retakes a course and the grade table has no semester column, the second attempt either collides with the first or looks like a duplicate.

## Key attributes for grade management

**student_id** says who earned the grade. Names repeat and change, so student_id works as the primary key that identifies each row (Vidhya et al., 2016, Section 4.5). **student_name** is for readers. Repeated on every grade row, it would need fixing in many places, so I'd keep it in a Students table. **course** says what was studied, best stored as a course_id with the title in a Courses table. **grade** is the measurement. It stays NULL until graded, and the textbook says NULL is not equivalent to 0 (Vidhya et al., 2016, Section 4.20), so "not graded" never looks like a zero. **semester** gives the time context. With the key (student_id, course_id, semester), a retake becomes its own row, and grades can be averaged per term to show trends.

## Adding a column with ALTER TABLE

Suppose Grades was built without semester. My steps would be:

1. Back up the table, then check its structure with DESC (Vidhya et al., 2016, Section 4.6.1).
2. Add the column. The textbook's form is `alter table table_name add (column_name data_type)`, and MySQL uses ADD COLUMN (Peterson, 2023; Vidhya et al., 2016, Section 4.6.1):

```sql
ALTER TABLE Grades ADD COLUMN semester VARCHAR(10);
```

3. Run DESC again to confirm. The old rows keep their values (Peterson, 2023).
4. Backfill the new column (next section), then make it NOT NULL with MODIFY.

Several things can go wrong. Existing rows get NULL in the new column, so NOT NULL has to wait until the backfill is done. ALTER can't be undone. MySQL commits DDL implicitly (Peterson, 2023), as the textbook notes for creating or dropping tables (Vidhya et al., 2016, Section 4.23), so only a backup restores the old state. Some changes copy the whole table and block writes, which hurts busy tables (Peterson, 2023). An INSERT without a column list also needs a value for every column (Vidhya et al., 2016, Section 4.7; Yadav, 2022), so old inserts fail unless they name their columns.

## The role of UPDATE

UPDATE changes existing values, and the WHERE clause picks the rows. Leave WHERE out and every row changes (Vidhya et al., 2016, Section 4.7; Yadav, 2022).

```sql
UPDATE Grades SET semester = 'Fall 2026' WHERE semester IS NULL;
UPDATE Grades SET grade = 88.50
WHERE student_id = 1042 AND course_id = 'CS2203' AND semester = 'Fall 2026';
```

The first statement backfills the column with IS NULL, the textbook's operator for testing a value against NULL (Vidhya et al., 2016, Section 4.15.3), because `= NULL` matches nothing. The second corrects one score, and the full key limits it to one row. A CHECK constraint on grade would reject a typo like 880. In a busy system I'd run a SELECT with the same WHERE first, update inside a transaction, check the row count, and then COMMIT. ROLLBACK works for UPDATE and DELETE until the COMMIT (Vidhya et al., 2016, Section 4.23). An overwrite erases the old value, so I'd also log each correction (old value, new value, date) in a separate table.

## Removing grades of discontinued courses

```sql
DELETE FROM Grades WHERE course_id = 'CS1050';
```

Students who passed CS1050 lose a course they completed, so credits and GPA computed from the table change. Pass rates, grade distributions, and enrollment trends for the years the course ran also disappear, so new reports stop matching old ones. Deleting a course that Grades still references is either blocked by the foreign key or cascades into the grades. TRUNCATE and DROP would be worse, since neither can be rolled back (Vidhya et al., 2016, Section 4.6.1).

I'd keep the rows and mark the course instead:

```sql
ALTER TABLE Courses ADD COLUMN discontinued_date DATE;
```

Queries for current offerings filter on `discontinued_date IS NULL`, and history stays intact.

## Discussion question

When a registrar corrects a grade that already appeared on a transcript, would you overwrite it with UPDATE or keep the old value in a history table, and what would each choice mean for auditing?

## References

Peterson, R. (2023, December 26). *MySQL – ALTER, DROP, RENAME, MODIFY*. GURU99. https://www.guru99.com/alter-drop-rename.html

Vidhya, V., Jeyaram, G., & Ishwarya, K. (2016). *Database management systems*. Alpha Science International.

Yadav, A. (2022, February 28). *Create, insert, update, delete, select, truncate, drop statement in Oracle PL-SQL*. C# Corner. https://www.c-sharpcorner.com/article/create-insert-update-delete-select-truncate-drop-statement-in-oracle-pl-sq/
