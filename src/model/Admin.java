package model;

public class Admin extends User {
    public Admin(String id, String name, String password) {
        super(id, name, password);
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n=== Admin Dashboard ===");
        System.out.println("Admin: " + getName() + " (" + getId() + ")");
    }

    @Override
    public void displayInfo() {
        System.out.println("Admin ID: " + getId());
        System.out.println("Name: " + getName());
    }
}
