package state;

import model.Book;

public class AvailableState implements BookState {
    @Override
    public void issue(Book book) {
        if (book.getAvailableCopies() > 0) {
            book.setState(new IssuedState());
        }
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Book is already available and not currently issued.");
    }

    @Override
    public void checkOverdue(Book book) {
        // no overdue when available
    }

    @Override
    public String getStateName() {
        return "Available";
    }
}
