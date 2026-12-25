package month2_oop_errors.week6.project.model.fee;

public final class FeeReceiptFormatter {
    private final FeeAmountFormatter amountFormatter;

    public FeeReceiptFormatter(FeeAmountFormatter amountFormatter) {
        this.amountFormatter = amountFormatter;
    }

    public String format(int fee) {
        return "Phí trả muộn: " + amountFormatter.format(fee);
    }
}
