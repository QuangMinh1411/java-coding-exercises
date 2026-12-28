package month2_oop_errors.week7.monday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;

import java.util.HashMap;
import java.util.Map;

/** Bài tập exception nghiệp vụ: mỗi sách có tối đa một khoản mượn đang mở. */
public class LibraryService {
    private final month2_oop_errors.week5.thursday.LibraryService catalog =
            new month2_oop_errors.week5.thursday.LibraryService();
    private final Map<String, Loan> activeLoans = new HashMap<>();

    public synchronized void addBook(Book book) {
        catalog.addBook(book);
    }

    public synchronized void registerMember(Member member) {
        catalog.registerMember(member);
    }

    public synchronized void borrow(String bookId, String memberId) {
        requireBookId(bookId);
        if (catalog.findById(bookId) == null) {
            throw new IllegalArgumentException("Không tìm thấy sách: " + bookId);
        }
        if (catalog.findMemberById(memberId) == null) {
            throw new IllegalArgumentException("Không tìm thấy thành viên: " + memberId);
        }
        if (activeLoans.containsKey(bookId)) {
            throw new IllegalStateException("Sách đang được mượn: " + bookId);
        }
        activeLoans.put(bookId, new Loan(bookId, memberId));
    }

    /**
     * Đóng khoản mượn và trả về phiếu đã đánh dấu trả, không trả về null.
     *
     * @throws IllegalArgumentException nếu bookId null hoặc chỉ chứa khoảng trắng
     * @throws LoanNotFoundException nếu không có khoản mượn đang mở cho bookId,
     *                               kể cả khi mã sách chưa có trong kho
     */
    public synchronized Loan returnBook(String bookId) {
        requireBookId(bookId);
        Loan loan = activeLoans.get(bookId);
        if (loan == null) {
            throw new LoanNotFoundException(bookId);
        }
        loan.markReturned();
        activeLoans.remove(bookId);
        return loan;
    }

    private static void requireBookId(String bookId) {
        if (bookId == null || bookId.isBlank()) {
            throw new IllegalArgumentException("bookId không được để trống.");
        }
    }
}
