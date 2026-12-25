package month2_oop_errors.week6.project.model.fee;

public interface FeePolicy {
    String name();

    /** Tính phí nguyên, báo ArithmeticException khi kết quả vượt phạm vi int. */
    int calculateFee(int daysLate);

    static void validateDays(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Số ngày trễ không được âm.");
        }
    }
}
