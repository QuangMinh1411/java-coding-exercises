package month2_oop_errors.week6.tuesday;

/** Miễn toàn bộ phí trả sách muộn cho trẻ em. */
public class ChildrenFeePolicy implements FeePolicy {
    @Override
    public int calculateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Số ngày trễ không được âm.");
        }
        return 0;
    }
}
