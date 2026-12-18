package month2_oop_errors.week6.tuesday;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeePolicyTest {
    @ParameterizedTest(name = "Standard: daysLate={0}, fee={1}")
    @CsvSource({
            "0, 0",
            "1, 2",
            "3, 6",
            "4, 8",
            "5, 10",
            "7, 14",
            "1073741823, 2147483646"
    })
    void standardChargesTwoUnitsPerDay(int daysLate, int expectedFee) {
        FeePolicy policy = new StandardFeePolicy();

        assertEquals(expectedFee, policy.calculateFee(daysLate));
    }

    @ParameterizedTest(name = "Grace: daysLate={0}, fee={1}")
    @CsvSource({
            "0, 0",
            "1, 0",
            "2, 0",
            "3, 0",
            "4, 2",
            "5, 4",
            "7, 8",
            "1073741823, 2147483640",
            "1073741824, 2147483642",
            "1073741826, 2147483646"
    })
    void graceChargesOnlyForDaysAfterTheFirstThree(int daysLate, int expectedFee) {
        FeePolicy policy = new GraceFeePolicy();

        assertEquals(expectedFee, policy.calculateFee(daysLate));
    }

    @ParameterizedTest(name = "Children: daysLate={0}, fee=0")
    @ValueSource(ints = {
            0, 1, 3, 4, 5, 7,
            1_073_741_823, 1_073_741_824, 1_073_741_826, 1_073_741_827,
            Integer.MAX_VALUE
    })
    void childrenPayNoFee(int daysLate) {
        FeePolicy policy = new ChildrenFeePolicy();

        assertEquals(0, policy.calculateFee(daysLate));
    }

    @ParameterizedTest
    @MethodSource("policies")
    void rejectsNegativeDays(FeePolicy policy) {
        assertThrows(IllegalArgumentException.class, () -> policy.calculateFee(-1));
    }

    @ParameterizedTest(name = "Standard: daysLate={0} overflows")
    @ValueSource(ints = {
            1_073_741_824, 1_073_741_826, 1_073_741_827, Integer.MAX_VALUE
    })
    void standardRejectsFeesThatWouldOverflowAnInteger(int daysLate) {
        FeePolicy policy = new StandardFeePolicy();

        assertThrows(ArithmeticException.class, () -> policy.calculateFee(daysLate));
    }

    @ParameterizedTest(name = "Grace: daysLate={0} overflows")
    @ValueSource(ints = {1_073_741_827, Integer.MAX_VALUE})
    void graceRejectsFeesThatWouldOverflowAnInteger(int daysLate) {
        FeePolicy policy = new GraceFeePolicy();

        assertThrows(ArithmeticException.class, () -> policy.calculateFee(daysLate));
    }

    static Stream<FeePolicy> policies() {
        return Stream.of(new StandardFeePolicy(), new GraceFeePolicy(), new ChildrenFeePolicy());
    }
}
