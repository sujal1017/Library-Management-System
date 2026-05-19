package model;

public class Librarian extends User {
    public Librarian(String id, String name, String password) {
        super(id, name, password);
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n=== Librarian Dashboard ===");
        System.out.println("Librarian: " + getName() + " (" + getId() + ")");
    }

    @Override
    public void displayInfo() {
        System.out.println("Librarian ID: " + getId());
        System.out.println("Name: " + getName());
    }
}
