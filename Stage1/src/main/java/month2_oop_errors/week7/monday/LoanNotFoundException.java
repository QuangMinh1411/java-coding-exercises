package month2_oop_errors.week7.monday;

/** Không có khoản mượn đang mở cho mã sách được yêu cầu trả. */
public final class LoanNotFoundException extends RuntimeException {
    private final String bookId;
    private final String loanId;

    public LoanNotFoundException(String bookId) {
        this(bookId, null);
    }

    /** @param loanId mã khoản mượn nếu đã biết; null nếu chỉ tra cứu theo bookId */
    public LoanNotFoundException(String bookId, String loanId) {
        super("Không có khoản mượn đang mở cho sách: " + bookId
                + (loanId == null ? "" : "; mã khoản mượn: " + loanId));
        this.bookId = bookId;
        this.loanId = loanId;
    }

    public String getBookId() {
        return bookId;
    }

    /** Trả về null khi bên gọi không biết mã khoản mượn. */
    public String getLoanId() {
        return loanId;
    }
}
