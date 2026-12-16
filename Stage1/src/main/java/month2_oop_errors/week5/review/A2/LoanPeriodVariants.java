package month2_oop_errors.week5.review.A2;

import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Hoàn tất hợp đồng {@link Member} / {@link Loan} và các biến thể Bài 2 của Thứ Tư
 * về tính hạn trả, kiểm tra quá hạn theo {@link LocalDate}, kèm phản ví dụ sai lệch ngày tháng.
 */
public final class LoanPeriodVariants {
    private LoanPeriodVariants() {
    }

    /**
     * Tạo khoản mượn {@link Loan} gắn với {@link Member} và tùy chọn đánh dấu đã trả ngay.
     *
     * <p>Hợp đồng: kiểm tra {@code member != null} và {@code bookId} không được {@code null}/rỗng/trắng;
     * mỗi đối tượng {@link Loan} giữ trạng thái {@code returned} độc lập với các khoản mượn khác.</p>
     *
     * @param bookId mã sách cần mượn
     * @param member thành viên mượn sách (khác {@code null})
     * @param markReturnedImmediately {@code true} nếu đánh dấu đã trả ngay sau khi tạo
     * @return đối tượng {@link Loan} đã khởi tạo đúng trạng thái
     * @throws IllegalArgumentException nếu {@code member == null} hoặc {@code bookId} không hợp lệ
     */
    public static Loan createLoanForMember(String bookId, Member member, boolean markReturnedImmediately) {
        if (member == null) {
            throw new IllegalArgumentException("Thành viên không được là null.");
        }
        Loan loan = new Loan(bookId, member.getId());
        if (markReturnedImmediately) {
            loan.markReturned();
        }
        return loan;
    }

    /**
     * Tính số ngày mượn giữa {@code borrowedOn} và {@code dueOn} bằng cách ủy quyền cho {@link Loan#calculateLoanDays}.
     *
     * @param borrowedOn ngày mượn (khác {@code null})
     * @param dueOn hạn trả (khác {@code null}, không đứng trước {@code borrowedOn})
     * @return số ngày {@code >= 0}
     * @throws IllegalArgumentException nếu ngày bị thiếu hoặc {@code dueOn} trước {@code borrowedOn}
     */
    public static long calculateLoanDays(LocalDate borrowedOn, LocalDate dueOn) {
        return Loan.calculateLoanDays(borrowedOn, dueOn);
    }

    /**
     * Biến thể Bài 2 Thứ Tư: tính ngày hạn trả từ ngày mượn và số ngày mượn.
     *
     * <p>Hợp đồng: {@code borrowedOn != null}, {@code loanDays >= 0};
     * khi {@code loanDays == 0} trả về chính {@code borrowedOn};
     * ném {@link IllegalArgumentException} nếu tham số không hợp lệ hoặc tràn giới hạn {@link LocalDate}.</p>
     *
     * @param borrowedOn ngày mượn sách
     * @param loanDays số ngày được mượn ({@code >= 0})
     * @return ngày đến hạn trả sách
     * @throws IllegalArgumentException nếu {@code borrowedOn == null}, {@code loanDays < 0} hoặc vượt phạm vi {@link LocalDate}
     */
    public static LocalDate calculateDueDate(LocalDate borrowedOn, int loanDays) {
        if (borrowedOn == null) {
            throw new IllegalArgumentException("Ngày mượn không được để trống.");
        }
        if (loanDays < 0) {
            throw new IllegalArgumentException("Số ngày mượn không được âm: " + loanDays);
        }
        if (loanDays > ChronoUnit.DAYS.between(borrowedOn, LocalDate.MAX)) {
            throw new IllegalArgumentException("Số ngày mượn vượt quá giới hạn LocalDate.");
        }
        return borrowedOn.plusDays(loanDays);
    }

    /**
     * Biến thể Bài 2 Thứ Tư: kiểm tra khoản mượn có bị quá hạn tại {@code checkDate} hay không.
     *
     * <p>Hợp đồng: chỉ trả {@code true} khi {@code checkDate.isAfter(dueOn)};
     * trả đúng vào ngày hạn ({@code checkDate.equals(dueOn)}) hoặc trước hạn trả về {@code false}.</p>
     *
     * @param dueOn hạn trả (khác {@code null})
     * @param checkDate ngày trả hoặc ngày kiểm tra (khác {@code null})
     * @return {@code true} nếu đã quá hạn
     * @throws IllegalArgumentException nếu một trong hai ngày là {@code null}
     */
    public static boolean isOverdue(LocalDate dueOn, LocalDate checkDate) {
        requireDates(dueOn, checkDate);
        return checkDate.isAfter(dueOn);
    }

    /**
     * Biến thể Bài 2 Thứ Tư: tính số ngày quá hạn tại {@code checkDate}.
     *
     * <p>Hợp đồng: trả về {@code 0} nếu {@code checkDate} trước hoặc đúng ngày {@code dueOn};
     * trả về số ngày dương nếu {@code checkDate.isAfter(dueOn)}.</p>
     *
     * @param dueOn hạn trả (khác {@code null})
     * @param checkDate ngày trả hoặc ngày kiểm tra (khác {@code null})
     * @return số ngày quá hạn ({@code >= 0})
     * @throws IllegalArgumentException nếu một trong hai ngày là {@code null}
     */
    public static long calculateOverdueDays(LocalDate dueOn, LocalDate checkDate) {
        requireDates(dueOn, checkDate);
        if (!checkDate.isAfter(dueOn)) {
            return 0L;
        }
        return ChronoUnit.DAYS.between(dueOn, checkDate);
    }

    /**
     * Phản ví dụ 1 (lỗi kinh điển với ngày tháng): tính khoảng cách ngày bằng hiệu
     * {@code dueOn.getDayOfMonth() - borrowedOn.getDayOfMonth()}.
     *
     * <p>Phương pháp này sai khi khoản mượn vắt qua tháng khác hoặc năm nhuận
     * (ví dụ {@code 2024-02-28} đến {@code 2024-04-01} trả về {@code -27} thay vì {@code 33}).</p>
     */
    public static int wrongLoanDaysByDayOfMonthDiff(LocalDate borrowedOn, LocalDate dueOn) {
        requireDates(borrowedOn, dueOn);
        return dueOn.getDayOfMonth() - borrowedOn.getDayOfMonth();
    }

    private static void requireDates(LocalDate first, LocalDate second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Cả hai mốc ngày không được là null.");
        }
    }
}
