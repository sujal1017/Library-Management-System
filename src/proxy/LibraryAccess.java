package proxy;

import java.util.List;
import model.Book;

public interface LibraryAccess {
    void addBook(Book book);
    void removeBook(String bookId);
    List<Book> viewBooks();
    void generateReports();
    Book searchBookById(String bookId);
    List<Book> searchBooksByTitle(String title);
    List<Book> searchBooksByAuthor(String author);
}
