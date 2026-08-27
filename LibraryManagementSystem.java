import java.util.ArrayList;
import java.util.List;

// Base class Book
class Book {
    // Private fields (encapsulation)
    private String title;
    private String author;
    private String ISBN;
    private boolean isAvailable;

    // Constructor
    public Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.isAvailable = true; // default available
    }

    // Getters and setters (encapsulation)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Method to display book details (can be overridden)
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Status: " + (isAvailable ? "Available" : "Issued"));
    }
}

// EBook subclass inheriting from Book
class EBook extends Book {
    private double fileSizeMB; // additional field

    public EBook(String title, String author, String ISBN, double fileSizeMB) {
        super(title, author, ISBN); // call parent constructor
        this.fileSizeMB = fileSizeMB;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }

    // Override displayInfo to include file size (polymorphism)
    @Override
    public void displayInfo() {
        super.displayInfo(); // call parent method
        System.out.println("File Size: " + fileSizeMB + " MB");
    }
}

// Library class managing books
class Library {
    private List<Book> books; // encapsulated list

    public Library() {
        books = new ArrayList<>();
    }

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Issue a book by ISBN (if available)
    public void issueBook(String ISBN) {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book issued: " + book.getTitle());
                } else {
                    System.out.println("Book already issued: " + book.getTitle());
                }
                return;
            }
        }
        System.out.println("Book with ISBN " + ISBN + " not found.");
    }

    // Return a book by ISBN
    public void returnBook(String ISBN) {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book returned: " + book.getTitle());
                } else {
                    System.out.println("Book was not issued: " + book.getTitle());
                }
                return;
            }
        }
        System.out.println("Book with ISBN " + ISBN + " not found.");
    }

    // Display all books with status
    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book book : books) {
            book.displayInfo(); // dynamic dispatch (polymorphism)
            System.out.println("---------------------");
        }
    }
}

// Main class to demonstrate operations
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        // 1. Add regular books
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "111-1111111111");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "222-2222222222");
        library.addBook(book1);
        library.addBook(book2);

        // 2. Add an EBook (demonstrates inheritance)
        EBook ebook1 = new EBook("Clean Code", "Robert C. Martin", "333-3333333333", 15.5);
        library.addBook(ebook1);

        // 3. List all books
        library.listAllBooks();

        // 4. Issue a book
        library.issueBook("111-1111111111");
        library.issueBook("333-3333333333"); // issue EBook

        // 5. Try to issue same book again (should fail)
        library.issueBook("111-1111111111");

        // 6. Return a book
        library.returnBook("111-1111111111");

        // 7. List again to see updated statuses
        library.listAllBooks();
    }
}