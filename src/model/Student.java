package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import observer.Observer;

public class Student extends User implements Observer {
    private List<BorrowRecord> borrowHistory;

    public Student(String id, String name, String password) {
        super(id, name, password);
        this.borrowHistory = new ArrayList<>();
    }

    public List<BorrowRecord> getBorrowHistory() {
        return borrowHistory;
    }

    public void addBorrowRecord(BorrowRecord record) {
        borrowHistory.add(record);
    }

    public Optional<BorrowRecord> getActiveBorrowRecord(String bookId) {
        return borrowHistory.stream()
                .filter(record -> !record.isReturned() && record.getBook().getBookId().equals(bookId))
                .findFirst();
    }

    public int getActiveBorrowCount() {
        return (int) borrowHistory.stream().filter(record -> !record.isReturned()).count();
    }

    public boolean hasBorrowedBook(String bookId) {
        return getActiveBorrowRecord(bookId).isPresent();
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n=== Student Dashboard ===");
        System.out.println("Student: " + getName() + " (" + getId() + ")");
        System.out.println("Borrowed books: " + getActiveBorrowCount());
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
    }

    @Override
    public void update(String message) {
        System.out.println("[Notification for " + getName() + "] " + message);
    }
}
