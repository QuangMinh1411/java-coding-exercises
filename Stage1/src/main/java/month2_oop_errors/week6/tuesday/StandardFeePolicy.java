package month2_oop_errors.week6.tuesday;

/** Tính 2 đơn vị cho mỗi ngày trễ. */
public class StandardFeePolicy implements FeePolicy {
    @Override
    public int calculateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Số ngày trễ không được âm.");
        }
        return Math.multiplyExact(daysLate, 2);
    }
}
