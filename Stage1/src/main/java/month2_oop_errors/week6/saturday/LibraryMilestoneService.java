package month2_oop_errors.week6.saturday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week6.monday.Sender;
import month2_oop_errors.week6.thursday.LibraryService;
import month2_oop_errors.week6.tuesday.FeePolicy;
import month2_oop_errors.week6.wednesday.LibraryFeeService;

import java.util.Objects;

/** Điều phối mượn/trả, tính phí và thông báo cho mốc dự án A4. */
public final class LibraryMilestoneService {
    private final LibraryService loans = new LibraryService();
    private final LibraryFeeService fees;
    private final Sender sender;

    public LibraryMilestoneService(FeePolicy feePolicy, Sender sender) {
        this.fees = new LibraryFeeService(feePolicy);
        this.sender = Objects.requireNonNull(sender, "sender không được null");
    }

    public void addBook(Book book) {
        loans.addBook(book);
    }

    public void registerMember(Member member) {
        loans.registerMember(member);
    }

    public synchronized void borrow(String bookId, String memberId) {
        loans.borrow(bookId, memberId);
        sender.send("Đã ghi nhận %s mượn %s.".formatted(memberId, bookId));
    }

    /** Tính phí theo số ngày trễ do bên gọi cung cấp. */
    public int calculateLateFee(int daysLate) {
        return fees.calculateLateFee(daysLate);
    }

    /** Tính phí trước khi đóng khoản mượn và gửi biên nhận sau khi đóng. */
    public synchronized ReturnReceipt returnBook(String bookId, int daysLate) {
        int lateFee = calculateLateFee(daysLate);
        Loan loan = loans.returnBook(bookId);
        sender.send("Đã nhận trả %s từ %s. Phí trả muộn: %s đơn vị."
                .formatted(loan.getBookId(), loan.getMemberId(), lateFee));
        return new ReturnReceipt(loan, lateFee);
    }

    public record ReturnReceipt(Loan loan, int lateFee) {
    }
}
