-- ============================================================
-- Library Management System (CS 2203 Unit 4)
-- Schema overview: three tables. Books and Members are the
-- entities; Loans is the linking table that records which
-- member borrowed which book. Books 1--* Loans *--1 Members.
-- Each table stores one kind of fact, so nothing is repeated.
-- ============================================================

-- Create and select the database (MySQL only; skip in SQLite).
CREATE DATABASE IF NOT EXISTS library;
USE library;

-- Remove old copies so the script can be re-run (child table first).
DROP TABLE IF EXISTS Loans;
DROP TABLE IF EXISTS Members;
DROP TABLE IF EXISTS Books;

-- ------------------------------------------------------------
-- PART 1: SCHEMA (DDL)
-- ------------------------------------------------------------

-- Books: one row per title. ISBN identifies a book, so it is the
-- primary key. Quantity is the number of copies owned and can't
-- be negative.
CREATE TABLE Books (
    ISBN     VARCHAR(13)  PRIMARY KEY,
    Title    VARCHAR(150) NOT NULL,
    Author   VARCHAR(100) NOT NULL,
    Genre    VARCHAR(50)  NOT NULL,
    Quantity INT          NOT NULL DEFAULT 0 CHECK (Quantity >= 0)
);

-- Members: one row per library member. Email must be unique so
-- two members can't share an account.
CREATE TABLE Members (
    MemberID INT          PRIMARY KEY,
    Name     VARCHAR(100) NOT NULL,
    Email    VARCHAR(100) NOT NULL UNIQUE,
    Phone    VARCHAR(20)
);

-- Loans: one row per borrowing. MemberID and ISBN are foreign
-- keys, so a loan must point to a real member and a real book.
-- ReturnDate is NULL while the book is still out. ON DELETE
-- RESTRICT blocks deleting a member or book that has loan history.
CREATE TABLE Loans (
    LoanID     INT         PRIMARY KEY,
    MemberID   INT         NOT NULL,
    ISBN       VARCHAR(13) NOT NULL,
    LoanDate   DATE        NOT NULL,
    ReturnDate DATE        NULL,
    FOREIGN KEY (MemberID) REFERENCES Members (MemberID) ON DELETE RESTRICT,
    FOREIGN KEY (ISBN)     REFERENCES Books (ISBN)       ON DELETE RESTRICT,
    CHECK (ReturnDate IS NULL OR ReturnDate >= LoanDate)
);

-- ------------------------------------------------------------
-- PART 2: INSERT NEW RECORDS (DML)
-- Parent tables are filled first so Loans can reference them.
-- ------------------------------------------------------------

-- Add six books.
INSERT INTO Books (ISBN, Title, Author, Genre, Quantity) VALUES
('9780132350884', 'Clean Code',               'Robert C. Martin',     'Programming',     4),
('9780135957059', 'The Pragmatic Programmer', 'David Thomas',         'Programming',     3),
('9780078022159', 'Database System Concepts', 'Abraham Silberschatz', 'Databases',       5),
('9780451524935', '1984',                     'George Orwell',        'Fiction',         6),
('9780441013593', 'Dune',                     'Frank Herbert',        'Science Fiction', 2),
('9780062316097', 'Sapiens',                  'Yuval Noah Harari',    'History',         3);

-- Add five members.
INSERT INTO Members (MemberID, Name, Email, Phone) VALUES
(1, 'Amina Rahman',   'amina.rahman@example.com',   '555-0101'),
(2, 'Daniel Okoye',   'daniel.okoye@example.com',   '555-0102'),
(3, 'Sofia Martinez', 'sofia.martinez@example.com', '555-0103'),
(4, 'Liam Chen',      'liam.chen@example.com',      '555-0104'),
(5, 'Priya Nair',     'priya.nair@example.com',     '555-0105');

-- Add six loans. NULL ReturnDate means the book is still borrowed.
INSERT INTO Loans (LoanID, MemberID, ISBN, LoanDate, ReturnDate) VALUES
(1, 1, '9780132350884', '2026-11-02', '2026-11-16'),
(2, 1, '9780078022159', '2026-11-20', NULL),
(3, 2, '9780451524935', '2026-11-05', '2026-11-19'),
(4, 3, '9780441013593', '2026-11-10', NULL),
(5, 4, '9780062316097', '2026-11-12', '2026-11-26'),
(6, 1, '9780135957059', '2026-12-01', NULL);

-- Show every record in each table to confirm the inserts.
SELECT * FROM Books;
SELECT * FROM Members;
SELECT * FROM Loans;

-- ------------------------------------------------------------
-- PART 3: RETRIEVE ALL INFORMATION ABOUT BOOKS BORROWED BY ONE MEMBER
-- Joins Loans to Books on ISBN and filters on MemberID = 1.
-- ------------------------------------------------------------
SELECT b.ISBN, b.Title, b.Author, b.Genre, b.Quantity,
       l.LoanID, l.LoanDate, l.ReturnDate
FROM Loans AS l
JOIN Books AS b ON b.ISBN = l.ISBN
WHERE l.MemberID = 1
ORDER BY l.LoanDate;

-- ------------------------------------------------------------
-- PART 4: UPDATE THE QUANTITY OF ONE BOOK
-- The library received 3 more copies of 'Clean Code' (4 -> 7).
-- The WHERE clause limits the change to this one book.
-- ------------------------------------------------------------
UPDATE Books
SET Quantity = Quantity + 3
WHERE ISBN = '9780132350884';

-- Show all books to confirm the new quantity.
SELECT * FROM Books;

-- ------------------------------------------------------------
-- PART 5: DELETE A MEMBER RECORD
-- Priya Nair (MemberID 5) has no loans, so she can be removed.
-- ------------------------------------------------------------
DELETE FROM Members
WHERE MemberID = 5;

-- Show all members and loans to confirm the delete.
SELECT * FROM Members;
SELECT * FROM Loans;

-- ------------------------------------------------------------
-- PART 6: DELETE BLOCKED BY A FOREIGN KEY (demonstration)
-- Amina Rahman (MemberID 1) still has loans. This statement
-- fails on purpose, which protects the loan history.
-- It is the last statement, so the error stops nothing else.
-- ------------------------------------------------------------
DELETE FROM Members
WHERE MemberID = 1;
