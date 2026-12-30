package month2_oop_errors.week7.thursday;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Tính phí theo rate mỗi ngày; giữ nguyên độ chính xác đến khi xuất kết quả. */
public final class StandardFeePolicy implements FeePolicy {
    private final BigDecimal rate;

    public StandardFeePolicy(String rate) {
        this.rate = new BigDecimal(rate);
    }

    @Override
    public BigDecimal calculateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Số ngày trễ không được âm.");
        }
        return rate.multiply(BigDecimal.valueOf(daysLate)).setScale(2, RoundingMode.HALF_UP);
    }
}
