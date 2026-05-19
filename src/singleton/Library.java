package singleton;

import factory.UserFactory;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import model.Admin;
import model.Book;
import model.BorrowRecord;
import model.Librarian;
import model.Student;
import model.User;
import observer.NotificationService;

public class Library {
    private static Library instance;
    private Map<String, Book> books;
    private Map<String, Student> students;
    private Map<String, Librarian> librarians;
    private Admin admin;
    private NotificationService notificationService;

    private Library() {
        books = new HashMap<>();
        students = new HashMap<>();
        librarians = new HashMap<>();
        notificationService = new NotificationService();
        loadPredefinedUsers();
        loadPredefinedBooks();
    }

    public static Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    private void loadPredefinedUsers() {
        Student student1 = (Student) UserFactory.createUser("student", "S001", "Rahul", "student1");
        Student student2 = (Student) UserFactory.createUser("student", "S002", "Priya", "student2");
        Librarian librarian = (Librarian) UserFactory.createUser("librarian", "L001", "Anita", "librarian1");
        admin = (Admin) UserFactory.createUser("admin", "A001", "Admin", "admin123");

        students.put(student1.getId(), student1);
        students.put(student2.getId(), student2);
        librarians.put(librarian.getId(), librarian);

        notificationService.registerObserver(student1);
        notificationService.registerObserver(student2);
    }

    private void loadPredefinedBooks() {
        addBook(new Book("B001", "Java Programming", "Herbert Schildt", 4));
        addBook(new Book("B002", "Data Structures", "Narasimha Karumanchi", 4));
        addBook(new Book("B003", "Operating Systems", "Galvin", 4));
        addBook(new Book("B004", "Computer Networks", "Forouzan", 4));
        addBook(new Book("B005", "DBMS", "Korth", 4));
        addBook(new Book("B006", "Compiler Design", "Aho", 4));
        addBook(new Book("B007", "Software Engineering", "Pressman", 4));
        addBook(new Book("B008", "Python Programming", "Reema Thareja", 4));
        addBook(new Book("B009", "Machine Learning", "Tom Mitchell", 4));
        addBook(new Book("B010", "Artificial Intelligence", "Russell & Norvig", 4));
        addBook(new Book("B011", "Cloud Computing", "Rajkumar Buyya", 4));
        addBook(new Book("B012", "Cyber Security", "William Stallings", 4));
        addBook(new Book("B013", "Linux Administration", "Nemeth", 4));
        addBook(new Book("B014", "Web Technologies", "Jeffrey Jackson", 4));
        addBook(new Book("B015", "Discrete Mathematics", "Rosen", 4));
    }

    public void addBook(Book book) {
        books.put(book.getBookId(), book);
    }

    public Optional<Book> searchBookById(String bookId) {
        return Optional.ofNullable(books.get(bookId));
    }

    public List<Book> searchBooksByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> searchBooksByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public boolean removeBook(String bookId) {
        return books.remove(bookId) != null;
    }

    public boolean issueBook(String bookId, Student student) {
        Optional<Book> optionalBook = searchBookById(bookId);
        if (optionalBook.isEmpty()) {
            return false;
        }
        Book book = optionalBook.get();
        if (book.getAvailableCopies() <= 0) {
            return false;
        }
        if (student.getActiveBorrowCount() >= 3) {
            return false;
        }
        if (student.hasBorrowedBook(bookId)) {
            return false;
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        book.incrementBorrowCount();
        book.issue();
        BorrowRecord record = new BorrowRecord(book, LocalDate.now());
        student.addBorrowRecord(record);
        book.addBorrowRecord(record);
        updateBookStates();
        notificationService.notifyObservers("Book issued: " + book.getTitle() + " to student " + student.getName());
        return true;
    }

    public boolean returnBook(String bookId, Student student) {
        Optional<BorrowRecord> optionalRecord = student.getActiveBorrowRecord(bookId);
        if (optionalRecord.isEmpty()) {
            return false;
        }
        BorrowRecord record = optionalRecord.get();
        record.markReturned(LocalDate.now());
        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        book.returnBook();
        updateBookStates();
        notificationService.notifyObservers("Book returned: " + book.getTitle() + " by student " + student.getName());
        return true;
    }

    private void updateBookStates() {
        books.values().forEach(Book::checkState);
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public Admin getAdmin() {
        return admin;
    }

    public Map<String, Student> getStudents() {
        return students;
    }

    public Map<String, Librarian> getLibrarians() {
        return librarians;
    }

    public Optional<User> authenticateUser(String id, String password) {
        if (students.containsKey(id) && students.get(id).getPassword().equals(password)) {
            return Optional.of(students.get(id));
        }
        if (librarians.containsKey(id) && librarians.get(id).getPassword().equals(password)) {
            return Optional.of(librarians.get(id));
        }
        if (admin != null && admin.getId().equals(id) && admin.getPassword().equals(password)) {
            return Optional.of(admin);
        }
        return Optional.empty();
    }

    public void registerStudent(Student student) {
        students.put(student.getId(), student);
        notificationService.registerObserver(student);
    }

    public void registerLibrarian(Librarian librarian) {
        librarians.put(librarian.getId(), librarian);
    }

    public NotificationService getNotificationService() {
        return notificationService;
    }
}
