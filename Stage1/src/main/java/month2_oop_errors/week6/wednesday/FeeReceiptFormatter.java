package month2_oop_errors.week6.wednesday;

import java.util.Objects;

public class FeeReceiptFormatter {
    private final FeeAmountFormatter amountFormatter;

    public FeeReceiptFormatter(FeeAmountFormatter amountFormatter) {
        this.amountFormatter = Objects.requireNonNull(amountFormatter, "amountFormatter không được null");
    }

    public String format(int fee) {
        return "Phí trả muộn: " + amountFormatter.format(fee);
    }
}
