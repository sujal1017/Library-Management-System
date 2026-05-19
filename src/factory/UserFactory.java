package factory;

import model.Admin;
import model.Librarian;
import model.Student;
import model.User;

public class UserFactory {
    public static User createUser(String role, String id, String name, String password) {
        if (role == null) {
            return null;
        }
        switch (role.toLowerCase()) {
            case "student":
                return new Student(id, name, password);
            case "librarian":
                return new Librarian(id, name, password);
            case "admin":
                return new Admin(id, name, password);
            default:
                return null;
        }
    }
}
