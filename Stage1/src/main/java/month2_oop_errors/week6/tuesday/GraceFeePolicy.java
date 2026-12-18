package month2_oop_errors.week6.tuesday;

/** Miễn 3 ngày đầu, chỉ tính 2 đơn vị/ngày cho phần vượt quá 3 ngày. */
public class GraceFeePolicy implements FeePolicy {
    @Override
    public int calculateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Số ngày trễ không được âm.");
        }
        int chargeableDays = Math.max(0, daysLate - 3);
        return Math.multiplyExact(chargeableDays, 2);
    }
}
