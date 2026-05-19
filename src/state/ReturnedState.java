package state;

import model.Book;

public class ReturnedState implements BookState {
    @Override
    public void issue(Book book) {
        book.setState(new IssuedState());
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Book has already been returned.");
    }

    @Override
    public void checkOverdue(Book book) {
        if (book.hasOverdueCopy()) {
            book.setState(new OverdueState());
        }
    }

    @Override
    public String getStateName() {
        return "Returned";
    }
}
