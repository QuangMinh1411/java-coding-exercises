package month2_oop_errors.week6.review.A2;

import month2_oop_errors.week6.wednesday.FeeAmountFormatter;

/** Bản kế thừa để đối chiếu với FeeReceiptFormatter dùng composition. */
public final class InheritedFeeReceiptFormatter extends FeeAmountFormatter {
    /** Giữ cách định dạng số tiền của lớp cha rồi thêm nhãn biên nhận. */
    @Override
    public String format(int fee) {
        return "Phí trả muộn: " + super.format(fee);
    }
}
