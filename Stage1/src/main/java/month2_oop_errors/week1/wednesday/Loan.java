package month2_oop_errors.week1.wednesday;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private final String bookId;
    private final String memberId;
    private boolean returned;

    public Loan(String bookId, String memberId) {
        if (bookId == null || bookId.isBlank()) {
            throw new IllegalArgumentException("bookId không được để trống.");
        }
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("memberId không được để trống.");
        }
        this.bookId = bookId;
        this.memberId = memberId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned() {
        returned = true;
    }

    public static long calculateLoanDays(LocalDate borrowedOn, LocalDate dueOn) {
        if (borrowedOn == null || dueOn == null) {
            throw new IllegalArgumentException("Ngày mượn và hạn trả không được để trống.");
        }
        if (dueOn.isBefore(borrowedOn)) {
            throw new IllegalArgumentException("Hạn trả không được trước ngày mượn.");
        }
        return ChronoUnit.DAYS.between(borrowedOn, dueOn);
    }
}
