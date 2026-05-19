package state;

import model.Book;

public class OverdueState implements BookState {
    @Override
    public void issue(Book book) {
        System.out.println("Cannot issue a book that is currently overdue for someone else.");
    }

    @Override
    public void returnBook(Book book) {
        book.setState(new ReturnedState());
    }

    @Override
    public void checkOverdue(Book book) {
        // already overdue
    }

    @Override
    public String getStateName() {
        return "Overdue";
    }
}
