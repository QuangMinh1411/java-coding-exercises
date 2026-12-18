package month2_oop_errors.week6.tuesday;

/** Hợp đồng tính phí trả sách muộn bằng số nguyên. */
public interface FeePolicy {
    /**
     * @param daysLate số ngày trễ, phải >= 0
     * @return phí theo đơn vị nguyên
     * @throws IllegalArgumentException nếu daysLate âm
     * @throws ArithmeticException nếu phí vượt phạm vi int
     */
    int calculateFee(int daysLate);
}
