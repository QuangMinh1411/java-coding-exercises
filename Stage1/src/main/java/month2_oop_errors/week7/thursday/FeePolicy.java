package month2_oop_errors.week7.thursday;

import java.math.BigDecimal;

/** Hợp đồng tính phí trả sách muộn bằng số thập phân chính xác. */
public interface FeePolicy {
    /**
     * @param daysLate số ngày trễ, phải >= 0
     * @return phí có scale 2, làm tròn bằng HALF_UP ở đầu ra
     * @throws IllegalArgumentException nếu daysLate âm
     */
    BigDecimal calculateFee(int daysLate);
}
