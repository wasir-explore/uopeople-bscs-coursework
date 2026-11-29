# Discussion Forum Unit 3: Redundancy, Functional Dependencies, and Books with Multiple Authors

**Posted by:** S M Wasir Jayed Rafi
**Course:** CS 2203-01 — Databases 1 (AY2027-T2)

A co-authored book has nowhere to go in this schema, because each row in Books stores exactly one AuthorID. The cause is the primary key and the functional dependency that comes with it.

## Why the schema struggles with multiple authors

A functional dependency A → B means each value of A determines exactly one value of B (Vidhya et al., 2016, Section 6.4). Since BookID is the primary key of Books, it determines every other attribute in that relation:

BookID → Title, Genre, AuthorID

That last attribute is the problem. BookID → AuthorID says every book has one author, because a functional dependency fixes a single value for the dependent, while a multivalued dependency allows a set of values (Peterson, 2023). A book's authors are a set, so a book with two authors breaks the rule. Trying to force the data in leaves four options, and each one fails:

1. **Add a second row with the same BookID.** This violates primary key uniqueness, so the DBMS rejects it.
2. **Change the key to (BookID, AuthorID).** The rows are now allowed, but Title and Genre depend on only part of the key (BookID). That is a partial dependency (Vidhya et al., 2016, Section 6.4.3), and it repeats Title and Genre on every author row. If someone fixes a typo in one row and misses the other, the database has an update anomaly (Vidhya et al., 2016, Sections 6.2 and 6.3).
3. **Give the book a new BookID for each author.** The same book now looks like two different books with Title and Genre repeated, and inventory and sales counts become unreliable.
4. **Store several IDs in one AuthorID cell, like "12, 15".** The value is no longer atomic, which violates first normal form (Vidhya et al., 2016, Section 6.7.3), and a foreign key can't point to two Authors rows at once.

The textbook's design goals include avoiding redundant data and representing relationships among attributes (Vidhya et al., 2016, Section 6.1). Options 2 and 3 fail the first goal, and the original schema fails the second.

## Functional dependencies and their impact

The schema has two direct dependencies:

- AuthorID → AuthorName (in Authors)
- BookID → Title, Genre, AuthorID (in Books)

Joining the two tables adds a transitive dependency, which is an attribute determined indirectly through two dependencies (Peterson, 2023; Vidhya et al., 2016, Section 6.4.3). Here BookID → AuthorID and AuthorID → AuthorName, so BookID → AuthorName. AuthorID → BookID doesn't hold because an author can write many books, and neither does AuthorID → Genre, since an author can write in more than one genre.

Both relations are already in BCNF, since the only determinant in each is its primary key (Vidhya et al., 2016, Section 6.7.2). The normal forms aren't the cause. The model is: books and authors are really in a many-to-many relationship, and one foreign key in Books can only express one-to-many. BookID → AuthorID writes a false rule into the schema, and each workaround above tries to dodge it.

## Proposed modification

The fix is to remove the author link from Books and give the relationship its own relation:

- Authors (AuthorID, AuthorName), primary key AuthorID
- Books (BookID, Title, Genre), primary key BookID
- BookAuthors (BookID, AuthorID, AuthorOrder), primary key (BookID, AuthorID), where BookID references Books and AuthorID references Authors

A book can now appear once per author, and an author once per book. AuthorOrder is optional, but it keeps the byline order, since (BookID, AuthorID) → AuthorOrder. The other dependencies are AuthorID → AuthorName and BookID → Title, Genre. Every determinant is a candidate key, so all three relations are in BCNF and each fact is stored once. This follows the reading's approach for a multivalued attribute: move it into its own relation with a composite key (Vidhya et al., 2016, Section 6.7.3). This assumes one genre per book. Several genres would need their own link relation the same way.

## Discussion question

Suppose the bookstore adds PublisherName and PublisherCity to Books, and each publisher is always in one city (PublisherName → PublisherCity). Which normal form does Books then violate, and how would you decompose it?

## References

Peterson, R. (2023, December 9). *Functional dependency in DBMS: What is, types and examples*. Guru99. https://www.guru99.com/dbms-functional-dependency.html

Vidhya, V., Jeyaram, G., & Ishwarya, K. (2016). *Database management systems*. Alpha Science International.
