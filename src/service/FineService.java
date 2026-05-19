package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import model.BorrowRecord;

public class FineService {
    public static final int MAX_BORROW_DURATION_DAYS = 10;
    public static final double DAILY_FINE = 5.0;

    public static double calculateFine(BorrowRecord record) {
        LocalDate returnDate = record.getReturnDate();
        LocalDate dueDate = record.getDueDate();
        if (returnDate == null || !returnDate.isAfter(dueDate)) {
            return 0.0;
        }
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return daysLate * DAILY_FINE;
    }
}
