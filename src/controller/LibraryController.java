package controller;

import facade.LibraryFacade;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Admin;
import model.Book;
import model.Librarian;
import model.Student;
import model.User;
import proxy.LibraryProxy;
import service.ReportService;
import singleton.Library;
import view.ConsoleView;

public class LibraryController {
    private Library library;
    private ConsoleView view;
    private LibraryFacade facade;
    private ReportService reportService;

    public LibraryController() {
        this.library = Library.getInstance();
        this.view = new ConsoleView();
        this.facade = new LibraryFacade();
        this.reportService = new ReportService();
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            view.showMainMenu();
            int option = view.readInt();
            switch (option) {
                case 1:
                case 2:
                case 3:
                    handleLogin(option);
                    break;
                case 4:
                    exit = true;
                    view.showMessage("Exiting system. Goodbye!");
                    break;
                default:
                    view.showMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void handleLogin(int roleOption) {
        view.showMessage("Enter ID:");
        String id = view.readString();
        view.showMessage("Enter password:");
        String password = view.readString();
        Optional<User> optionalUser = library.authenticateUser(id, password);
        if (optionalUser.isEmpty()) {
            view.showMessage("Login failed. Please check credentials.");
            return;
        }
        User user = optionalUser.get();
        switch (roleOption) {
            case 1:
                if (user instanceof Student) {
                    studentMenu((Student) user);
                } else {
                    view.showMessage("Logged in user is not a student.");
                }
                break;
            case 2:
                if (user instanceof Librarian) {
                    librarianMenu((Librarian) user);
                } else {
                    view.showMessage("Logged in user is not a librarian.");
                }
                break;
            case 3:
                if (user instanceof Admin) {
                    adminMenu((Admin) user);
                } else {
                    view.showMessage("Logged in user is not an admin.");
                }
                break;
            default:
                view.showMessage("Invalid login option.");
        }
    }

    private void studentMenu(Student student) {
        boolean logout = false;
        while (!logout) {
            view.showStudentMenu();
            int option = view.readInt();
            switch (option) {
                case 1:
                    view.showBooks(library.getAllBooks());
                    break;
                case 2:
                    searchBook();
                    break;
                case 3:
                    issueBook(student);
                    break;
                case 4:
                    returnBook(student);
                    break;
                case 5:
                    view.showBorrowRecords(getActiveBorrowRecords(student));
                    break;
                case 6:
                    logout = true;
                    view.showMessage("Student logged out.");
                    break;
                default:
                    view.showMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void librarianMenu(Librarian librarian) {
        LibraryProxy proxy = new LibraryProxy(librarian);
        boolean logout = false;
        while (!logout) {
            view.showLibrarianMenu();
            int option = view.readInt();
            switch (option) {
                case 1:
                    view.showMessage("Enter Book ID:");
                    String bookId = view.readString();
                    view.showMessage("Enter Title:");
                    String title = view.readString();
                    view.showMessage("Enter Author:");
                    String author = view.readString();
                    Book book = new Book(bookId, title, author, 4);
                    proxy.addBook(book);
                    break;
                case 2:
                    view.showMessage("Enter Book ID to remove:");
                    String removeId = view.readString();
                    proxy.removeBook(removeId);
                    break;
                case 3:
                    view.showBooks(proxy.viewBooks());
                    break;
                case 4:
                    proxy.generateReports();
                    break;
                case 5:
                    logout = true;
                    view.showMessage("Librarian logged out.");
                    break;
                default:
                    view.showMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void adminMenu(Admin admin) {
        LibraryProxy proxy = new LibraryProxy(admin);
        boolean logout = false;
        while (!logout) {
            view.showAdminMenu();
            int option = view.readInt();
            switch (option) {
                case 1:
                    manageLibrarians();
                    break;
                case 2:
                    reportService.printSummaryStatistics();
                    break;
                case 3:
                    proxy.generateReports();
                    break;
                case 4:
                    logout = true;
                    view.showMessage("Admin logged out.");
                    break;
                default:
                    view.showMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void searchBook() {
        view.showMessage("Search by: 1. ID 2. Title 3. Author");
        int choice = view.readInt();
        switch (choice) {
            case 1:
                view.showMessage("Enter Book ID:");
                String id = view.readString();
                library.searchBookById(id).ifPresentOrElse(
                        book -> view.showBooks(List.of(book)),
                        () -> view.showMessage("Book not found."));
                break;
            case 2:
                view.showMessage("Enter Title keyword:");
                String title = view.readString();
                view.showBooks(library.searchBooksByTitle(title));
                break;
            case 3:
                view.showMessage("Enter Author keyword:");
                String author = view.readString();
                view.showBooks(library.searchBooksByAuthor(author));
                break;
            default:
                view.showMessage("Invalid search option.");
        }
    }

    private void issueBook(Student student) {
        view.showMessage("Enter Book ID to issue:");
        String bookId = view.readString();
        String response = facade.issueBook(bookId, student);
        view.showMessage(response);
    }

    private void returnBook(Student student) {
        view.showMessage("Enter Book ID to return:");
        String bookId = view.readString();
        String response = facade.returnBook(bookId, student);
        view.showMessage(response);
    }

    private List<model.BorrowRecord> getActiveBorrowRecords(Student student) {
        List<model.BorrowRecord> activeRecords = new ArrayList<>();
        student.getBorrowHistory().stream().filter(record -> !record.isReturned()).forEach(activeRecords::add);
        return activeRecords;
    }

    private void manageLibrarians() {
        view.showMessage("Admin: 1. Add Librarian 2. Remove Librarian");
        int choice = view.readInt();
        switch (choice) {
            case 1:
                view.showMessage("Enter Librarian ID:");
                String id = view.readString();
                view.showMessage("Enter Name:");
                String name = view.readString();
                view.showMessage("Enter Password:");
                String password = view.readString();
                Librarian librarian = new Librarian(id, name, password);
                library.registerLibrarian(librarian);
                view.showMessage("Librarian added successfully.");
                break;
            case 2:
                view.showMessage("Enter Librarian ID to remove:");
                String removeId = view.readString();
                if (library.getLibrarians().remove(removeId) != null) {
                    view.showMessage("Librarian removed successfully.");
                } else {
                    view.showMessage("Librarian not found.");
                }
                break;
            default:
                view.showMessage("Invalid option.");
        }
    }
}
