package state;

import model.Book;

public class IssuedState implements BookState {
    @Override
    public void issue(Book book) {
        System.out.println("Book is already issued.");
    }

    @Override
    public void returnBook(Book book) {
        book.setState(new ReturnedState());
    }

    @Override
    public void checkOverdue(Book book) {
        if (book.hasOverdueCopy()) {
            book.setState(new OverdueState());
        }
    }

    @Override
    public String getStateName() {
        return "Issued";
    }
}
