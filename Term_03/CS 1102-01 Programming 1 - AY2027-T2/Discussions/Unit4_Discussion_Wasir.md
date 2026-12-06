# Discussion Forum Unit 4: Encapsulation, Constructors, and Memory Management in a Library System

## Protecting the Catalogue with Encapsulation

If any class in a library program could set a book's available copies to whatever number it liked, the catalogue would stop being trustworthy after the first careless line of code. Encapsulation prevents that. Eck (2022, Section 5.1.3) explains that a private member can only be used inside the class where it is defined, and that many programmers think almost all member variables should be private. In my `Book` class, `availableCopies` is private, so the rest of the program reaches it only through public methods such as `issueCopy()` and `getAvailableCopies()`. These methods can enforce rules, like refusing to issue a book with no copies left. Burd (2017, Chapter 9) shows the same pattern in a `Temperature` class whose fields are private, so only code inside that class can use them directly and everything else goes through getters and setters. Eck adds that a private variable is not part of the class's public interface, so its implementation can change later without breaking the classes that use it (Eck, 2022, Section 5.1.3). That's where the maintainability comes from, and one class per record keeps the program organized.

## Starting Every Object in a Valid State with Constructors

A constructor guards data from the moment an object is created. Burd (2017, Chapter 9) describes it as the code that performs a new object's start-up tasks. According to Eck (2022, Section 5.2.2), it has the same name as its class, has no return type, and can take parameters, and `new` calls it to build the object. If the programmer writes none, Java adds a default constructor that only allocates memory and sets default values, which would happily create a `Book` with a null title. My `Book` constructor instead rejects a blank title or a negative copy count by throwing an `IllegalArgumentException`, so an invalid book can't exist. The `Borrower` constructor sets `booksOnLoan` to zero for every new member. Because the fields are private, the constructor is the only place initial values can enter, so the two features reinforce each other: the constructor validates once, and the private fields keep the object valid afterward.

## Efficient Memory Use with Garbage Collection

Burd (2017, Chapter 9) notes that creating an object makes the computer find a place in its memory for it. Eck (2022, Section 5.1.2) adds that a variable never holds an object itself, only a reference to it, while the object lives in a part of memory called the heap. Once no variable refers to an object, the system reclaims its memory through garbage collection (Eck, 2022, Section 5.2.3). Eck notes that languages leaving deletion to the programmer suffer from dangling pointer errors, where code uses an already deleted object, and that Java avoids them. So memory management protects data too, because a borrower record is never freed while something still uses it. It also keeps the program efficient, since expired guest cards need no cleanup code.

## How the Three Work Together at the Issuing Desk

The code below ties the features together.

```java
// Library issuing desk: encapsulation, constructors, and memory management together.

class Book {
    // Encapsulation: private fields cannot be changed directly by other classes.
    private final String title;
    private final String isbn;
    private int availableCopies;

    // Constructor: an invalid Book can never be created.
    public Book(String title, String isbn, int copies) {
        if (title == null || title.isBlank() || copies < 0) {
            throw new IllegalArgumentException("Invalid book details.");
        }
        this.title = title;
        this.isbn = isbn;
        this.availableCopies = copies;
    }

    public int getAvailableCopies() { return availableCopies; }

    // Controlled access: the count only changes through these checked methods.
    public boolean issueCopy() {
        if (availableCopies == 0) {
            return false;
        }
        availableCopies--;
        return true;
    }

    public void returnCopy() { availableCopies++; }
}

class Borrower {
    private final String name;
    private final int memberId;
    private int booksOnLoan;

    public Borrower(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
        this.booksOnLoan = 0; // every new member starts with no loans
    }

    // Business rule kept in one place: a member can hold at most 3 books.
    public boolean borrow(Book book) {
        if (booksOnLoan >= 3 || !book.issueCopy()) {
            return false;
        }
        booksOnLoan++;
        return true;
    }

    public void giveBack(Book book) {
        if (booksOnLoan > 0) {
            book.returnCopy();
            booksOnLoan--;
        }
    }
}

public class LibraryDesk {
    public static void main(String[] args) {
        Book javaBook = new Book("Java for Dummies", "978-1119235552", 2);
        Borrower rafi = new Borrower("Rafi", 1001);

        System.out.println("Issued: " + rafi.borrow(javaBook));
        System.out.println("Copies left: " + javaBook.getAvailableCopies());
        rafi.giveBack(javaBook);
        System.out.println("After return: " + javaBook.getAvailableCopies());
        // javaBook.availableCopies = 50;  // compile error: availableCopies has private access

        try {
            new Book("", "000", -5); // rejected by the constructor
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Memory management: a temporary guest card is created on the heap...
        Borrower guest = new Borrower("Guest", 9999);
        // ...and once its last reference is dropped, it is eligible for garbage collection.
        guest = null;
        System.out.println("Guest card is now unreachable and eligible for garbage collection.");
    }
}
```

Output:

```
Issued: true
Copies left: 1
After return: 2
Rejected: Invalid book details.
Guest card is now unreachable and eligible for garbage collection.
```

Uncommenting the line that sets `availableCopies = 50` gives a compile error ("availableCopies has private access in Book"), which shows encapsulation at work. The second constructor call is rejected, so a bad record never enters the system. Finally, setting `guest = null` drops the last reference to the guest card, making it eligible for garbage collection, and Java decides when the memory is reclaimed.

## Closing Thought

Constructors make sure an object starts correct, encapsulation makes sure it stays correct, and garbage collection makes sure the memory behind it is released once nothing uses it. Together they keep the program secure, efficient, and easy to maintain.

## References

Burd, B. (2017). *Java for dummies*. John Wiley & Sons, Incorporated.

Eck, D. J. (2022). *Introduction to programming using Java (Version 9, JavaFX edition)*. Hobart and William Smith Colleges. https://math.hws.edu/javanotes/
