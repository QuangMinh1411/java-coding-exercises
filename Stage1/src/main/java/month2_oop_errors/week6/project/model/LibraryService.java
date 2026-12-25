package month2_oop_errors.week6.project.model;

import month2_oop_errors.week6.project.model.fee.FeeAmountFormatter;
import month2_oop_errors.week6.project.model.fee.FeePolicy;
import month2_oop_errors.week6.project.model.fee.FeeReceiptFormatter;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class LibraryService {
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final Map<String, Loan> activeLoans = new LinkedHashMap<>();
    private final List<String> messages = new ArrayList<>();
    private final FeeReceiptFormatter receiptFormatter = new FeeReceiptFormatter(new FeeAmountFormatter());
    private final Sender sender;
    private FeePolicy feePolicy;

    public LibraryService(FeePolicy feePolicy, Sender sender) {
        this.sender = Objects.requireNonNull(sender);
        setFeePolicy(feePolicy);
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Cần cung cấp thông tin sách.");
        }
        if (books.putIfAbsent(book.id(), book) != null) {
            throw new IllegalArgumentException("Mã sách đã tồn tại: " + book.id());
        }
    }

    public void registerMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Cần cung cấp thông tin thành viên.");
        }
        if (members.putIfAbsent(member.id(), member) != null) {
            throw new IllegalArgumentException("Mã thành viên đã tồn tại: " + member.id());
        }
    }

    public List<Book> books() {
        return List.copyOf(books.values());
    }

    public List<Member> members() {
        return List.copyOf(members.values());
    }

    public List<Loan> activeLoans() {
        return List.copyOf(activeLoans.values());
    }

    public boolean isBorrowed(String bookId) {
        return activeLoans.containsKey(bookId);
    }

    public void borrow(String bookId, String memberId) {
        Book book = requireBook(bookId);
        Member member = members.get(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Không tìm thấy thành viên: " + memberId);
        }
        if (isBorrowed(bookId)) {
            throw new IllegalStateException("Sách đang được mượn: " + bookId);
        }
        activeLoans.put(bookId, new Loan(book, member));
        notifyMembers("Đã ghi nhận %s mượn %s.".formatted(memberId, bookId));
    }

    public ReturnReceipt returnBook(String bookId, int daysLate) {
        requireBook(bookId);
        Loan loan = activeLoans.get(bookId);
        if (loan == null) {
            throw new IllegalStateException("Sách không có lượt mượn đang mở: " + bookId);
        }

        // Nếu tính phí thất bại, phiếu vẫn mở và lịch sử thông báo giữ nguyên.
        int fee = calculateLateFee(daysLate);
        activeLoans.remove(bookId);
        loan.markReturned();
        notifyMembers("Đã nhận trả %s từ %s. %s."
                .formatted(bookId, loan.member().id(), receiptFormatter.format(fee)));
        return new ReturnReceipt(loan, fee);
    }

    public void setFeePolicy(FeePolicy feePolicy) {
        this.feePolicy = Objects.requireNonNull(feePolicy);
    }

    public String feePolicyName() {
        return feePolicy.name();
    }

    public int calculateLateFee(int daysLate) {
        return feePolicy.calculateFee(daysLate);
    }

    public String previewLateFee(int daysLate) {
        return receiptFormatter.format(calculateLateFee(daysLate));
    }

    public void notifyMembers(String message) {
        String text = Text.required(message, "Nội dung thông báo");
        messages.add(text);
        sender.send(text);
    }

    public List<String> messages() {
        return List.copyOf(messages);
    }

    private Book requireBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Không tìm thấy sách: " + bookId);
        }
        return book;
    }
}
