package model;

import java.time.LocalDate;
import service.FineService;

public class BorrowRecord {
    private Book book;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;
    private boolean returned;

    public BorrowRecord(Book book, LocalDate issueDate) {
        this.book = book;
        this.issueDate = issueDate;
        this.dueDate = issueDate.plusDays(10);
        this.returned = false;
        this.fine = 0.0;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFine() {
        return fine;
    }

    public boolean isReturned() {
        return returned;
    }

    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.fine = FineService.calculateFine(this);
        this.returned = true;
    }

    @Override
    public String toString() {
        return book.getTitle() + " by " + book.getAuthor() + " | Issued: " + issueDate + " | Due: " + dueDate + " | Returned: " + (returned ? returnDate : "Not returned") + " | Fine: ₹" + fine;
    }
}
