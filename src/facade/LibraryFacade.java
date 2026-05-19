package facade;

import java.util.List;
import model.Book;
import model.Student;
import singleton.Library;

public class LibraryFacade {
    private Library library;

    public LibraryFacade() {
        this.library = Library.getInstance();
    }

    public String issueBook(String bookId, Student student) {
        if (student.getActiveBorrowCount() >= 3) {
            return "Cannot issue more than 3 books.";
        }
        if (student.hasBorrowedBook(bookId)) {
            return "You already have this book issued.";
        }
        boolean success = library.issueBook(bookId, student);
        if (success) {
            return "Book issued successfully.";
        }
        return "Unable to issue the book. Either it is unavailable or invalid.";
    }

    public String returnBook(String bookId, Student student) {
        boolean success = library.returnBook(bookId, student);
        if (success) {
            return "Book returned successfully.";
        }
        return "Unable to return the book. Please verify the book ID.";
    }

    public Book searchBookById(String bookId) {
        return library.searchBookById(bookId).orElse(null);
    }

    public List<Book> searchBooksByTitle(String title) {
        return library.searchBooksByTitle(title);
    }

    public List<Book> searchBooksByAuthor(String author) {
        return library.searchBooksByAuthor(author);
    }
}
