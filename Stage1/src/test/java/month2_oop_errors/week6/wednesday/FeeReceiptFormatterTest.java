package month2_oop_errors.week6.wednesday;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FeeReceiptFormatterTest {
    @ParameterizedTest
    @CsvSource({
            "0, Phí trả muộn: 0 đơn vị",
            "4, Phí trả muộn: 4 đơn vị",
            "10, Phí trả muộn: 10 đơn vị",
            "2147483647, Phí trả muộn: 2147483647 đơn vị"
    })
    void compositionProducesTheSameReceiptAsInheritance(int fee, String expectedReceipt) {
        var inheritance = new InheritedFeeReceiptFormatter();
        var composition = new FeeReceiptFormatter(new FeeAmountFormatter());

        String inheritedReceipt = inheritance.format(fee);
        assertEquals(expectedReceipt, inheritedReceipt);
        assertEquals(inheritedReceipt, composition.format(fee));
    }

    private static class InheritedFeeReceiptFormatter extends FeeAmountFormatter {
        @Override
        public String format(int fee) {
            return "Phí trả muộn: " + super.format(fee);
        }
    }
}
