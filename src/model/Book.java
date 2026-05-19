package model;

import java.util.ArrayList;
import java.util.List;
import state.AvailableState;
import state.BookState;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;
    private int borrowCount;
    private BookState state;
    private List<BorrowRecord> borrowHistory;

    public Book(String bookId, String title, String author, int totalCopies) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.borrowCount = 0;
        this.borrowHistory = new ArrayList<>();
        this.state = new AvailableState();
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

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

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public void incrementBorrowCount() {
        this.borrowCount++;
    }

    public BookState getState() {
        return state;
    }

    public void setState(BookState state) {
        this.state = state;
    }

    public List<BorrowRecord> getBorrowHistory() {
        return borrowHistory;
    }

    public void addBorrowRecord(BorrowRecord record) {
        borrowHistory.add(record);
    }

    public boolean hasOverdueCopy() {
        return borrowHistory.stream().anyMatch(record -> !record.isReturned() && record.isOverdue());
    }

    public boolean isIssued() {
        return availableCopies < totalCopies;
    }

    public void issue() {
        state.issue(this);
    }

    public void returnBook() {
        state.returnBook(this);
    }

    public void checkState() {
        if (hasOverdueCopy()) {
            setState(new state.OverdueState());
        } else if (isIssued()) {
            setState(new state.IssuedState());
        } else {
            setState(new AvailableState());
        }
    }

    @Override
    public String toString() {
        return bookId + ". " + title + " (" + author + ")";
    }
}
