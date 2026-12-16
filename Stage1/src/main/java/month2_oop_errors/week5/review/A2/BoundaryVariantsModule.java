package month2_oop_errors.week5.review.A2;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

/**
 * A2 tuần 5 – Biến thể và ca biên: ghép “Member và Loan” (Thứ Tư) và
 * “LibraryService thêm và tìm sách” (Thứ Năm), cùng các biến thể Bài 2 của hai ngày
 * và các phản ví dụ đối chiếu.
 */
public final class BoundaryVariantsModule {
    private BoundaryVariantsModule() {
    }

    /** Chạy demo phần Thứ Tư (Member, Loan, các biến thể LocalDate và Phản ví dụ 1). */
    public static void runWednesdaySection(PrintStream out) {
        requireOut(out);
        Member an = new Member("M01", "An");
        Member binh = new Member("M02", "Bình");
        Loan loan1 = LoanPeriodVariants.createLoanForMember("B01", an, true);
        Loan loan2 = LoanPeriodVariants.createLoanForMember("B02", binh, false);

        out.println("Loan 1: member=" + loan1.getMemberId() + ", book=" + loan1.getBookId()
                + ", returned=" + loan1.isReturned());
        out.println("Loan 2: member=" + loan2.getMemberId() + ", book=" + loan2.getBookId()
                + ", returned=" + loan2.isReturned());

        LocalDate leapStart = LocalDate.of(2024, 2, 28);
        LocalDate leapEnd = LocalDate.of(2024, 4, 1);
        long leapDays = LoanPeriodVariants.calculateLoanDays(leapStart, leapEnd);
        int wrongLeapDays = LoanPeriodVariants.wrongLoanDaysByDayOfMonthDiff(leapStart, leapEnd);
        out.println("Biên năm nhuận 2024-02-28 -> 2024-04-01: đúng=" + leapDays
                + " ngày | phản ví dụ dayOfMonth=" + wrongLeapDays);

        LocalDate yearEnd = LocalDate.of(2026, 12, 29);
        LocalDate due7Days = LoanPeriodVariants.calculateDueDate(yearEnd, 7);
        out.println("Biến thể calculateDueDate(2026-12-29, 7) -> " + due7Days);
        out.println("Biên đúng hạn (" + due7Days + "): overdue="
                + LoanPeriodVariants.isOverdue(due7Days, due7Days)
                + ", overdueDays=" + LoanPeriodVariants.calculateOverdueDays(due7Days, due7Days));

        LocalDate lateReturn = due7Days.plusDays(3);
        out.println("Quá hạn (" + lateReturn + "): overdue="
                + LoanPeriodVariants.isOverdue(due7Days, lateReturn)
                + ", overdueDays=" + LoanPeriodVariants.calculateOverdueDays(due7Days, lateReturn));

        try {
            LoanPeriodVariants.calculateLoanDays(LocalDate.of(2026, 12, 16), LocalDate.of(2026, 12, 15));
        } catch (IllegalArgumentException rejected) {
            out.println("Từ chối hạn trả trước ngày mượn: " + rejected.getMessage());
        }
    }

    /** Chạy demo phần Thứ Năm (LibraryService thêm/tìm sách, các biến thể List và Phản ví dụ 2, 3). */
    public static void runThursdaySection(PrintStream out) {
        requireOut(out);
        LibraryService library = new LibraryService();
        Book b1 = new Book("B1", "Lập trình Java");
        Book b2 = new Book("B2", "Giải thuật và Cấu trúc dữ liệu");
        Book b3 = new Book("B3", "Java nâng cao");

        int added = LibraryQueryVariants.addBooksAtomically(library, List.of(b1, b2));
        out.println("Thêm lô hợp lệ: " + added + " cuốn -> findById(\"B1\")="
                + library.findById("B1").getTitle());
        out.println("Biên phân biệt hoa/thường ở LibraryService.findById(\"b1\"): "
                + library.findById("b1"));

        List<Book> catalog = LibraryQueryVariants.immutableSnapshot(List.of(b1, b2, b3));
        String caseInsensitiveTitle = LibraryQueryVariants.findByIdCaseInsensitive(catalog, "  b1  ")
                .map(Book::getTitle)
                .orElse("null");
        List<Book> javaMatches = LibraryQueryVariants.findByTitleKeyword(catalog, " java ");
        out.println("Biến thể findByIdCaseInsensitive(\"  b1  \"): " + caseInsensitiveTitle);
        out.println("Biến thể findByTitleKeyword(\" java \"): " + javaMatches.size() + " sách khớp");

        String dynamicId = new String("B1");
        Book exactMatch = library.findById(dynamicId);
        Book wrongRefMatch = LibraryQueryVariants.wrongFindByIdUsingReferenceEquality(catalog, dynamicId);
        out.println("Phản ví dụ == với new String(\"B1\"): đúng="
                + (exactMatch == null ? "null" : exactMatch.getId())
                + " | sai=" + wrongRefMatch);

        Book b4 = new Book("B4", "Sách mới chưa nên lọt vào kho");
        try {
            LibraryQueryVariants.addBooksAtomically(library, List.of(b4, new Book("B1", "Trùng mã")));
        } catch (IllegalArgumentException rejected) {
            out.println("Biến thể thêm nguyên tử từ chối lô lỗi: " + rejected.getMessage()
                    + " | findById(\"B4\")=" + library.findById("B4"));
        }

        LibraryService brokenLibrary = new LibraryService();
        brokenLibrary.addBook(b1);
        try {
            LibraryQueryVariants.wrongNonAtomicBatchAdd(brokenLibrary, List.of(b4, new Book("B1", "Trùng mã")));
        } catch (IllegalArgumentException rejected) {
            out.println("Phản ví dụ thêm nửa chừng lỗi rồi rò rỉ B4: findById(\"B4\")="
                    + brokenLibrary.findById("B4").getId());
        }
    }

    private static void requireOut(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Luồng in out không được là null.");
        }
    }

    /** Điểm chạy chung A2 tuần 5 với dữ liệu và kịch bản cố định, không đọc bàn phím. */
    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== Thứ Tư: Member, Loan, biến thể LocalDate & Phản ví dụ 1 ===");
        runWednesdaySection(out);
        out.println("=== Thứ Năm: LibraryService, biến thể List & Phản ví dụ 2, 3 ===");
        runThursdaySection(out);
    }
}
