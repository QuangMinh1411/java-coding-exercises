package month2_oop_errors.week7.thursday;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeePolicyTest {
    @ParameterizedTest
    @CsvSource({
            "0.10, 3, 0.30",
            "1.235, 1, 1.24",
            "1.235, 0, 0.00",
            "1.235, 3, 3.71",
            "0.10, 2147483647, 214748364.70"
    })
    void calculatesExactFeeAndRoundsOnlyAtOutput(String rate, int daysLate, String expected) {
        FeePolicy policy = new StandardFeePolicy(rate);

        BigDecimal fee = policy.calculateFee(daysLate);

        assertEquals(new BigDecimal(expected), fee);
        assertEquals(expected, fee.toPlainString());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, Integer.MIN_VALUE})
    void rejectsNegativeDays(int daysLate) {
        FeePolicy policy = new StandardFeePolicy("0.10");

        assertThrows(IllegalArgumentException.class, () -> policy.calculateFee(daysLate));
    }
}
