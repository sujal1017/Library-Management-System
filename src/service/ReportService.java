package service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import model.Book;
import singleton.Library;

public class ReportService {
    private Library library;

    public ReportService() {
        this.library = Library.getInstance();
    }

    public void printAvailableBooksReport() {
        System.out.println("\n=== Available Books Report ===");
        List<Book> availableBooks = library.getAllBooks().stream()
                .filter(book -> book.getAvailableCopies() > 0)
                .collect(Collectors.toList());
        availableBooks.forEach(book -> System.out.println(book + " | Available Copies: " + book.getAvailableCopies()));
    }

    public void printIssuedBooksReport() {
        System.out.println("\n=== Issued Books Report ===");
        List<Book> issuedBooks = library.getAllBooks().stream()
                .filter(Book::isIssued)
                .collect(Collectors.toList());
        issuedBooks.forEach(book -> System.out.println(book + " | Issued Copies: " + (book.getTotalCopies() - book.getAvailableCopies())));
    }

    public void printOverdueBooksReport() {
        System.out.println("\n=== Overdue Books Report ===");
        List<Book> overdueBooks = library.getAllBooks().stream()
                .filter(Book::hasOverdueCopy)
                .collect(Collectors.toList());
        overdueBooks.forEach(book -> System.out.println(book + " | Overdue copies detected"));
    }

    public void printMostBorrowedBookReport() {
        System.out.println("\n=== Most Borrowed Book Report ===");
        library.getAllBooks().stream()
                .max(Comparator.comparingInt(Book::getBorrowCount))
                .ifPresentOrElse(book -> System.out.println(book + " | Borrow Count: " + book.getBorrowCount()),
                        () -> System.out.println("No books have been borrowed yet."));
    }

    public void printSummaryStatistics() {
        System.out.println("\n=== Library Statistics ===");
        System.out.println("Total Books: " + library.getAllBooks().stream().mapToInt(Book::getTotalCopies).sum());
        System.out.println("Total Titles: " + library.getAllBooks().size());
        System.out.println("Total Students: " + library.getStudents().size());
        System.out.println("Total Librarians: " + library.getLibrarians().size());
        library.getAllBooks().stream()
                .max(Comparator.comparingInt(Book::getBorrowCount))
                .ifPresent(book -> System.out.println("Most Borrowed Book: " + book.getTitle() + " (" + book.getBorrowCount() + ")"));
    }
}
