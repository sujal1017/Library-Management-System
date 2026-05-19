package view;

import java.util.List;
import java.util.Scanner;
import model.Book;
import model.BorrowRecord;

public class ConsoleView {
    private Scanner scanner;

    public ConsoleView() {
        scanner = new Scanner(System.in);
    }

    public void showMainMenu() {
        System.out.println("\n=== Smart Library Management System ===");
        System.out.println("1. Student Login");
        System.out.println("2. Librarian Login");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    public void showStudentMenu() {
        System.out.println("\n=== Student Menu ===");
        System.out.println("1. View Books");
        System.out.println("2. Search Book");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. My Borrowed Books");
        System.out.println("6. Logout");
        System.out.print("Choose an option: ");
    }

    public void showLibrarianMenu() {
        System.out.println("\n=== Librarian Menu ===");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. View Books");
        System.out.println("4. Generate Reports");
        System.out.println("5. Logout");
        System.out.print("Choose an option: ");
    }

    public void showAdminMenu() {
        System.out.println("\n=== Admin Menu ===");
        System.out.println("1. Manage Librarians");
        System.out.println("2. View Statistics");
        System.out.println("3. Generate Reports");
        System.out.println("4. Logout");
        System.out.print("Choose an option: ");
    }

    public void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.println("\n=== Book List ===");
        for (Book book : books) {
            System.out.println(book + " | Copies: " + book.getAvailableCopies() + "/" + book.getTotalCopies() + " | State: " + book.getState().getStateName());
        }
    }

    public void showBorrowRecords(List<BorrowRecord> records) {
        if (records.isEmpty()) {
            System.out.println("No borrowed books currently.");
            return;
        }
        System.out.println("\n=== Borrowed Books ===");
        for (BorrowRecord record : records) {
            System.out.println(record);
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    public String readString() {
        return scanner.nextLine().trim();
    }
}
