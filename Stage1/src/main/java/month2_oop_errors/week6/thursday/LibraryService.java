package month2_oop_errors.week6.thursday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;

import java.util.HashMap;
import java.util.Map;

/** Quản lý mượn trả, mỗi mã sách đại diện cho một bản vật lý. */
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

    /**
     * Ghi nhận lượt mượn cho một bản sách đang có sẵn.
     *
     * @throws IllegalArgumentException nếu mã sách hoặc mã thành viên không tồn tại
     * @throws IllegalStateException nếu bản sách đang được mượn
     */
    public synchronized void borrow(String bookId, String memberId) {
        requireBook(bookId);
        if (catalog.findMemberById(memberId) == null) {
            throw new IllegalArgumentException("Không tìm thấy thành viên: " + memberId);
        }
        if (activeLoans.containsKey(bookId)) {
            throw new IllegalStateException("Sách đang được mượn: " + bookId);
        }
        activeLoans.put(bookId, new Loan(bookId, memberId));
    }

    /**
     * Kết thúc lượt mượn và trả về phiếu đã đánh dấu trả.
     *
     * @throws IllegalArgumentException nếu mã sách không tồn tại
     * @throws IllegalStateException nếu bản sách hiện không có lượt mượn
     */
    public synchronized Loan returnBook(String bookId) {
        requireBook(bookId);
        Loan loan = activeLoans.remove(bookId);
        if (loan == null) {
            throw new IllegalStateException("Sách không có lượt mượn đang mở: " + bookId);
        }
        loan.markReturned();
        return loan;
    }

    private void requireBook(String bookId) {
        if (catalog.findById(bookId) == null) {
            throw new IllegalArgumentException("Không tìm thấy sách: " + bookId);
        }
    }
}
