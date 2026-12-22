package month2_oop_errors.week6.review.A2.counterexamples;

import month2_oop_errors.week6.wednesday.FeeAmountFormatter;

/**
 * PHẢN VÍ DỤ có chủ đích: Integer khác int nên đây là overload, không override.
 * Gọi format(4) hoặc gọi qua FeeAmountFormatter sẽ thiếu nhãn biên nhận.
 * Thêm @Override vào phương thức dưới đây sẽ gây lỗi biên dịch.
 */
public final class OverloadedFeeReceiptFormatter extends FeeAmountFormatter {
    public String format(Integer fee) {
        return "Phí trả muộn: " + super.format(fee);
    }
}
