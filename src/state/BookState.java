package state;

import model.Book;

public interface BookState {
    void issue(Book book);
    void returnBook(Book book);
    void checkOverdue(Book book);
    String getStateName();
}
