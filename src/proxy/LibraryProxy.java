package proxy;

import java.util.List;
import model.Admin;
import model.Book;
import model.Librarian;
import service.ReportService;
import singleton.Library;

public class LibraryProxy implements LibraryAccess {
    private Library library;
    private Object user;
    private ReportService reportService;

    public LibraryProxy(Object user) {
        this.library = Library.getInstance();
        this.user = user;
        this.reportService = new ReportService();
    }

    private boolean canModify() {
        return user instanceof Librarian || user instanceof Admin;
    }

    @Override
    public void addBook(Book book) {
        if (!canModify()) {
            System.out.println("Access denied: Students cannot add books.");
            return;
        }
        library.addBook(book);
        System.out.println("Book added: " + book.getTitle());
    }

    @Override
    public void removeBook(String bookId) {
        if (!canModify()) {
            System.out.println("Access denied: Students cannot remove books.");
            return;
        }
        if (library.removeBook(bookId)) {
            System.out.println("Book removed: " + bookId);
        } else {
            System.out.println("Book not found: " + bookId);
        }
    }

    @Override
    public List<Book> viewBooks() {
        return library.getAllBooks();
    }

    @Override
    public void generateReports() {
        if (!canModify()) {
            System.out.println("Access denied: Students cannot generate reports.");
            return;
        }
        reportService.printAvailableBooksReport();
        reportService.printIssuedBooksReport();
        reportService.printOverdueBooksReport();
        reportService.printMostBorrowedBookReport();
    }

    @Override
    public Book searchBookById(String bookId) {
        return library.searchBookById(bookId).orElse(null);
    }

    @Override
    public List<Book> searchBooksByTitle(String title) {
        return library.searchBooksByTitle(title);
    }

    @Override
    public List<Book> searchBooksByAuthor(String author) {
        return library.searchBooksByAuthor(author);
    }
}
