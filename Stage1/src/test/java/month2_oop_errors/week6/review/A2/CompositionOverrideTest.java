package month2_oop_errors.week6.review.A2;

import month2_oop_errors.week6.review.A2.counterexamples.OverloadedFeeReceiptFormatter;
import month2_oop_errors.week6.tuesday.ChildrenFeePolicy;
import month2_oop_errors.week6.tuesday.FeePolicy;
import month2_oop_errors.week6.tuesday.GraceFeePolicy;
import month2_oop_errors.week6.tuesday.StandardFeePolicy;
import month2_oop_errors.week6.wednesday.FeeAmountFormatter;
import month2_oop_errors.week6.wednesday.FeeReceiptFormatter;
import month2_oop_errors.week6.wednesday.LibraryFeeService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("A2 thứ Tư: composition, override và phản ví dụ overload")
class CompositionOverrideTest {
    @ParameterizedTest
    @CsvSource({"0, 0 đơn vị", "4, 4 đơn vị", "10, 10 đơn vị", "2147483647, 2147483647 đơn vị"})
    @DisplayName("Kế thừa và composition cùng giữ định dạng biên nhận")
    void compositionMatchesInheritance(int fee, String amount) {
        String expected = "Phí trả muộn: " + amount;
        FeeAmountFormatter inherited = new InheritedFeeReceiptFormatter();
        var composed = new FeeReceiptFormatter(new FeeAmountFormatter());
        assertEquals(expected, inherited.format(fee));
        assertEquals(expected, composed.format(fee));
    }

    @Test
    @DisplayName("Composition gọi override của formatter được tiêm đúng một lần")
    void delegatesToAnAlternativeAmountFormatter() {
        int[] calls = {0};
        FeeAmountFormatter alternative = new FeeAmountFormatter() {
            @Override
            public String format(int fee) {
                calls[0]++;
                assertEquals(4, fee);
                return fee + " điểm";
            }
        };
        assertEquals("Phí trả muộn: 4 điểm", new FeeReceiptFormatter(alternative).format(4));
        assertEquals(1, calls[0]);
    }

    @ParameterizedTest
    @MethodSource("feeCases")
    @DisplayName("Service composition dùng công thức của policy qua override")
    void policyVariantsThroughTheSameService(FeePolicy policy, int days, int expected) {
        var service = new LibraryFeeService(policy);
        assertEquals(expected, service.calculateLateFee(days));
        assertEquals("Phí trả muộn: " + expected + " đơn vị",
                new FeeReceiptFormatter(new FeeAmountFormatter()).format(service.calculateLateFee(days)));
    }

    static Stream<Arguments> feeCases() {
        return Stream.of(
                Arguments.of(new StandardFeePolicy(), 0, 0),
                Arguments.of(new StandardFeePolicy(), 5, 10),
                Arguments.of(new GraceFeePolicy(), 0, 0),
                Arguments.of(new GraceFeePolicy(), 3, 0),
                Arguments.of(new GraceFeePolicy(), 4, 2),
                Arguments.of(new GraceFeePolicy(), 5, 4),
                Arguments.of(new ChildrenFeePolicy(), Integer.MAX_VALUE, 0));
    }

    @Test
    @DisplayName("Dependency null, ngày âm và tràn số được từ chối")
    void rejectsInvalidInputs() {
        assertThrows(NullPointerException.class, () -> new LibraryFeeService(null));
        assertThrows(NullPointerException.class, () -> new FeeReceiptFormatter(null));
        for (FeePolicy policy : new FeePolicy[]{new StandardFeePolicy(), new GraceFeePolicy(), new ChildrenFeePolicy()}) {
            assertThrows(IllegalArgumentException.class, () -> new LibraryFeeService(policy).calculateLateFee(-1));
        }
        assertThrows(ArithmeticException.class,
                () -> new LibraryFeeService(new StandardFeePolicy()).calculateLateFee(1_073_741_824));
        assertThrows(ArithmeticException.class,
                () -> new LibraryFeeService(new GraceFeePolicy()).calculateLateFee(1_073_741_827));
    }

    @Test
    @DisplayName("Phản ví dụ: format(Integer) không override format(int)")
    void counterexampleLosesReceiptLabelThroughBaseType() {
        var wrong = new OverloadedFeeReceiptFormatter();
        FeeAmountFormatter base = wrong;
        String expectedReceipt = "Phí trả muộn: 4 đơn vị";
        assertEquals(expectedReceipt, wrong.format(Integer.valueOf(4)));
        assertEquals("4 đơn vị", wrong.format(4));
        assertEquals("4 đơn vị", base.format(Integer.valueOf(4)));
        assertNotEquals(expectedReceipt, base.format(4));
        assertEquals(expectedReceipt, new InheritedFeeReceiptFormatter().format(4));
    }
}
